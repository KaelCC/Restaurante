package Model;

public class Pedido {
    private String platoPrincipal;
    private String entrada;
    private String postre;
    private String bebida;
    private String observaciones;

private Pedido(Builder builder){

    this.platoPrincipal = builder.platoPrincipal;
    this.bebida = builder.bebida;
    this.entrada = builder.entrada;
    this.postre = builder.postre;
    this.observaciones = builder.observaciones;
}

    @Override
    public String toString() {
        return "Pedido{" +
                "platoPrincipal='" + platoPrincipal + '\'' +
                ", entrada='" + entrada + '\'' +
                ", postre='" + postre + '\'' +
                ", bebida='" + bebida + '\'' +
                ", observaciones='" + observaciones + '\'' +
                '}';
    }

    public static class Builder {
        String platoPrincipal;

        String bebida;
        String entrada;
        String postre;
        String observaciones;

        public Builder(String platoPrincipal) {
            this.platoPrincipal = platoPrincipal;

        }
public Builder conBebida(String bebida) {
            this.bebida = bebida;
            return this;
}
        public Builder conEntrada(String entrada){
            this.entrada = entrada;
            return this;
        }

        public Builder conPostre(String postre) {
            this.postre = postre;
            return this;
        }
        public Builder conObservaciones(String observaciones) {
            this.observaciones = observaciones;
            return this;
        }
        public Pedido build(){
           if(this.platoPrincipal == null){
               throw new IllegalArgumentException(" no puede ");
           }
            return new Pedido(this);
        }
    }
}
