public class MifflinStJeor implements CalculadoraTMB{
    @Override
    public double calcularTMB(PerfilUsuario perfil) {
        double tmb;
        if (perfil.getSexo() == Sexo.MASCULINO) {
            tmb = 10 * perfil.getPeso() + 6.25 * perfil.getAltura() - 5 * perfil.getEdad() + 5;
        } else {
            tmb = 10 * perfil.getPeso() + 6.25 * perfil.getAltura() - 5 * perfil.getEdad() - 161;
        }
        return tmb;
    }
}
