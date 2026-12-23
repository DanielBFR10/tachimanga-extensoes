from pathlib import Path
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
 (folder/'index.pb').write_bytes(f(1,name)+f(3,cert)+f(4,f(1,'https://github.com/DanielBFR10/tachimanga-extensoes'))+f(101,f(1,ext)))
make('jondomingues','Jon Domingues','3df1492d857f013f1c706bf0c40cb83f4bd8e35aef5e01d036efbd4f238c5d3a','tachiyomi-pt.jondomingues-v1.6.3.jar',[(6542646052794695013,'Jon Domingues','pt','https://jondomingues.com')],3)
make('ink','Ink','968a83ac4386431689bf15808d612a05c8afc46bb7fdde4f1283e2eb333e31bc','Ink-Tachimanga-v1.6.3.jar',[(i,'Ink — '+n,'pt-BR','https://www.ink.app.br') for i,n in [(4568839772973152825,'Marvel'),(982138557259555217,'DC'),(4137950598768869874,'Star Wars'),(5879188492778139968,'Disney'),(5973108856290691371,'Turma da Mônica'),(6967407498202237183,'Mangás')]],1)
