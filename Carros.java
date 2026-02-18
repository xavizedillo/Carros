public class Carros{

    private String marca;
    private int año;
    private int velocidad;
    private boolean motor;


    //Setters Asignar
    public void setMarca( String marca){
        this.marca = marca;
    }

    public void setVelocidad( int velocidad){
        this.velocidad = velocidad;
    }

     public void setAño( int año){
        this.año = año;
    }

    public void setMotor( boolean motor){
        this.motor = motor;
    }


        //Getters Obtener
    public String getMarca(){
        return this.marca;
    }

    public int getVelocidad(){
        return this.velocidad;
    }

    public int getAño(){
        return this.año;
    }

    public boolean getMotor(){
        return this.motor;
    }


    

}