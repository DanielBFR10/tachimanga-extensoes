from pathlib import Path
import gzip
def pack(data): return gzip.compress(data, mtime=0)
def var(n):
 b=bytearray()
 while n>=128:b.append((n&127)|128);n>>=7
 b.append(n);return bytes(b)
def f(k,v):
 if isinstance(v,int):return var(k*8)+var(v)
 if isinstance(v,str):v=v.encode()
 return var(k*8+2)+var(len(v))+v
base='https://raw.githubusercontent.com/DanielBFR10/tachimanga-extensoes/main/'
def make(slug,name,cert,jar,sources,warning):
 resource=f(1,base+'apk/tachiyomi-pt.jondomingues-v1.6.3.apk' if slug=='jondomingues' else '')+f(2,base+'icon/'+slug+'.png')+f(501,base+'jar/'+jar)
 ext=f(1,name)+f(2,'eu.kanade.tachiyomi.extension.pt.'+slug)+f(3,resource)+f(4,'1.6')+f(5,106003)+f(6,'1.6.3')+f(7,warning)
 for id,title,lang,url in sources:ext+=f(8,f(1,id)+f(2,title)+f(3,lang)+f(4,url))
 folder=Path(slug);folder.mkdir(exist_ok=True)
 (folder/'index.pb').write_bytes(pack(f(1,name)+f(2,{"ink":"INK","jondomingues":"JD"}[slug])+f(3,cert)+f(4,f(1,'https://github.com/DanielBFR10/tachimanga-extensoes'))+f(101,f(1,ext))))
make('jondomingues','Jon Domingues','3df1492d857f013f1c706bf0c40cb83f4bd8e35aef5e01d036efbd4f238c5d3a','tachiyomi-pt.jondomingues-v1.6.3.jar',[(6542646052794695013,'Jon Domingues','pt','https://jondomingues.com')],3)
make('ink','Ink','968a83ac4386431689bf15808d612a05c8afc46bb7fdde4f1283e2eb333e31bc','Ink-Tachimanga-v1.6.3.jar',[(i,'Ink — '+n,'pt-BR','https://www.ink.app.br') for i,n in [(4568839772973152825,'Marvel'),(982138557259555217,'DC'),(4137950598768869874,'Star Wars'),(5879188492778139968,'Disney'),(5973108856290691371,'Turma da Mônica'),(6967407498202237183,'Mangás')]],1)

# Unified iOS store.
import os
def fields(data):
 def read(i):
  n=s=0
  while True:
   b=data[i];i+=1;n|=(b&127)<<s;s+=7
   if not b&128:return n,i
 i=0
 while i<len(data):
  k,i=read(i)
  if k&7==0:v,i=read(i)
  else:
   assert k&7==2
   size,i=read(i);v=data[i:i+size];i+=size
  yield k>>3,v
def unified(cert):
 result=b''
 for slug in ('jondomingues','ink'):
  item=dict(fields(dict(fields(gzip.decompress(Path(slug,'index.pb').read_bytes())))[101]))[1]
  ext=b''
  for k,v in fields(item):
   if k==3:
    v=b''.join(f(a,b'' if a==1 else b.replace(b'/main/jar/',b'/main/loja/jar/').replace(b'1.6.3',b'1.6.10' if slug=='ink' else b'1.6.7') if a==501 else b.replace(b'.png',b'_icone_hellblazer_v03.png' if slug=='ink' else b'_icone_capa_v02.png')) for a,b in fields(v))
   elif k==5:v=106010 if slug=='ink' else 106007
   elif k==6:v=b'1.6.10' if slug=='ink' else b'1.6.7'
   elif k==8 and slug=='jondomingues':v=b''.join(f(a,b'pt-BR' if a==3 else b) for a,b in fields(v))
   ext+=f(k,v)
  if slug=='ink':ext+=f(8,f(1,7550547644714978956)+f(2,'Ink — Tudo')+f(3,'pt-BR')+f(4,'https://www.ink.app.br'))
  result+=f(1,ext)
 Path('index.pb').write_bytes(pack(f(1,'Tachimanga Extensoes')+f(2,'EXT')+f(3,cert)+f(4,f(1,'https://github.com/DanielBFR10/tachimanga-extensoes'))+f(5,base+'icon/jondomingues.png')+f(101,result)))
if os.environ.get('JD_CERT'):unified(os.environ['JD_CERT'])
