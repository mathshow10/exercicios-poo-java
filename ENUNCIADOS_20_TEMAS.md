# 20 temas de treino — mesmo molde do Hotel Inteligente

Cada tema é um projeto Eclipse com: 1 interface, 1 classe abstrata que implementa a interface, 3 subclasses (extends + super) e 1 classe com main (Scanner + vetor do tipo da interface = polimorfismo).

Regra do cálculo em todos: **sem extra = precoBase × quantidade**; **com extra = sem extra + (adicional × quantidade)** (a classe abstrata tem um padrão de 20%, que as subclasses sobrescrevem).

Os valores esperados abaixo são para **3** unidades — use para conferir sua saída no Console.

## 01. Hospital Inteligente  (`T01_Hospital`)

Criar a interface ServicoHospitalar com os métodos calcularCusto(int dias), calcularCusto(int dias, boolean extra), obterTipo() e exibirInfo(). Implementar a interface na classe abstrata AtendimentoBase, com os atributos nome, descricao e precoBase. Criar as subclasses Internacao, Fisioterapia e AlimentacaoHospitalar, cada uma com seu atributo específico: Internacao (tipoLeito); Fisioterapia (tipoTratamento); AlimentacaoHospitalar (tipoDieta). Por fim, criar HospitalInteligente com main para solicitar dias de internação/tratamento e exibir os custos com e sem acompanhante.

Interface `ServicoHospitalar` · abstrata `AtendimentoBase` · principal `HospitalInteligente` · unidade `dias` · extra: acompanhante

| Subclasse | Atributo | Preço-base | Adicional | Sem extra (3) | Com extra (3) |
|---|---|---|---|---|---|
| `Internacao` | `tipoLeito` | R$ 500,00 | R$ 150,00 | R$ 1.500,00 | R$ 1.950,00 |
| `Fisioterapia` | `tipoTratamento` | R$ 120,00 | R$ 40,00 | R$ 360,00 | R$ 480,00 |
| `AlimentacaoHospitalar` | `tipoDieta` | R$ 60,00 | R$ 25,00 | R$ 180,00 | R$ 255,00 |

## 02. Escola de Cursos  (`T02_Escola`)

Criar a interface CursoEscola com os métodos calcularCusto(int meses), calcularCusto(int meses, boolean extra), obterTipo() e exibirInfo(). Implementar a interface na classe abstrata CursoBase, com os atributos nome, descricao e precoBase. Criar as subclasses CursoIngles, CursoInformatica e ReforcoEscolar, cada uma com seu atributo específico: CursoIngles (nivel); CursoInformatica (software); ReforcoEscolar (disciplina). Por fim, criar EscolaInteligente com main para solicitar meses de curso e exibir os custos com e sem material didático.

Interface `CursoEscola` · abstrata `CursoBase` · principal `EscolaInteligente` · unidade `meses` · extra: material didático

| Subclasse | Atributo | Preço-base | Adicional | Sem extra (3) | Com extra (3) |
|---|---|---|---|---|---|
| `CursoIngles` | `nivel` | R$ 250,00 | R$ 80,00 | R$ 750,00 | R$ 990,00 |
| `CursoInformatica` | `software` | R$ 180,00 | R$ 60,00 | R$ 540,00 | R$ 720,00 |
| `ReforcoEscolar` | `disciplina` | R$ 150,00 | R$ 50,00 | R$ 450,00 | R$ 600,00 |

## 03. Academia Fitness  (`T03_Academia`)

Criar a interface PlanoAcademia com os métodos calcularCusto(int meses), calcularCusto(int meses, boolean extra), obterTipo() e exibirInfo(). Implementar a interface na classe abstrata PlanoBase, com os atributos nome, descricao e precoBase. Criar as subclasses Musculacao, Natacao e Pilates, cada uma com seu atributo específico: Musculacao (turno); Natacao (estilo); Pilates (tipoAula). Por fim, criar AcademiaInteligente com main para solicitar meses de plano e exibir os custos com e sem personal trainer.

