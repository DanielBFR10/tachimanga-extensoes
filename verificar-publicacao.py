"""Confere se a loja fixa ja entrega uma versao e seu JAR, sem mudar a URL."""
import argparse
import gzip
import runpy
import time
from pathlib import Path
from urllib.request import urlopen

p = argparse.ArgumentParser()
p.add_argument('extension', choices=['Ink', 'Jon Domingues'])
p.add_argument('version')
p.add_argument('--wait', type=int, default=360)
args = p.parse_args()
fields = runpy.run_path('gerar-indices.py')['fields']
url = 'https://raw.githubusercontent.com/DanielBFR10/tachimanga-extensoes/refs/heads/main/index.pb'
deadline = time.monotonic() + args.wait
while True:
    with urlopen(url, timeout=20) as response:
        store = dict(fields(gzip.decompress(response.read())))
    entry = next(e for _, v in fields(store[101]) if (e := dict(fields(v)))[1].decode() == args.extension)
    version = entry[6].decode()
    if version == args.version:
        jar = dict(fields(entry[3]))[501].decode()
        with urlopen(jar, timeout=30) as response:
            if response.read() != Path('loja/jar', jar.rsplit('/', 1)[1]).read_bytes():
                raise SystemExit('JAR remoto diferente do artefato publicado')
        print(f'{args.extension} {version}: indice fixo e JAR verificados')
        break
    if time.monotonic() >= deadline:
        raise SystemExit(f'Indice fixo ainda lista {version}; esperado {args.version}')
    time.sleep(20)
