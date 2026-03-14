public class Carro {

    // Atributto
    private String marca
    private String placa
    private String cor


    // Construtor
    public Carro(String marca, String placa, String cor) {
        this.marca = marca;
        this.placa = placa;
        this.cor = cor;
     }

    // Método
    public string mudarcor() {
        return cor;
    }


    // Getters e Setters
      public String getMarca() {
        return marca;
    }

    public setMarca(String marca) {
        this.marca = marca;
    }

      public String getplaca() {
        return placa;
    }

    public setplaca(String placa) {
        this.placa = placa;
    }


      public String getcor() {
        return cor;;
    }

    public setcor(String cor) {
        this.cor = cor;
    }

    // Método 
    public String toString() {
        return 
                "marca=" + marca + 
                "placa=" + placa +
                "cor=" + cor
                };

}