Interface `PlanoAcademia` · abstrata `PlanoBase` · principal `AcademiaInteligente` · unidade `meses` · extra: personal trainer

| Subclasse | Atributo | Preço-base | Adicional | Sem extra (3) | Com extra (3) |
|---|---|---|---|---|---|
| `Musculacao` | `turno` | R$ 100,00 | R$ 40,00 | R$ 300,00 | R$ 420,00 |
| `Natacao` | `estilo` | R$ 150,00 | R$ 50,00 | R$ 450,00 | R$ 600,00 |
| `Pilates` | `tipoAula` | R$ 200,00 | R$ 60,00 | R$ 600,00 | R$ 780,00 |

## 04. Locadora de Veículos  (`T04_Locadora`)

Criar a interface LocacaoVeiculo com os métodos calcularCusto(int dias), calcularCusto(int dias, boolean extra), obterTipo() e exibirInfo(). Implementar a interface na classe abstrata LocacaoBase, com os atributos nome, descricao e precoBase. Criar as subclasses AluguelCarro, AluguelMoto e AluguelCaminhao, cada uma com seu atributo específico: AluguelCarro (categoria); AluguelMoto (cilindrada); AluguelCaminhao (capacidade). Por fim, criar LocadoraInteligente com main para solicitar dias de aluguel e exibir os custos com e sem seguro total.

Interface `LocacaoVeiculo` · abstrata `LocacaoBase` · principal `LocadoraInteligente` · unidade `dias` · extra: seguro total

| Subclasse | Atributo | Preço-base | Adicional | Sem extra (3) | Com extra (3) |
|---|---|---|---|---|---|
| `AluguelCarro` | `categoria` | R$ 150,00 | R$ 50,00 | R$ 450,00 | R$ 600,00 |
| `AluguelMoto` | `cilindrada` | R$ 80,00 | R$ 25,00 | R$ 240,00 | R$ 315,00 |
| `AluguelCaminhao` | `capacidade` | R$ 400,00 | R$ 120,00 | R$ 1.200,00 | R$ 1.560,00 |

## 05. Estacionamento  (`T05_Estacionamento`)

Criar a interface ServicoEstacionamento com os métodos calcularCusto(int horas), calcularCusto(int horas, boolean extra), obterTipo() e exibirInfo(). Implementar a interface na classe abstrata VagaBase, com os atributos nome, descricao e precoBase. Criar as subclasses VagaCarro, VagaMoto e VagaCaminhonete, cada uma com seu atributo específico: VagaCarro (placa); VagaMoto (placa); VagaCaminhonete (placa). Por fim, criar EstacionamentoInteligente com main para solicitar horas de permanência e exibir os custos com e sem manobrista.

Interface `ServicoEstacionamento` · abstrata `VagaBase` · principal `EstacionamentoInteligente` · unidade `horas` · extra: manobrista

| Subclasse | Atributo | Preço-base | Adicional | Sem extra (3) | Com extra (3) |
|---|---|---|---|---|---|
| `VagaCarro` | `placa` | R$ 10,00 | R$ 5,00 | R$ 30,00 | R$ 45,00 |
| `VagaMoto` | `placa` | R$ 5,00 | R$ 2,00 | R$ 15,00 | R$ 21,00 |
| `VagaCaminhonete` | `placa` | R$ 15,00 | R$ 7,00 | R$ 45,00 | R$ 66,00 |

## 06. Pet Shop  (`T06_PetShop`)

Criar a interface ServicoPetShop com os métodos calcularCusto(int sessoes), calcularCusto(int sessoes, boolean extra), obterTipo() e exibirInfo(). Implementar a interface na classe abstrata ServicoPetBase, com os atributos nome, descricao e precoBase. Criar as subclasses BanhoPet, TosaPet e HospedagemPet, cada uma com seu atributo específico: BanhoPet (porte); TosaPet (tipoTosa); HospedagemPet (especie). Por fim, criar PetShopInteligente com main para solicitar sessões/diárias e exibir os custos com e sem serviço extra.

