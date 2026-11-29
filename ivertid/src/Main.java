public class Main {
    public static void main(String[] args) {
        int[] num={5,12,7,20,33,8,15,27,40,3};
        System.out.println("Arreglo original");
        arreglo(num);
        arrivertido(num);
        System.out.println("");
        System.out.println("Arreglo invertido:");
        arreglo(num);
        int ps1=buscar(num,20);
        int ps2=buscar(num,99);
        System.out.println("");
        System.out.println("El numero 20 esta en la posicion: "+ps1);
        System.out.println("El numero 99 esta en la posocion: "+ps2);
    }

    public static void arreglo(int[] arreglo) {
        for (int i=0; i<arreglo.length; i++) {
            System.out.print(arreglo[i]+" ");
        }
        System.out.println();
    }

    public static void arrivertido(int[] arreglo) {
        for (int i=0; i<arreglo.length/2; i++) {
            int a=arreglo[i];
            arreglo[i]=arreglo[arreglo.length-1-i];
            arreglo[arreglo.length-1-i]=a;
        }
    }

    public static int buscar(int[] arreglo, int numero) {
        for (int i=0; i<arreglo.length; i++) {
            if (arreglo[i]==numero) {
                return i+1;
            }
        }
        return -1;
    }
}
