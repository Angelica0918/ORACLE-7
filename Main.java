import java.util.Random;

class Tarjeta {
    private int idTarjeta;
    private int credito;
    private int ticket;

    public Tarjeta(int idTarjeta) {
        this.idTarjeta = idTarjeta;
        this.credito = 0;
        this.ticket = 0;
    }

    public int getIdTarjeta() {
        return idTarjeta;
    }

    public int getCredito() {
        return credito;
    }

    public int getTicket() {
        return ticket;
    }

    public void agregarCredito(int cantidad) {
        this.credito += cantidad;
    }

    public void agregarTicket(int cantidad) {
        this.ticket += cantidad;
    }

    public boolean restarCredito(int cantidad) {
        if (credito >= cantidad) {
            credito -= cantidad;
            return true;
        }
        return false;
    }

    public boolean restarTicket(int cantidad) {
        if (ticket >= cantidad) {
            ticket -= cantidad;
            return true;
        }
        return false;
    }

    public void transferirCredito(Tarjeta destino, int cantidad) {
        if (this.restarCredito(cantidad)) {
            destino.agregarCredito(cantidad);
            System.out.println("TRANSFERIDOS " + cantidad + " SALDO EN LA TARJETA " + idTarjeta + " A TARJETA " + destino.getIdTarjeta());
        } else {
            System.out.println("SALDO INSUFICIENTE PARA TRANSFERIR");
        }
    }

    public void transferirTicket(Tarjeta destino, int cantidad) {
        if (this.restarTicket(cantidad)) {
            destino.agregarTicket(cantidad);
            System.out.println("TRANSFERIDOS " + cantidad + " SALDO EN LA TARJETA " + idTarjeta + " A TARJETA " + destino.getIdTarjeta());
        } else {
            System.out.println("SALDO INSUFICIENTE PARA TRANSFERIR");
        }
    }

    public void mostrarSaldo() {
        System.out.println("TARJETA " + idTarjeta + " - SALDO: " + credito + ", TICKETS: " + ticket);
    }
}

class Juego {
    private String nombre;
    private int costoCredito;

    public Juego(String nombre, int costoCredito) {
        this.nombre = nombre;
        this.costoCredito = costoCredito;
    }

    public void jugar(Tarjeta tarjeta) {
        if (tarjeta.restarCredito(costoCredito)) {
            int ticketGanados = new Random().nextInt(11); // hasta 10 tickets
            tarjeta.agregarTicket(ticketGanados);
            System.out.println("TARJETA " + tarjeta.getIdTarjeta() + " JUGÓ '" + nombre + "', GANÓ " + ticketGanados + " TICKETS. TICKETS TOTALES: " + tarjeta.getTicket());
        } else {
            System.out.println("NO TE ALCANZA PARA JUGAR '" + nombre + "'");
        }
    }
}

class Premio {
    private String nombre;
    private int ticketNecesarios;
    private int cantidadDisponible;

    public Premio(String nombre, int ticketNecesarios, int cantidadDisponible) {
        this.nombre = nombre;
        this.ticketNecesarios = ticketNecesarios;
        this.cantidadDisponible = cantidadDisponible;
    }

    public String getNombre() {
        return nombre;
    }

    public int getTicketNecesarios() {
        return ticketNecesarios;
    }

    public int getCantidadDisponible() {
        return cantidadDisponible;
    }

    public boolean entregarPremio() {
        if (cantidadDisponible > 0) {
            cantidadDisponible--;
            return true;
        }
        return false;
    }
}

class Terminal {
    private Premio[] premios;

    public Terminal(Premio[] premios) {
        this.premios = premios;
    }

    public void cargarCredito(Tarjeta tarjeta, int dinero) {
        int credito = dinero * 2;
        tarjeta.agregarCredito(credito);
        System.out.println("SE TE COBRÓ " + credito + " TE QUEDA EN LA TARJETA:  " + tarjeta.getIdTarjeta());
        tarjeta.mostrarSaldo();
    }

    public void consultarSaldo(Tarjeta tarjeta) {
        tarjeta.mostrarSaldo();
    }

    public void canjearPremio(Tarjeta tarjeta, int indicePremio) {
        if (indicePremio >= 0 && indicePremio < premios.length) {
            Premio premio = premios[indicePremio];
            if (tarjeta.getTicket() >= premio.getTicketNecesarios()) {
                if (premio.entregarPremio()) {
                    tarjeta.restarTicket(premio.getTicketNecesarios());
                    System.out.println("PREMIO '" + premio.getNombre() + "' ENTREGADO. RESTAN: " + premio.getCantidadDisponible());
                } else {
                    System.out.println("YA SE NOS ACABARON ESTOS PREMIOS");
                }
            } else {
                System.out.println("TODAVIA NO TE ALCANZA PARA '" + premio.getNombre() + "'");
            }
        } else {
            System.out.println("ERROR");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Tarjeta tarjeta1 = new Tarjeta(1);
        Tarjeta tarjeta2 = new Tarjeta(2);

        Premio[] premios = {
                new Premio("JENGA", 10, 5),
                new Premio("UNO", 20, 3),
                new Premio("TELEFONO", 50, 2)
        };

        Terminal terminal = new Terminal(premios);

        Juego juego1 = new Juego("TODOS GANAN", 5);

        terminal.cargarCredito(tarjeta1, 10);
        terminal.cargarCredito(tarjeta2, 5);

        juego1.jugar(tarjeta1);
        juego1.jugar(tarjeta1);
        juego1.jugar(tarjeta2);

        tarjeta1.transferirCredito(tarjeta2, 5);
        tarjeta1.transferirTicket(tarjeta2, 3);

        terminal.canjearPremio(tarjeta2, 0);
        terminal.canjearPremio(tarjeta1, 1);

        juego1.jugar(tarjeta1);
    }
}