Interface `ServicoPetShop` · abstrata `ServicoPetBase` · principal `PetShopInteligente` · unidade `sessoes` · extra: serviço extra

| Subclasse | Atributo | Preço-base | Adicional | Sem extra (3) | Com extra (3) |
|---|---|---|---|---|---|
| `BanhoPet` | `porte` | R$ 50,00 | R$ 20,00 | R$ 150,00 | R$ 210,00 |
| `TosaPet` | `tipoTosa` | R$ 70,00 | R$ 25,00 | R$ 210,00 | R$ 285,00 |
| `HospedagemPet` | `especie` | R$ 90,00 | R$ 30,00 | R$ 270,00 | R$ 360,00 |

## 07. Restaurante Delivery  (`T07_Delivery`)

Criar a interface PedidoDelivery com os métodos calcularCusto(int quantidade), calcularCusto(int quantidade, boolean extra), obterTipo() e exibirInfo(). Implementar a interface na classe abstrata PedidoBase, com os atributos nome, descricao e precoBase. Criar as subclasses Pizza, Hamburguer e Marmita, cada uma com seu atributo específico: Pizza (sabor); Hamburguer (ponto); Marmita (prato). Por fim, criar DeliveryInteligente com main para solicitar itens (quantidade) e exibir os custos com e sem adicionais.

Interface `PedidoDelivery` · abstrata `PedidoBase` · principal `DeliveryInteligente` · unidade `quantidade` · extra: adicionais

| Subclasse | Atributo | Preço-base | Adicional | Sem extra (3) | Com extra (3) |
|---|---|---|---|---|---|
| `Pizza` | `sabor` | R$ 45,00 | R$ 10,00 | R$ 135,00 | R$ 165,00 |
| `Hamburguer` | `ponto` | R$ 30,00 | R$ 8,00 | R$ 90,00 | R$ 114,00 |
| `Marmita` | `prato` | R$ 25,00 | R$ 6,00 | R$ 75,00 | R$ 93,00 |

## 08. Cinema  (`T08_Cinema`)

Criar a interface IngressoCinema com os métodos calcularCusto(int quantidade), calcularCusto(int quantidade, boolean extra), obterTipo() e exibirInfo(). Implementar a interface na classe abstrata IngressoBase, com os atributos nome, descricao e precoBase. Criar as subclasses Sessao2D, Sessao3D e SessaoIMAX, cada uma com seu atributo específico: Sessao2D (filme); Sessao3D (filme); SessaoIMAX (filme). Por fim, criar CinemaInteligente com main para solicitar ingressos (quantidade) e exibir os custos com e sem combo pipoca.

Interface `IngressoCinema` · abstrata `IngressoBase` · principal `CinemaInteligente` · unidade `quantidade` · extra: combo pipoca

| Subclasse | Atributo | Preço-base | Adicional | Sem extra (3) | Com extra (3) |
|---|---|---|---|---|---|
| `Sessao2D` | `filme` | R$ 25,00 | R$ 10,00 | R$ 75,00 | R$ 105,00 |
| `Sessao3D` | `filme` | R$ 35,00 | R$ 12,00 | R$ 105,00 | R$ 141,00 |
| `SessaoIMAX` | `filme` | R$ 50,00 | R$ 15,00 | R$ 150,00 | R$ 195,00 |

## 09. Transportadora  (`T09_Transportadora`)

Criar a interface ServicoFrete com os métodos calcularCusto(int km), calcularCusto(int km, boolean extra), obterTipo() e exibirInfo(). Implementar a interface na classe abstrata FreteBase, com os atributos nome, descricao e precoBase. Criar as subclasses EntregaPadrao, EntregaExpressa e EntregaRefrigerada, cada uma com seu atributo específico: EntregaPadrao (tipoCarga); EntregaExpressa (prazo); EntregaRefrigerada (temperatura). Por fim, criar TransportadoraInteligente com main para solicitar quilômetros (km) e exibir os custos com e sem seguro da carga.

