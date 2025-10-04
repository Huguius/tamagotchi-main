package br.com.joaocarloslima.tamagotchi.model;

public abstract class Animal {

    protected int energia = 100;
    protected int fome = 0;
    protected int felicidade = 50;

    public int getEnergia() {
        return energia;
    }

    public int getFome() {
        return fome;
    }

    public int getFelicidade() {
        return felicidade;
    }

    public abstract void brincar();
    public abstract void comer();
    public abstract void dormir();
    public abstract void turno();

    protected void limitarAtributos() {
        if (this.energia > 100) this.energia = 100;
        if (this.fome > 100) this.fome = 100;
        if (this.felicidade > 100) this.felicidade = 100;

        if (this.energia < 0) this.energia = 0;
        if (this.fome < 0) this.fome = 0;
        if (this.felicidade < 0) this.felicidade = 0;
    }
}