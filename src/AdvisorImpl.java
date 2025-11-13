public class AdvisorImpl implements Advisor {

    public void advise(Day day) {
        switch (day) {
            case MONDAY, TUESDAY, WEDNESDAY, THURSDAY ->
                    System.out.println("Будній день — будь продуктивним на роботі!");
            case FRIDAY ->
                    System.out.println("Happy Friday!");
            case SATURDAY, SUNDAY ->
                    System.out.println("Вихідні! Рекомендую відвідати парк, кіно або кав’ярню");
            default ->
                    System.out.println("Невідомий день.");
        }
    }
}