Interface `ServicoFrete` · abstrata `FreteBase` · principal `TransportadoraInteligente` · unidade `km` · extra: seguro da carga

| Subclasse | Atributo | Preço-base | Adicional | Sem extra (3) | Com extra (3) |
|---|---|---|---|---|---|
| `EntregaPadrao` | `tipoCarga` | R$ 2,00 | R$ 0,50 | R$ 6,00 | R$ 7,50 |
| `EntregaExpressa` | `prazo` | R$ 3,50 | R$ 1,00 | R$ 10,50 | R$ 13,50 |
| `EntregaRefrigerada` | `temperatura` | R$ 4,00 | R$ 1,50 | R$ 12,00 | R$ 16,50 |

## 10. Plataforma de Streaming  (`T10_Streaming`)

Criar a interface AssinaturaStreaming com os métodos calcularCusto(int meses), calcularCusto(int meses, boolean extra), obterTipo() e exibirInfo(). Implementar a interface na classe abstrata AssinaturaBase, com os atributos nome, descricao e precoBase. Criar as subclasses StreamingFilmes, StreamingMusica e StreamingJogos, cada uma com seu atributo específico: StreamingFilmes (qualidade); StreamingMusica (planoMusica); StreamingJogos (plataforma). Por fim, criar StreamingInteligente com main para solicitar meses de assinatura e exibir os custos com e sem pacote premium.

Interface `AssinaturaStreaming` · abstrata `AssinaturaBase` · principal `StreamingInteligente` · unidade `meses` · extra: pacote premium

| Subclasse | Atributo | Preço-base | Adicional | Sem extra (3) | Com extra (3) |
|---|---|---|---|---|---|
| `StreamingFilmes` | `qualidade` | R$ 40,00 | R$ 15,00 | R$ 120,00 | R$ 165,00 |
| `StreamingMusica` | `planoMusica` | R$ 22,00 | R$ 8,00 | R$ 66,00 | R$ 90,00 |
| `StreamingJogos` | `plataforma` | R$ 50,00 | R$ 20,00 | R$ 150,00 | R$ 210,00 |

## 11. Biblioteca  (`T11_Biblioteca`)

Criar a interface EmprestimoBiblioteca com os métodos calcularCusto(int dias), calcularCusto(int dias, boolean extra), obterTipo() e exibirInfo(). Implementar a interface na classe abstrata EmprestimoBase, com os atributos nome, descricao e precoBase. Criar as subclasses EmprestimoLivro, EmprestimoRevista e ReservaSalaEstudo, cada uma com seu atributo específico: EmprestimoLivro (genero); EmprestimoRevista (edicao); ReservaSalaEstudo (sala). Por fim, criar BibliotecaInteligente com main para solicitar dias de empréstimo/uso e exibir os custos com e sem entrega em domicílio.

Interface `EmprestimoBiblioteca` · abstrata `EmprestimoBase` · principal `BibliotecaInteligente` · unidade `dias` · extra: entrega em domicílio

| Subclasse | Atributo | Preço-base | Adicional | Sem extra (3) | Com extra (3) |
|---|---|---|---|---|---|
| `EmprestimoLivro` | `genero` | R$ 2,00 | R$ 1,00 | R$ 6,00 | R$ 9,00 |
| `EmprestimoRevista` | `edicao` | R$ 1,00 | R$ 0,50 | R$ 3,00 | R$ 4,50 |
| `ReservaSalaEstudo` | `sala` | R$ 10,00 | R$ 5,00 | R$ 30,00 | R$ 45,00 |

## 12. Banco Digital  (`T12_Banco`)

