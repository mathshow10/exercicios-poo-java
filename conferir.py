"""Compila e roda os 20 projetos e compara a saída com as tabelas de ENUNCIADOS_20_TEMAS.md.

Uso: python conferir.py        (precisa do JDK instalado: javac e java)
Cada programa recebe "3" no teclado, porque os valores das tabelas são para 3 unidades.
"""
import re
import subprocess
import sys
import tempfile
from pathlib import Path

RAIZ = Path(__file__).resolve().parent
sys.stdout.reconfigure(encoding="utf-8")


def reais(texto):
    """'R$ 1.500,00' (tabela), '1500,00' ou '1500.00' (saída do Java, que muda com o idioma) -> 1500.0"""
    n = re.sub(r"[^\d.,]", "", texto)
    inteiro, centavos = re.fullmatch(r"([\d.,]*?)[.,](\d\d)", n).groups()
    return int(re.sub(r"\D", "", inteiro)) + int(centavos) / 100


def esperado():
    """{pasta: [(subclasse, sem extra, com extra), ...]} lido do Markdown."""
    temas = {}
    pasta = None
    for linha in (RAIZ / "ENUNCIADOS_20_TEMAS.md").read_text(encoding="utf-8").splitlines():
        titulo = re.match(r"## \d+\..*\(`(T\d+_\w+)`\)", linha)
        if titulo:
            pasta = titulo[1]
            temas[pasta] = []
        elif pasta and linha.startswith("| `"):
            c = [x.strip() for x in linha.strip("|").split("|")]
            temas[pasta].append((c[0].strip("`"), reais(c[4]), reais(c[5])))
    return temas


def rodar(pasta, saida_classes):
    fontes = sorted((RAIZ / pasta / "src").rglob("*.java"))
    subprocess.run(["javac", "-encoding", "UTF-8", "-d", saida_classes, *map(str, fontes)], check=True)
    principal = next(f for f in fontes if "public static void main" in f.read_text(encoding="utf-8"))
    classe = ".".join(principal.relative_to(RAIZ / pasta / "src").with_suffix("").parts)
    r = subprocess.run(["java", "-cp", saida_classes, classe], input="3\n", capture_output=True, text=True,
                       check=True, timeout=60)
    custos = [reais(v) for v in re.findall(r"^Custo .*?: R\$ ([\d.,]+)\s*$", r.stdout, re.M)]
    return list(zip(custos[::2], custos[1::2]))


def main():
    erros = 0
    temas = esperado()
    for pasta, linhas in temas.items():
        with tempfile.TemporaryDirectory() as classes:
            try:
                obtido = rodar(pasta, classes)
            except (subprocess.SubprocessError, StopIteration) as e:
                obtido = f"não rodou: {e}"
        quero = [(sem, com) for _, sem, com in linhas]
        certo = len(linhas) == 3 and obtido == quero
        erros += not certo
        print(f"{'OK   ' if certo else 'FALHA'} {pasta}" + ("" if certo else f"  esperado {quero}, veio {obtido}"))
    print(f"\n{len(temas) - erros} de {len(temas)} conferem")
    return 1 if erros or len(temas) != 20 else 0


if __name__ == "__main__":
    sys.exit(main())
