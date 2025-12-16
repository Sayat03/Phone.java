public class Player{
    int number;
    String name;
    String surname;
    String position;
    // создайте параметры

    Player(){
        number = 0;
        name = " ";
        surname = " ";
        position = " ";
    }

    Player(int number, String name, String surname, String position) {
        this.number = number;
        this.name = name;
        this.surname = surname;
        this.position = position;
    }

    // Метод toString()

    public String toString() {
        return "Player{number=" + number + ", name='" + name + "', surname='" + surname + "', position='" + position +"'}";
    }
}

