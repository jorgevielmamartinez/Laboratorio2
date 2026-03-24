
 import java.util.Scanner;
  class PabellonCirugia{
    private int numero;
    private String especialidad;
    private Estado estado;

    public PabellonCirugia(int num,String especialidad){
        this.numero=num;
        this.especialidad=especialidad;
        this.estado=Estado.DISPONIBLE;
     //iniciarlo?
    }
    public int  getNumero(){
        return numero;
    }
      public String getEspecialidad() {
          return especialidad;
      }
      public Estado getEstado(){
        return estado;
      }
      public void setEstado(Estado estado) {
          this.estado = estado;
      }
      public String toString(){
        return numero+ "," + especialidad+ "," +estado;
      }
      public boolean equals(PabellonCirugia otro){
        return numero==otro.numero;
      }

  }
  class DemoPabellonCirugia{
      public static void main(String[] args){
          Scanner sc=new Scanner(System.in);
          PabellonCirugia[] p1= new PabellonCirugia[5];
          System.out.println("---Ingreso de datos---");
          String especialidad;
          Estado estado;
          int numero;

          for(int i=0;i <5 ;  i++){
              do {
                  System.out.println("Numero "+(i+1)+ ":");
                  numero=sc.nextInt();
              }while (numero<0);
              sc.nextLine();
              System.out.println("Especialidad:");
              especialidad=sc.nextLine();


              p1[i]=new PabellonCirugia(numero,especialidad);
              if(i%2==0){
                  p1[i].setEstado(Estado.OCUPADO);
              }
          }

          for(PabellonCirugia m : p1){
              System.out.println(m.toString());
          }
          for(int i = 0; i < p1.length; i++){
              for(int j = i+1; j < p1.length; j++){
                  if(p1[i].equals(p1[j])){
                      System.out.println("Pabellones iguales en posiciones " + i + " y " + j);
                  }
              }
          }
      }

  }