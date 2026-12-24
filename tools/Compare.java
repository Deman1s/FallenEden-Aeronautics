import java.util.zip.*;import java.util.*;import org.objectweb.asm.*;import org.objectweb.asm.tree.*;
class Compare{
 static byte[] normalize(byte[] b){ClassNode n=new ClassNode();new ClassReader(b).accept(n,0);ClassWriter w=new ClassWriter(0);n.accept(w);return w.toByteArray();}
 public static void main(String[] args)throws Exception{
 var a=new ZipFile(args[0]);var b=new ZipFile(args[1]);int same=0,norm=0,fail=0;
 for(var f:Collections.list(a.entries())){
  var k=f.getName();byte[] x=a.getInputStream(f).readAllBytes(), y=b.getInputStream(b.getEntry(k)).readAllBytes();
  if(Arrays.equals(x,y))same++;else if(k.endsWith(".class")&&Arrays.equals(normalize(x),normalize(y)))norm++;else{fail++;System.out.println(k);}
 }System.out.println(same+" identical, "+norm+" normalized, "+fail+" failed");if(fail>0||a.size()!=b.size())throw new Error();
 }}
