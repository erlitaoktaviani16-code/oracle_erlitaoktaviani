package Modul7;

class Fish {
    String typeOfFish;
    int friendliness;

    public Fish() {
        typeOfFish = "Unknown";
        friendliness = 3;
    }

    public Fish(String t, int f) {
        typeOfFish = t;
        friendliness = f;
    }

    public int getFriendliness() {
        return friendliness;
    }
}

public class FishTester {
    public static Fish nicestFish(Fish ikan1, Fish ikan2) {
        if (ikan1.getFriendliness() > ikan2.getFriendliness()) {
            return ikan1;
        } else {
            return ikan2;
        }
    }

    public static Fish nicestFish(Fish... ikan) {
        Fish temp = ikan[0];
        for (int i = 1; i < ikan.length; i++) {
            if (ikan[i].getFriendliness() > temp.getFriendliness()) {
                temp = ikan[i];
            }
        }
        return temp;
    }

    public static void main(String[] args) {
        Fish Amber = new Fish("AngelFish", 5);
        Fish James = new Fish("Guppy", 3);

        Fish palingRamah = nicestFish(Amber, James);
        System.out.println("Ikan paling ramah: " + palingRamah.typeOfFish + " (Keramahan: " + palingRamah.getFriendliness() + ")");
    }
}