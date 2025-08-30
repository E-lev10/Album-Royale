package data;

import personajes.*;
import java.util.ArrayList;
import java.util.List;

public class RepositorioPersonajes {
    public static List<personaje> obtenerTodos() {
        List<personaje> lista = new ArrayList<>();
        lista.add(new Comunes("Gigante","tropa",5,2000, 150, "Solamente se centra en estructuras", "/imagenes/gigante.png"));
        lista.add(new Comunes("Espiritu De Hielo","tropa",1,334, 159, "Salta sobre el objetivo y lo congela por 1.1 segundo", "/imagenes/Espiritillo.png"));
        lista.add(new Comunes("Lanza Fuegos","tropa",3, 442, 93*5, "Dispara proyectiles expansivos", "/imagenes/Lanzafueguitos.png"));
        lista.add(new Comunes("Esbirros","tropa",3, 230, 117, "Ataque aéreo rápido con sus bolas de saliva", "/imagenes/Esbirros.png"));
        lista.add(new Especiales("Bola de Fuego","Hechizo",4, 0,300, "Daño en área", "/imagenes/Bola.png"));
        lista.add(new Especiales("Cohete","Hechizo",6, 0,540 , "Daño colosal en un área pequeña", "/imagenes/Cohete.png"));  
        lista.add(new Comunes("Cañon", "Estructura",3, 824, 212, "Defensa de tierra", "/imagenes/Cañon.png"));
        lista.add(new Especiales("Monta Puerco", "Win Conditios",4, 1697, 317, "Golpea a estructuras","/imagenes/Monta.png"));
        lista.add(new Especiales("Mosquetera","Tropa",4,1049, 316, "Peinado estupendo de peluquería, pero no falla ni un tiro de su trabuco", "/imagenes/Mosqui.png"));
        lista.add(new Especiales("Mini P.E.K.K.A.", "Tropa",4, 2083, 1097, "Golpea y causa gran daño con su espada","/imagenes/Pekkita.png"));
        lista.add(new Epicas("Ballesta","Estructura",6,2118,57, "Golpea a cualquier objetivos terrestres que estén en su rango","/imagenes/Xbow.png"));
        lista.add(new Epicas("Ejército De Esqueletos","Tropa",3,108,108, "Un tremendo ejercito de esqueletos, conoce a Adolfo y sus amigos, Astolfo, Rodolfo, Ataúlfo...","/imagenes/Larrys.png"));
        lista.add(new Epicas("Barril De Bárbaro","Hechizo",2,974,349, "Rueda y daña todo lo que se pone a su paso y liberar un bárbaro","/imagenes/Barbarril.png"));
        lista.add(new Epicas("Golem","Tropa",7, 413, 5120, "Golpea a estructuras","/imagenes/Golem.png"));
        lista.add(new Epicas("Duende Gigante","Tropa",6, 4281, 233, "Se enfoca en estructuras mientras los duentes que van en su espalda atacan a tropas terrestres y aereas","/imagenes/Verdoso.png"));
        lista.add(new Campeones("Reina Arquera","Tropa",5,1454, 327, "Ataca a unidades areas y terrestres, se vuelve invisible por 5 segundos y dispara mas rapido y fuerte","/imagenes/Reina.png"));
        lista.add(new Campeones("Monje", "Tropa",5,2932,235,"Empuja a los oponentes cada 3 golpes, habilidad de reflejar culaquier tipo de proyectiles durante 4s","/imagenes/Monje.png"));
        lista.add(new Campeones("Principito", "Tropa",3,1015,145,"Cuando se quieda quieto la cadencia se aumenta cada vez, habilidad de imvocar a una guardiana real con una espada enorme","/imagenes/Principito.png"));
        lista.add(new Campeones("Bandida Líder", "Tropa",6,3813,395,"Hace una envestida a cierta distancia, habilidad de desaparecer y emvestir aun mas fuerte","/imagenes/Bandida.png"));        
        lista.add(new Campeones("Caballero Dorado", "Tropa",4,2172,198,"Con su gran cabellera y su espada real ataca, habilidad de realizar una envetida en cadena hasta en 10 enemigos","/imagenes/Guapo.png"));
        lista.add(new Evoluciones("Lanza Dardos Evo", "Tropa",3,345,206,"Dispara dardos envenenados y entre mas le dispara a un mismo ojetivo mas daño hará el veneno","/imagenes/Chiapaneco.png"));
        lista.add(new Evoluciones("Megacaballero Evo", "Tropa",7,5803,390,"Cae creando gran daño y levanta por lo cielos a los enemigos terrestres","/imagenes/MKEvo.png"));
        lista.add(new Evoluciones("Testa Evo", "Estructura",4,1674,319,"Al salir bajo la tierra crea una onda expansiva que aturde a los enemigos durante 0,5s","/imagenes/Tesla.png"));
        lista.add(new Evoluciones("Verdugo Evo", "Tropa",4, 1695,223,"","/imagenes/VerdugoEvo.png"));
        lista.add(new Evoluciones("Valquiria Evo","Tropa",4, 3046,386,"Crea un tornado cuando gira con su hacha", "/imagenes/Valquirira Evo.png"));
        lista.add(new Legendarias("Mago Eléctrico", "Tropa",4,1037,279,"Cuando cae en la arena causa una pequeña descarga y reinicia a sus oponentes", "/imagenes/Greñudo.png"));
        lista.add(new Legendarias("Leñador", "Tropa",4,1863,372,"Tala árboles de día y caza al Tronco por la noche", "/imagenes/Leñador.png"));
        lista.add(new Legendarias("El Tronco", "Hechizo",2,0,390,"Arrasa con tropas pequeñas y empuja a tropas medianas y grandes", "/imagenes/Tronco.png"));
        lista.add(new Legendarias("Princesa", "Tropa",3,379,248,"Lanza una lluvia de flechas ardientes desde una gran distancia", "/imagenes/Mi vieja.png"));
        lista.add(new Legendarias("Minero", "Tropa",3,1759,285,"Capaz de excavar un tunel para aparecer en cualquier lado de la arena, no es magia, es una pala", "/imagenes/Minero.png"));
        return lista;
    }
}