Criar a interface ServicoBancario com os métodos calcularCusto(int meses), calcularCusto(int meses, boolean extra), obterTipo() e exibirInfo(). Implementar a interface na classe abstrata ServicoBancarioBase, com os atributos nome, descricao e precoBase. Criar as subclasses ContaCorrente, CartaoCredito e SeguroVida, cada uma com seu atributo específico: ContaCorrente (tipoConta); CartaoCredito (bandeira); SeguroVida (cobertura). Por fim, criar BancoInteligente com main para solicitar meses de contratação e exibir os custos com e sem pacote de proteção.

Interface `ServicoBancario` · abstrata `ServicoBancarioBase` · principal `BancoInteligente` · unidade `meses` · extra: pacote de proteção

| Subclasse | Atributo | Preço-base | Adicional | Sem extra (3) | Com extra (3) |
|---|---|---|---|---|---|
| `ContaCorrente` | `tipoConta` | R$ 15,00 | R$ 5,00 | R$ 45,00 | R$ 60,00 |
| `CartaoCredito` | `bandeira` | R$ 25,00 | R$ 10,00 | R$ 75,00 | R$ 105,00 |
| `SeguroVida` | `cobertura` | R$ 60,00 | R$ 20,00 | R$ 180,00 | R$ 240,00 |

## 13. Oficina Mecânica  (`T13_Oficina`)

Criar a interface ServicoOficina com os métodos calcularCusto(int horas), calcularCusto(int horas, boolean extra), obterTipo() e exibirInfo(). Implementar a interface na classe abstrata ServicoMecanicoBase, com os atributos nome, descricao e precoBase. Criar as subclasses TrocaOleo, Alinhamento e RevisaoCompleta, cada uma com seu atributo específico: TrocaOleo (tipoOleo); Alinhamento (aro); RevisaoCompleta (quilometragem). Por fim, criar OficinaInteligente com main para solicitar horas de serviço e exibir os custos com e sem peças originais.

Interface `ServicoOficina` · abstrata `ServicoMecanicoBase` · principal `OficinaInteligente` · unidade `horas` · extra: peças originais

| Subclasse | Atributo | Preço-base | Adicional | Sem extra (3) | Com extra (3) |
|---|---|---|---|---|---|
| `TrocaOleo` | `tipoOleo` | R$ 80,00 | R$ 30,00 | R$ 240,00 | R$ 330,00 |
| `Alinhamento` | `aro` | R$ 60,00 | R$ 20,00 | R$ 180,00 | R$ 240,00 |
| `RevisaoCompleta` | `quilometragem` | R$ 150,00 | R$ 50,00 | R$ 450,00 | R$ 600,00 |

## 14. Companhia Aérea  (`T14_CompanhiaAerea`)

Criar a interface PassagemAerea com os métodos calcularCusto(int passageiros), calcularCusto(int passageiros, boolean extra), obterTipo() e exibirInfo(). Implementar a interface na classe abstrata PassagemBase, com os atributos nome, descricao e precoBase. Criar as subclasses ClasseEconomica, ClasseExecutiva e PrimeiraClasse, cada uma com seu atributo específico: ClasseEconomica (assento); ClasseExecutiva (servicoBordo); PrimeiraClasse (lounge). Por fim, criar CompanhiaAereaInteligente com main para solicitar passageiros e exibir os custos com e sem bagagem extra.

Interface `PassagemAerea` · abstrata `PassagemBase` · principal `CompanhiaAereaInteligente` · unidade `passageiros` · extra: bagagem extra

| Subclasse | Atributo | Preço-base | Adicional | Sem extra (3) | Com extra (3) |
|---|---|---|---|---|---|
| `ClasseEconomica` | `assento` | R$ 800,00 | R$ 150,00 | R$ 2.400,00 | R$ 2.850,00 |
| `ClasseExecutiva` | `servicoBordo` | R$ 2.500,00 | R$ 300,00 | R$ 7.500,00 | R$ 8.400,00 |
| `PrimeiraClasse` | `lounge` | R$ 6.000,00 | R$ 500,00 | R$ 18.000,00 | R$ 19.500,00 |

## 15. Agência de Viagens  (`T15_AgenciaViagens`)

