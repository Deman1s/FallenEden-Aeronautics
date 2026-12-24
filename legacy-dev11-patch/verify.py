"""Check that only the intended entries changed and all new internal references resolve."""
import sys, zipfile, struct,json
def parse(data):
    pos=8
    def u2():
        nonlocal pos
        pos+=2
        return int.from_bytes(data[pos-2:pos],'big')
    pool=[None]*u2()
    i=1
    while i<len(pool):
        tag=data[pos];pos+=1
        if tag==1:
            size=u2();pool[i]=data[pos:pos+size].decode('utf8','replace');pos+=size
        elif tag in (9,10,11,12):pool[i]=(tag,u2(),u2())
        elif tag==7:pool[i]=u2()
        elif tag in (5,6):pos+=8;i+=1
        else:pos+={3:4,4:4,8:2,15:3,16:2,17:4,18:4,19:2,20:2}[tag]
        i+=1
    refs=set()
    for node in pool:
        if isinstance(node,tuple) and node[0]!=12:
            t,c,d=node
            _,name,desc=pool[d]
            refs.add((pool[pool[c]],pool[name],pool[desc]))
    pos+=4
    parent=pool[pool[u2()]]
    n=u2()
    parents=[parent]+[pool[pool[u2()]] for _ in range(n)]
    members=set()
    for _ in range(2):
        for _ in range(u2()):
            pos+=2
            members.add((pool[u2()],pool[u2()]))
            for _ in range(u2()):
                pos+=2
                length=int.from_bytes(data[pos:pos+4],'big');pos+=4+length
    return parents,members,refs
a,b=map(zipfile.ZipFile,sys.argv[1:])
assert b.testzip() is None and a.namelist()==b.namelist()
changes=[k for k in b.namelist() if a.read(k)!=b.read(k)]
assert len(changes)==13 and 'fabric.mod.json' in changes
assert json.loads(b.read('fabric.mod.json'))['version'].endswith('dev11-local')
cache={}
def check(c,n,d):
    if c+'.class' not in b.namelist():return False
    if c not in cache:cache[c]=parse(b.read(c+'.class'))
    parents,members,_=cache[c]
    return (n,d) in members or any(check(p,n,d) for p in parents)
for k in changes:
    if not k.endswith('.class'):continue
    new=parse(b.read(k))[2]
    for c,n,d in new-parse(a.read(k))[2]:
        if c+'.class' in b.namelist():assert check(c,n,d),(c,n,d)
    if 'BoreheadItem' in k:assert any(n=='onSuccess' for c,n,d in new)
    if 'ServerHandleHoldingHandler' in k:assert any(n=='clear' for c,n,d in new)
    if 'SimulatedFabric' in k:assert any(n=='fe$reset' for c,n,d in new)
print('PASS internal linkage and ZIP contents')
