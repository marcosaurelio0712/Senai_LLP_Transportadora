import java.util.Scanner;

interface Transporte {
    double calcularFrete(double peso, double altura, double largura, double distancia);
}

abstract class Veiculo implements Transporte {
    private int anoFabricacao;
    private String marca;
    private String modelo;
    private String propulsao;

    public int getAnoFabricacao() {
        return anoFabricacao;
    }

    public void setAnoFabricacao(int anoFabricacao) {
        this.anoFabricacao = anoFabricacao;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getPropulsao() {
        return propulsao;
    }

    public void setPropulsao(String propulsao) {
        this.propulsao = propulsao;
    }
}

abstract class VeiculoTerreste extends Veiculo {
    private int qtdeRodas;
    private int qtdePortas;
    private String placa;
    private String chassi;

    public int getQtdeRodas() {
        return qtdeRodas;
    }

    public void setQtdeRodas(int qtdeRodas) {
        this.qtdeRodas = qtdeRodas;
    }

    public int getQtdePortas() {
        return qtdePortas;
    }

    public void setQtdePortas(int qtdePortas) {
        this.qtdePortas = qtdePortas;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getChassi() {
        return chassi;
    }

    public void setChassi(String chassi) {
        this.chassi = chassi;
    }
}

abstract class VeiculoAereo extends Veiculo {
    private String registroAeronauticoBrasileiro;
    private int qtdeMotores;

    public String getRegistroAeronauticoBrasileiro() {
        return registroAeronauticoBrasileiro;
    }

    public void setRegistroAeronauticoBrasileiro(String registroAeronauticoBrasileiro) {
        this.registroAeronauticoBrasileiro = registroAeronauticoBrasileiro;
    }

    public int getQtdeMotores() {
        return qtdeMotores;
    }

    public void setQtdeMotores(int qtdeMotores) {
        this.qtdeMotores = qtdeMotores;
    }
}

abstract class VeiculoFluvial extends Veiculo {
    private String numeroRegistroMarinha;
    private double boca;
    private double caladoAereo;

    public String getNumeroRegistroMarinha() {
        return numeroRegistroMarinha;
    }

    public void setNumeroRegistroMarinha(String numeroRegistroMarinha) {
        this.numeroRegistroMarinha = numeroRegistroMarinha;
    }

    public double getBoca() {
        return boca;
    }

    public void setBoca(double boca) {
        this.boca = boca;
    }

    public double getCaladoAereo() {
        return caladoAereo;
    }

    public void setCaladoAereo(double caladoAereo) {
        this.caladoAereo = caladoAereo;
    }
}

class Caminhao extends VeiculoTerreste {
    private int qtdeEixos;
    private double capacidade;
    private String carroceria;

    public int getQtdeEixos() {
        return qtdeEixos;
    }

    public void setQtdeEixos(int qtdeEixos) {
        this.qtdeEixos = qtdeEixos;
    }

    public double getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(double capacidade) {
        this.capacidade = capacidade;
    }

    public String getCarroceria() {
        return carroceria;
    }

    public void setCarroceria(String carroceria) {
        this.carroceria = carroceria;
    }

    @Override
    public double calcularFrete(double peso, double altura, double largura, double distancia) {
        return (peso + (altura * largura)) * (distancia * 6.99);
    }
}

class Aviao extends VeiculoAereo {
    private double capacidadeCarga;
    private double mtow;

    public double getCapacidadeCarga() {
        return capacidadeCarga;
    }

    public void setCapacidadeCarga(double capacidadeCarga) {
        this.capacidadeCarga = capacidadeCarga;
    }

    public double getMtow() {
        return mtow;
    }

    public void setMtow(double mtow) {
        this.mtow = mtow;
    }

    @Override
    public double calcularFrete(double peso, double altura, double largura, double distancia) {
        return ((peso * peso) * (altura * largura)) * (distancia * 9.99);
    }
}

class PortaContainer extends VeiculoFluvial {
    private double capacidadeCarga;
    private String categoria;

    public double getCapacidadeCarga() {
        return capacidadeCarga;
    }

    public void setCapacidadeCarga(double capacidadeCarga) {
        this.capacidadeCarga = capacidadeCarga;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public double calcularFrete(double peso, double altura, double largura, double distancia) {
        return (peso + (altura * largura) * distancia);
    }
}

public class main {

    public static double calcularValorFrete(Transporte transporte, double peso, double altura, double largura, double distancia) {
        return transporte.calcularFrete(peso, altura, largura, distancia);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe o peso da encomenda: ");
        double peso = scanner.nextDouble();

        System.out.print("Informe a altura da encomenda: ");
        double altura = scanner.nextDouble();

        System.out.print("Informe a largura da encomenda: ");
        double largura = scanner.nextDouble();

        System.out.print("Informe a distância do frete: ");
        double distancia = scanner.nextDouble();

        Caminhao caminhao = new Caminhao();
        Aviao aviao = new Aviao();
        PortaContainer portaContainer = new PortaContainer();

        double freteCaminhao = calcularValorFrete(caminhao, peso, altura, largura, distancia);
        double freteAviao = calcularValorFrete(aviao, peso, altura, largura, distancia);
        double fretePortaContainer = calcularValorFrete(portaContainer, peso, altura, largura, distancia);

        System.out.println("\n--- Valores do Frete Calculado ---");
        System.out.println("Caminhão: R$ " + String.format("%.2f", freteCaminhao));
        System.out.println("Avião: R$ " + String.format("%.2f", freteAviao));
        System.out.println("Porta-Container: R$ " + String.format("%.2f", fretePortaContainer));

        scanner.close();
    }
}