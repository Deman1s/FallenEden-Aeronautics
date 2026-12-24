import java.io.*;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;
import java.util.zip.*;
import java.time.LocalDateTime;
import java.nio.charset.StandardCharsets;
import org.objectweb.asm.ClassReader;

/** Compile source emitters without loading any Minecraft classes. */
public final class Assemble {
    static final String ASSETS_SHA = "f430c52eedc1a20f7458c9f5b07cc212fe90869bd302c69c6dedf7b75a2a5c9f";
    static String hash(byte[] data) throws Exception {
        return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(data));
    }
    static List<Path> list(Path root) throws IOException {
        try(var stream=Files.walk(root)){return stream.filter(Files::isRegularFile).sorted().toList();}
    }
    static void assets(Map<String,byte[]> files, Path jar) throws Exception {
        if(!Files.isRegularFile(jar) || !ASSETS_SHA.equals(hash(Files.readAllBytes(jar))))
            throw new IOException("Expected original local 1.3.3 bundle at "+jar+" (see README)");
        Map<String,String> wanted=new HashMap<>();
        for(String line:Files.readAllLines(Path.of("tools/assets.sha256")))
            wanted.put(line.substring(66),line.substring(0,64));
        try(ZipFile bundle=new ZipFile(jar.toFile())){
            for(ZipEntry part:Collections.list(bundle.entries())){
                if(!part.getName().startsWith("META-INF/jarjar/")||!part.getName().endsWith(".jar"))continue;
                try(ZipInputStream in=new ZipInputStream(bundle.getInputStream(part))){
                    ZipEntry entry;
                    while((entry=in.getNextEntry())!=null){
                        String key=entry.getName();
                        if(!wanted.containsKey(key))continue;
                        byte[] data=in.readAllBytes();
                        if(key.equals("assets/simulated/lang/uk_ua.json"))
                            data=new String(data,StandardCharsets.UTF_8).replace("Шнек","Шнєк").replace("шнек","шнєк").getBytes(StandardCharsets.UTF_8);
                        if(!hash(data).equals(wanted.remove(key)))throw new IOException("Resource mismatch "+key);
                        files.putIfAbsent(key,data);
                    }
                }
            }
        }
        if(!wanted.isEmpty())throw new IOException("Missing resources "+wanted.keySet());
    }
    public static void main(String[] args)throws Exception{
        var files=new TreeMap<String,byte[]>();
        Path compiled=Path.of(args[0]),resources=Path.of("src/main/resources");
        for(Path p:list(compiled.resolve("asm"))){
            String name=compiled.relativize(p).toString().replace(File.separatorChar,'.');
            if(!name.endsWith("Dump.class"))continue;
            Class<?> generator=Class.forName(name.substring(0,name.length()-6));
            byte[] b=(byte[])generator.getMethod("dump").invoke(null);
            String path=new ClassReader(b).getClassName()+".class";
            if(files.put(path,b)!=null)throw new IllegalStateException("Duplicate "+path);
        }
        System.out.println("Compiled classes: "+files.size());
        Patch.apply(files);
        for(Path p:list(resources))files.put(resources.relativize(p).toString().replace(File.separatorChar,'/'),Files.readAllBytes(p));
        if(args.length==3)assets(files,Path.of(args[2]));
        Path icon=Path.of("local/icon.png");
        if(Files.isRegularFile(icon))files.put("assets/aeronautics_reforged/icon.png",Files.readAllBytes(icon));
        else {
            String metadata = new String(files.get("fabric.mod.json"),StandardCharsets.UTF_8);
            metadata=metadata.replace("  \"icon\": \"assets/aeronautics_reforged/icon.png\",\n","");
            files.put("fabric.mod.json",metadata.getBytes(StandardCharsets.UTF_8));
        }
        Path out=Path.of(args[1]);Files.createDirectories(out.getParent());
        try(var zip=new ZipOutputStream(Files.newOutputStream(out))){
            for(var e:files.entrySet()){
                var entry=new ZipEntry(e.getKey());
                entry.setTimeLocal(LocalDateTime.of(2026,12,24,0,0));
                zip.putNextEntry(entry);zip.write(e.getValue());zip.closeEntry();
            }
        }
        System.out.println(out+" "+hash(Files.readAllBytes(out)));
    }
}
