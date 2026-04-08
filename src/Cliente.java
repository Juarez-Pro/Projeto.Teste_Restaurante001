public class Cliente {
    String nomeCompleto;
    int mesa;

    Cliente (String nomeCompleto, int mesa){
        this.nomeCompleto = nomeCompleto; this.mesa = mesa;
    }
    String getPrimeiroNome(){
        String[] primeiroNome = nomeCompleto.split(" ");
        return primeiroNome[0];
    }
    String nomeMaiusculo(){
        return nomeCompleto.toUpperCase();
    }
}
