public class Main {
    
    public static void main(String[] args){

        Carros nissan = new Carros();
        nissan.setMarca("Nissan");
        nissan.setVelocidad(120);
        nissan.setAño(1999);
        nissan.setMotor(true);

        System.out.println(nissan.getMarca());
        System.out.println(nissan.getVelocidad());
        System.out.println(nissan.getAño());
        System.out.println(nissan.getMotor());
        System.out.println("-------------------------------");


        Carros cupra = new Carros();
        cupra.setMarca("Cupra");
        cupra.setVelocidad(180);
        cupra.setAño(2022);
        cupra.setMotor(false);

        System.out.println(cupra.getMarca());
        System.out.println(cupra.getVelocidad());
        System.out.println(cupra.getAño());
        System.out.println(cupra.getMotor());
        System.out.println("-------------------------------");


        Carros porsche = new Carros();
        porsche.setMarca("Porsche");
        porsche.setVelocidad(250);
        porsche.setAño(2014);
        porsche.setMotor(false);

        System.out.println(porsche.getMarca());
        System.out.println(porsche.getVelocidad());
        System.out.println(porsche.getAño());
        System.out.println(porsche.getMotor());


        






    }

}
