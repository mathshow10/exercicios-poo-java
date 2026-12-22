# Exercícios de POO em Java

[![Conferir](https://github.com/mathshow10/exercicios-poo-java/actions/workflows/conferir.yml/badge.svg)](https://github.com/mathshow10/exercicios-poo-java/actions/workflows/conferir.yml)

Vinte projetos curtos que usei para estudar para a prova de Programação Orientada a Objetos. Todos têm a mesma estrutura,
trocando o assunto: hospital, cinema, banco, pet shop. A ideia é repetir o desenho até ele ficar natural.

## O que cada projeto treina

```mermaid
classDiagram
  class ServicoHospitalar {
    <<interface>>
    calcularCusto(dias)
    calcularCusto(dias, extra)
    obterTipo()
    exibirInfo()
  }
  class AtendimentoBase {
    <<abstract>>
    nome
    descricao
    precoBase
  }
  ServicoHospitalar <|.. AtendimentoBase
  AtendimentoBase <|-- Internacao
  AtendimentoBase <|-- Fisioterapia
  AtendimentoBase <|-- AlimentacaoHospitalar
```

| Conceito | Onde aparece |
|---|---|
| Interface | O contrato que o programa principal usa, sem saber qual classe está por trás |
| Classe abstrata | Guarda o que é comum (nome, descrição, preço) e obriga as filhas a dizer o próprio tipo |
| Herança e `super` | As três subclasses chamam o construtor da classe base e somam um atributo só delas |
| Sobrecarga | `calcularCusto(dias)` e `calcularCusto(dias, extra)` |
| Sobrescrita | Cada subclasse troca o cálculo do adicional |
| Polimorfismo | Um vetor do tipo da interface percorre as três classes no mesmo laço |

## Os temas

| Nº | Tema | Interface | Subclasses |
|---|---|---|---|
| 01 | [Hospital Inteligente](T01_Hospital/src) | `ServicoHospitalar` | `Internacao`, `Fisioterapia`, `AlimentacaoHospitalar` |
| 02 | [Escola de Cursos](T02_Escola/src) | `CursoEscola` | `CursoIngles`, `CursoInformatica`, `ReforcoEscolar` |
| 03 | [Academia Fitness](T03_Academia/src) | `PlanoAcademia` | `Musculacao`, `Natacao`, `Pilates` |
| 04 | [Locadora de Veículos](T04_Locadora/src) | `LocacaoVeiculo` | `AluguelCarro`, `AluguelMoto`, `AluguelCaminhao` |
| 05 | [Estacionamento](T05_Estacionamento/src) | `ServicoEstacionamento` | `VagaCarro`, `VagaMoto`, `VagaCaminhonete` |
| 06 | [Pet Shop](T06_PetShop/src) | `ServicoPetShop` | `BanhoPet`, `TosaPet`, `HospedagemPet` |
| 07 | [Restaurante Delivery](T07_Delivery/src) | `PedidoDelivery` | `Pizza`, `Hamburguer`, `Marmita` |
| 08 | [Cinema](T08_Cinema/src) | `IngressoCinema` | `Sessao2D`, `Sessao3D`, `SessaoIMAX` |
| 09 | [Transportadora](T09_Transportadora/src) | `ServicoFrete` | `EntregaPadrao`, `EntregaExpressa`, `EntregaRefrigerada` |
| 10 | [Plataforma de Streaming](T10_Streaming/src) | `AssinaturaStreaming` | `StreamingFilmes`, `StreamingMusica`, `StreamingJogos` |
| 11 | [Biblioteca](T11_Biblioteca/src) | `EmprestimoBiblioteca` | `EmprestimoLivro`, `EmprestimoRevista`, `ReservaSalaEstudo` |
| 12 | [Banco Digital](T12_Banco/src) | `ServicoBancario` | `ContaCorrente`, `CartaoCredito`, `SeguroVida` |
| 13 | [Oficina Mecânica](T13_Oficina/src) | `ServicoOficina` | `TrocaOleo`, `Alinhamento`, `RevisaoCompleta` |
| 14 | [Companhia Aérea](T14_CompanhiaAerea/src) | `PassagemAerea` | `ClasseEconomica`, `ClasseExecutiva`, `PrimeiraClasse` |
| 15 | [Agência de Viagens](T15_AgenciaViagens/src) | `PacoteViagem` | `PacoteNacional`, `PacoteInternacional`, `Cruzeiro` |
| 16 | [Coworking](T16_Coworking/src) | `EspacoCoworking` | `MesaCompartilhada`, `SalaReuniao`, `Auditorio` |
| 17 | [Operadora de Telecom](T17_Operadora/src) | `PlanoTelecom` | `PlanoInternet`, `PlanoCelular`, `TvAssinatura` |
| 18 | [Lavanderia](T18_Lavanderia/src) | `ServicoLavanderia` | `LavagemRoupa`, `LavagemEdredom`, `LavagemTerno` |
| 19 | [Buffet de Eventos](T19_Buffet/src) | `ServicoEvento` | `FestaInfantil`, `Casamento`, `EventoCorporativo` |
| 20 | [Salão de Beleza](T20_SalaoBeleza/src) | `ServicoSalao` | `CorteCabelo`, `Manicure`, `Coloracao` |

Os enunciados e os valores esperados estão em [ENUNCIADOS_20_TEMAS.md](ENUNCIADOS_20_TEMAS.md).

## Como rodar

No Eclipse: **File > Import > Existing Projects into Workspace** e escolha a pasta de um tema.

No terminal, com o JDK instalado:

```bash
cd T01_Hospital
javac -d bin src/hospital/*.java
java -cp bin hospital.HospitalInteligente
```

## Conferência automática

O [conferir.py](conferir.py) compila os vinte projetos, roda cada um com a entrada `3` e compara os custos impressos com as
tabelas dos enunciados. O GitHub Actions faz isso a cada envio.

```bash
python conferir.py
```
