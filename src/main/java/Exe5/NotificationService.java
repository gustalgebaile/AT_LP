package Exe5;

public class NotificationService {

    // O serviço agora depende da abstração, não de Strings ou lógica condicional
    public void notifyUser(NotificationChannel channel, String message) {
        // Polimorfismo em ação: o metodo 'send' correto será chamado
        // dependendo do objeto que for passado.
        channel.send(message);
    }
}

