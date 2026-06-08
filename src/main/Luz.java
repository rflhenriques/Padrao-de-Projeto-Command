package main;

public class Luz {

    private String comodo;
    private String status;

    public Luz(String comodo) {
        this.comodo = comodo;
    }

    public String getStatus() {
        return status;
    }

    public void ligar() {
        this.status = "Luz acesa";
    }

    public void desligar() {
        this.status = "Luz apagada";
    }
}