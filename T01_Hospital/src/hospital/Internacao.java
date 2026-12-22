package hospital;

public class Internacao extends AtendimentoBase {

    private String tipoLeito;

    public Internacao(String nome, String descricao,
            double precoBase, String tipoLeito) {
        super(nome, descricao, precoBase); // 1a linha: construtor da superclasse
        this.tipoLeito = tipoLeito;
    }

    @Override
    public double calcularCusto(int dias) {
        return precoBase * dias;
    }

    // Sobrescrita (override): extra de R$ 150 por unidade (dias)
    @Override
    public double calcularCusto(int dias, boolean extra) {
        double custo = calcularCusto(dias);
        if (extra) {
            custo += 150 * dias;
        }
        return custo;
    }

    @Override
    public String obterTipo() {
        return "Internacao";
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Tipo de Leito: " + tipoLeito);
    }

    public String getTipoLeito() {
        return tipoLeito;
    }

    public void setTipoLeito(String tipoLeito) {
        this.tipoLeito = tipoLeito;
    }
}
