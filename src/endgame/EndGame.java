/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package endgame;

/**
 *
 * @author astri
 */
public class EndGame {

    public static void main(String[] args) {
        Heroe blackPanter=new Heroe("Black Panter","Ser el rey de todo Wakanda","Garras de Vibranium");
        Villano galactus=new Villano("Galactus el devorador de mundos","Devorar mundos","Silver Surfer");
        Avenger iroMan=new Avenger ("Tony Stark", "Genio, Filantropo, Multimillonario, Playboy", "Mrak42", "Prime");
        Thanos thanos=new Thanos("Thanos", "El titán loco", "Chitaury", "Guantelete del Infinito");
        
        Personaje[]personajes={blackPanter, galactus, iroMan,thanos};
        for(Personaje personaje:personajes){
            personaje.atacar();
        }
        
        ((Avenger)iroMan).reunirse();
        
        thanos.chasquearDedos();
    }
}