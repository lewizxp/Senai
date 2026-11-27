public class Funci {
    static void main(String[] args) {

        int Matricula  = 0012;
        double QuantH  = 40;
        double  ValorH = 25.50;
        double  CalSal = QuantH * ValorH;

        String MAtriculaFormatada = String.format("%04d",Matricula);

        System.out.println("O saldo do seu mês  é");
        System.out.println(Matricula);
        System.out.println(QuantH);
        System.out.println(ValorH);

        System.out.println("Como  resultado  com base nas  horas trabalhadas");
        System.out.println("Sua matricula " +Matricula);
        System.out.println("O seu salário é %.2f%n " +CalSal);


    }

}
