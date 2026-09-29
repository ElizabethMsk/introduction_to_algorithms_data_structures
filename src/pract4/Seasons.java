package pract4;

public class Seasons {

        public enum Season {
            Summer(30, "hot"),
            Winter(-30, "cold"),
            Spring(17, "windy"),
            Autumn(13, "rainy");
            private int temp;
            private String description;

            Season(int temp, String description) {
                this.temp = temp;
                this.description = description;
            }

            public int getTemp() {
                return temp;
            }

            public String getDescription() {
                return "Холодное время года";
            }
        }
        ;
        static void printMessage(Season season) {
        switch (season) {
            case Winter:  System.out.println("Я люблю зиму"); break;
            case Spring:  System.out.println("Я люблю весну"); break;
            case Summer:  System.out.println("Я люблю лето"); break;
            case Autumn:  System.out.println("Я люблю осень"); break;
        }}
    public static void main(String[] args) {
        // Пункт 1: любимое время года
        Season favorite=Season.Spring;
        System.out.println("Любимое время года: " + favorite);
        System.out.println("Температура: " + favorite.getTemp() + "°C");
        System.out.println("Описание: " + favorite.getDescription());

        // Пункт 2: вызов метода со switch
        System.out.println("\nВызов метода:");
        printMessage(favorite);

        // Пункт 6: цикл по всем временам года
        System.out.println("\nВсе времена года:");
        for (Season s : Season.values()) {
            System.out.println(s + " | " + s.getTemp() + "C | " + s.getDescription());
        }
    }


}
