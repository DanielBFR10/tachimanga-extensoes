"""Deriva lojas individuais da loja unificada, mantendo os pacotes e a assinatura."""
import ast
import gzip
from pathlib import Path

tree = ast.parse(Path('gerar-indices.py').read_text(encoding='utf-8'))
codec = ast.Module(body=[n for n in tree.body if isinstance(n, ast.FunctionDef) and n.name in {'pack', 'var', 'f', 'fields'}], type_ignores=[])
ns = {'gzip': gzip}
exec(compile(codec, 'gerar-indices.py', 'exec'), ns)
f, fields, pack = (ns[k] for k in ('f', 'fields', 'pack'))
store = dict(fields(gzip.decompress(Path('index.pb').read_bytes())))
entries = {dict(fields(v))[2].decode().rsplit('.', 1)[-1]: v for _, v in fields(store[101])}
for slug, label in [('ink', 'INK'), ('jondomingues', 'JD')]:
    item = entries[slug]
    entry = dict(fields(item))
    icon = dict(fields(entry[3]))[2]
    output = Path('lojas', slug, 'index.pb')
    output.parent.mkdir(parents=True, exist_ok=True)
    output.write_bytes(pack(f(1, entry[1]) + f(2, label) + f(3, store[3]) + f(4, store[4]) + f(5, icon) + f(101, f(1, item))))
