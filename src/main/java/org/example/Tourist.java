package org.example;

public class Tourist {
    private String name;
    private String passportNumber;
    private String destination;
    private double budget;

    public Tourist(String name, String passportNumber, String destination, double budget) {
        this.name = name;
        this.passportNumber = passportNumber;
        this.destination = destination;
        this.budget = budget;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPassportNumber() { return passportNumber; }
    public void setPassportNumber(String passportNumber) { this.passportNumber = passportNumber; }
    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }
    public double getBudget() { return budget; }
    public void setBudget(double budget) { this.budget = budget; }

    public String toString() {
        return "Турист{Имя='" + name + "', Страна='" + destination + "', Бюджет=" + budget + " рублей}";
    }

    public static void main(String[] args) {
        Tourist tourist = new Tourist("Иван Иванов", "123456789", "Турция", 150000);
        System.out.println(tourist);
        Tourist two = new Tourist("Сан Саныч", "76521987321", "Милан", 250000);
        System.out.println(two);
        Tourist three = new Tourist("Пётр Иванович", "8743287621", "Геленджик", 200000);
        System.out.println(three);

    }
}
//Понятие отладки програмных продуктов
//Отладка — это процесс поиска ошибок в программном коде. Он включает:
//Воспроизведение ошибки
//Локализация
//Анализ
//Исправление
//Проверка
//Отладка может выполняться вручную или с помощью инструментов отладки