Criar a interface PacoteViagem com os métodos calcularCusto(int dias), calcularCusto(int dias, boolean extra), obterTipo() e exibirInfo(). Implementar a interface na classe abstrata PacoteBase, com os atributos nome, descricao e precoBase. Criar as subclasses PacoteNacional, PacoteInternacional e Cruzeiro, cada uma com seu atributo específico: PacoteNacional (destino); PacoteInternacional (pais); Cruzeiro (navio). Por fim, criar AgenciaViagensInteligente com main para solicitar dias de viagem e exibir os custos com e sem passeios guiados.

Interface `PacoteViagem` · abstrata `PacoteBase` · principal `AgenciaViagensInteligente` · unidade `dias` · extra: passeios guiados

| Subclasse | Atributo | Preço-base | Adicional | Sem extra (3) | Com extra (3) |
|---|---|---|---|---|---|
| `PacoteNacional` | `destino` | R$ 300,00 | R$ 100,00 | R$ 900,00 | R$ 1.200,00 |
| `PacoteInternacional` | `pais` | R$ 900,00 | R$ 250,00 | R$ 2.700,00 | R$ 3.450,00 |
| `Cruzeiro` | `navio` | R$ 1.200,00 | R$ 300,00 | R$ 3.600,00 | R$ 4.500,00 |

## 16. Coworking  (`T16_Coworking`)

Criar a interface EspacoCoworking com os métodos calcularCusto(int horas), calcularCusto(int horas, boolean extra), obterTipo() e exibirInfo(). Implementar a interface na classe abstrata EspacoBase, com os atributos nome, descricao e precoBase. Criar as subclasses MesaCompartilhada, SalaReuniao e Auditorio, cada uma com seu atributo específico: MesaCompartilhada (andar); SalaReuniao (capacidade); Auditorio (lugares). Por fim, criar CoworkingInteligente com main para solicitar horas de uso e exibir os custos com e sem café e equipamentos.

Interface `EspacoCoworking` · abstrata `EspacoBase` · principal `CoworkingInteligente` · unidade `horas` · extra: café e equipamentos

| Subclasse | Atributo | Preço-base | Adicional | Sem extra (3) | Com extra (3) |
|---|---|---|---|---|---|
| `MesaCompartilhada` | `andar` | R$ 15,00 | R$ 5,00 | R$ 45,00 | R$ 60,00 |
| `SalaReuniao` | `capacidade` | R$ 60,00 | R$ 20,00 | R$ 180,00 | R$ 240,00 |
| `Auditorio` | `lugares` | R$ 200,00 | R$ 60,00 | R$ 600,00 | R$ 780,00 |

## 17. Operadora de Telecom  (`T17_Operadora`)

Criar a interface PlanoTelecom com os métodos calcularCusto(int meses), calcularCusto(int meses, boolean extra), obterTipo() e exibirInfo(). Implementar a interface na classe abstrata PlanoBase, com os atributos nome, descricao e precoBase. Criar as subclasses PlanoInternet, PlanoCelular e TvAssinatura, cada uma com seu atributo específico: PlanoInternet (velocidade); PlanoCelular (franquia); TvAssinatura (pacote). Por fim, criar OperadoraInteligente com main para solicitar meses de plano e exibir os custos com e sem pacote adicional.

Interface `PlanoTelecom` · abstrata `PlanoBase` · principal `OperadoraInteligente` · unidade `meses` · extra: pacote adicional

| Subclasse | Atributo | Preço-base | Adicional | Sem extra (3) | Com extra (3) |
|---|---|---|---|---|---|
| `PlanoInternet` | `velocidade` | R$ 100,00 | R$ 30,00 | R$ 300,00 | R$ 390,00 |
| `PlanoCelular` | `franquia` | R$ 60,00 | R$ 20,00 | R$ 180,00 | R$ 240,00 |
| `TvAssinatura` | `pacote` | R$ 120,00 | R$ 40,00 | R$ 360,00 | R$ 480,00 |

