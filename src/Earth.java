public class Earth extends Character{

        public Earth() {
        super("Terra Stonebreaker", 90, 15, 5);
    }

    // attack name: Rock Bash
    // specialability name: Avalanche Strike


    public void attack(Character target){
        System.out.println(getName() + " använder Rock Bash");
    }

    public void defense(Character target){
        System.out.println(getName() + " använder Geo-Shell");
    }
}


/*Aero Flow
attack name: Cyclone Whip
specialability name: Vortex Cataclysm*/


/*Titan Stonefist
attack name: Iron Shot
specialability name: Spike Matrix*/