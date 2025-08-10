package br.com.DIO.model;

public class Space {

    private Integer atual;
    private final int esperado;
    private final boolean fixo;

    public Space(int esperado, boolean fixo) {
        this.esperado = esperado;
        this.fixo = fixo;
        if(fixo){
            atual = esperado;
        }
    }

    public Integer getAtual() {
        return atual;
    }

    public void clearSpace(){
        setAtual(null);
    }

    public void setAtual(Integer atual) {
        if(fixo) return;
        this.atual = atual;
    }

    public int getEsperado() {
        return esperado;
    }

    public boolean isFixo() {
        return fixo;
    }


}
