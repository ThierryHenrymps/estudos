public class Car {
    private String marca;
    private String color;
    private float quant;


public Car(){
    System.out.println("parabens pelo seu novo carro!");
    marca = "corvett";
    color = "black";
    quant = 22;
    imprimir();
} 

public void imprimir(){

  System.out.format("O carro e %s, com a cor %s, sendo a unidade %.0f ", marca, color, quant);

       
}

    public String getMarca(){
        return marca;
    }

    public void setMarca(String marca){
        this.marca = marca;
    }

    public String getColor(){
        return color;
    }

    public void setColor(String color){
        this.color = color;
    }

    public float getQuant(){
        return quant;
    }
    public void setQuant(float quant){
        this.quant = quant;
    }
}
