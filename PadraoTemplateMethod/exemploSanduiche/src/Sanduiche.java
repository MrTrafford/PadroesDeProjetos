public abstract class Sanduiche {
    public void prepararSanduiche(){
        this.prepararPao();
        this.adicionarRecheio();
        this.finalizar();   
    }
    public void prepararPao(){
        System.out.println("Preparando pão");
    }

    //Etapa específica
    abstract void adicionarRecheio();

    public void finalizar(){
        System.out.println("Finalizar");
    }

}
