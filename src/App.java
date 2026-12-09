public class App {
    public static void main(String[] args) throws Exception {
        PerfilUsuario perfil = new PerfilUsuario(85, 182, 19, Sexo.MASCULINO);
        CalculadoraTMB calculadora = new MifflinStJeor();
        System.out.println(calculadora.calcularTMB(perfil));
    }
}