## 18. Lavanderia  (`T18_Lavanderia`)

Criar a interface ServicoLavanderia com os métodos calcularCusto(int pecas), calcularCusto(int pecas, boolean extra), obterTipo() e exibirInfo(). Implementar a interface na classe abstrata LavagemBase, com os atributos nome, descricao e precoBase. Criar as subclasses LavagemRoupa, LavagemEdredom e LavagemTerno, cada uma com seu atributo específico: LavagemRoupa (tecido); LavagemEdredom (tamanho); LavagemTerno (cor). Por fim, criar LavanderiaInteligente com main para solicitar peças e exibir os custos com e sem passar e embalar.

Interface `ServicoLavanderia` · abstrata `LavagemBase` · principal `LavanderiaInteligente` · unidade `pecas` · extra: passar e embalar

| Subclasse | Atributo | Preço-base | Adicional | Sem extra (3) | Com extra (3) |
|---|---|---|---|---|---|
| `LavagemRoupa` | `tecido` | R$ 8,00 | R$ 3,00 | R$ 24,00 | R$ 33,00 |
| `LavagemEdredom` | `tamanho` | R$ 35,00 | R$ 10,00 | R$ 105,00 | R$ 135,00 |
| `LavagemTerno` | `cor` | R$ 40,00 | R$ 12,00 | R$ 120,00 | R$ 156,00 |

## 19. Buffet de Eventos  (`T19_Buffet`)

Criar a interface ServicoEvento com os métodos calcularCusto(int convidados), calcularCusto(int convidados, boolean extra), obterTipo() e exibirInfo(). Implementar a interface na classe abstrata EventoBase, com os atributos nome, descricao e precoBase. Criar as subclasses FestaInfantil, Casamento e EventoCorporativo, cada uma com seu atributo específico: FestaInfantil (tema); Casamento (estilo); EventoCorporativo (empresa). Por fim, criar BuffetInteligente com main para solicitar convidados e exibir os custos com e sem decoração especial.

Interface `ServicoEvento` · abstrata `EventoBase` · principal `BuffetInteligente` · unidade `convidados` · extra: decoração especial

| Subclasse | Atributo | Preço-base | Adicional | Sem extra (3) | Com extra (3) |
|---|---|---|---|---|---|
| `FestaInfantil` | `tema` | R$ 45,00 | R$ 15,00 | R$ 135,00 | R$ 180,00 |
| `Casamento` | `estilo` | R$ 120,00 | R$ 40,00 | R$ 360,00 | R$ 480,00 |
| `EventoCorporativo` | `empresa` | R$ 80,00 | R$ 25,00 | R$ 240,00 | R$ 315,00 |

## 20. Salão de Beleza  (`T20_SalaoBeleza`)

Criar a interface ServicoSalao com os métodos calcularCusto(int sessoes), calcularCusto(int sessoes, boolean extra), obterTipo() e exibirInfo(). Implementar a interface na classe abstrata ServicoBelezaBase, com os atributos nome, descricao e precoBase. Criar as subclasses CorteCabelo, Manicure e Coloracao, cada uma com seu atributo específico: CorteCabelo (estilo); Manicure (tipoEsmalte); Coloracao (cor). Por fim, criar SalaoInteligente com main para solicitar sessões e exibir os custos com e sem hidratação.

Interface `ServicoSalao` · abstrata `ServicoBelezaBase` · principal `SalaoInteligente` · unidade `sessoes` · extra: hidratação

| Subclasse | Atributo | Preço-base | Adicional | Sem extra (3) | Com extra (3) |
|---|---|---|---|---|---|
| `CorteCabelo` | `estilo` | R$ 40,00 | R$ 15,00 | R$ 120,00 | R$ 165,00 |
| `Manicure` | `tipoEsmalte` | R$ 35,00 | R$ 10,00 | R$ 105,00 | R$ 135,00 |
| `Coloracao` | `cor` | R$ 120,00 | R$ 40,00 | R$ 360,00 | R$ 480,00 |

