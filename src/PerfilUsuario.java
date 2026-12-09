public class PerfilUsuario {
    private final double peso;
    private final double altura;
    private final int edad;
    private final Sexo sexo;

    public PerfilUsuario(double peso, double altura, int edad, Sexo sexo) {
        if (peso <= 0 || altura <= 0 || edad <= 0) {
            throw new IllegalArgumentException("Los valores de peso, altura y edad deben ser positivos");
        }

        if (sexo == null) {
            throw new IllegalArgumentException("El sexo no puede ser nulo");
        }
        
        this.peso = peso;
        this.altura = altura;
        this.edad = edad;
        this.sexo = sexo;
    }

    public double getPeso() {
        return peso;
    }

    
    public double getAltura() {
        return altura;
    }

    
    public int getEdad() {
        return edad;
    }

    
    public Sexo getSexo() {
        return sexo;
    }



}
