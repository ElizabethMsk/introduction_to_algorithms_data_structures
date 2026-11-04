package pract19;

class InvalidInnException extends Exception {
    public InvalidInnException(String message) {
        super(message); // передаем сообщение родительскому классу
    }
}
class Client {
    String fullName;
    String inn;

    public Client(String fullName, String inn) throws InvalidInnException {
        this.fullName = fullName;
        if (inn == null || !inn.matches("\\d{10}|\\d{12}")) {
            throw new InvalidInnException("Недействительный ИНН: " + inn + ". Должно быть 10 или 12 цифр.");
        }
        this.inn = inn;
    }
}
public class OnlinePurchase {
    public static void main(String[] args) {
        try {
            Client client1 = new Client("Иванов Иван", "1234567890");
            System.out.println("Успех! Клиент создан: " + client1.fullName);
            Client client2 = new Client("Петров Петр", "123");
            System.out.println("Этот текст не выведется");

        } catch (InvalidInnException e) {
            System.out.println("Ошибка при оформлении заказа: " + e.getMessage());
        }
    }
}