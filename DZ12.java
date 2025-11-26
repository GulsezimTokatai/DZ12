package org.example;
import java.util.ArrayList;
import java.util.*;
import java.util.List;

class Vacancy {
    String title;
    String description;
    boolean approved;
    boolean published;
    boolean closed;

    Vacancy(String title, String description) {
        this.title = title;
        this.description = description;
        this.approved = false;
        this.published = false;
        this.closed = false;
    }
}

class Candidate {
    String name;
    String resume;
    boolean suitable;
    boolean hrInterviewPassed;
    boolean techInterviewPassed;
    boolean offerAccepted;

    Candidate(String name, String resume, boolean suitable) {
        this.name = name;
        this.resume = resume;
        this.suitable = suitable;
        this.hrInterviewPassed = false;
        this.techInterviewPassed = false;
        this.offerAccepted = false;
    }
}

class HRDepartment {

    boolean approveVacancy(Vacancy v) {
        System.out.println("[HR] Проверяем вакансию...");
        if (v.description.length() > 10) {
            v.approved = true;
            System.out.println("[HR] Вакансия утверждена.");
        } else {
            System.out.println("[HR] Вакансия отклонена. Требуется доработка.");
        }
        return v.approved;
    }

    void publishVacancy(Vacancy v) {
        System.out.println("[HR] Публикуем вакансию на сайте...");
        v.published = true;
        System.out.println("[HR] Вакансия опубликована.");
    }

    void screenCandidate(Candidate c) {
        System.out.println("[HR] Проверка анкеты кандидата: " + c.name);

        if (c.suitable) {
            System.out.println("[HR] " + c.name + " приглашён на собеседование.");
        } else {
            System.out.println("[HR] " + c.name + " отклонён на этапе отбора.");
        }
    }

    void conductHRInterview(Candidate c) {
        System.out.println("[HR] Проводим HR интервью для " + c.name);
        if (c.resume.length() > 20) {
            c.hrInterviewPassed = true;
            System.out.println("[HR] HR интервью пройдено.");
        } else {
            System.out.println("[HR] HR интервью провалено.");
        }
    }

    void sendRejection(Candidate c) {
        System.out.println("[HR] Отправлено письмо об отказе: " + c.name);
    }

    void sendOffer(Candidate c) {
        System.out.println("[HR] Кандидату отправлен оффер: " + c.name);
    }
}

class HiringManager {

    void conductTechInterview(Candidate c) {
        System.out.println("[Manager] Проводим техническое собеседование: " + c.name);

        if (c.resume.toLowerCase().contains("java")) {
            c.techInterviewPassed = true;
            System.out.println("[Manager] Техническое собеседование пройдено.");
        } else {
            System.out.println("[Manager] Техническое собеседование провалено.");
        }
    }
}

class ITDepartment {
    void setupWorkspace(String employeeName) {
        System.out.println("[IT] Настраиваем рабочее место для: " + employeeName);
        System.out.println("[IT] Готово: ноутбук, почта, доступы.");
    }
}

class EmployeeDatabase {
    List<String> employees = new ArrayList<>();

    void addEmployee(String name) {
        employees.add(name);
        System.out.println("[DB] В базу добавлен новый сотрудник: " + name);
    }

    void printAll() {
        System.out.println("\n[DB] Текущие сотрудники: " + employees);
    }
}

//public class Labka12{
//
//    public static void main(String[] args) {
//
//        // ----- Бөлімдер -----
//        HRDepartment hr = new HRDepartment();
//        HiringManager manager = new HiringManager();
//        ITDepartment it = new ITDepartment();
//        EmployeeDatabase db = new EmployeeDatabase();
//
//        System.out.println("===== ЭТАП 1: Подготовительный =====");
//
//        Vacancy vacancy = new Vacancy(
//                "Java Developer",
//                "Требуется Java-разработчик для поддержки корпоративной системы."
//        );
//
//        // HR вакансияны тексереді
//        boolean approved = hr.approveVacancy(vacancy);
//        if (!approved) return;
//
//        // Вакансия жарияланады
//        hr.publishVacancy(vacancy);
//
//        System.out.println("\n===== ЭТАП 2: Отбор кандидатов =====");
//
//        // Кандидаттар
//        List<Candidate> candidates = new ArrayList<>();
//        candidates.add(new Candidate("Aibek", "Junior dev, little experience", false));
//        candidates.add(new Candidate("Gulsezim", "Java developer, Spring Boot, Microservices", true));
//        candidates.add(new Candidate("Murat", "Software engineer, C++, no Java experience", true));
//        candidates.add(new Candidate("Aruzhan", "Middle Java Engineer, REST API, SQL, Spring", true));
//
//        // Анкеталарды тексеру
//        for (Candidate c : candidates) {
//            hr.screenCandidate(c);
//        }
//
//        System.out.println("\n===== ЭТАП 3: Собеседования =====");
//
//        for (Candidate c : candidates) {
//
//            if (!c.suitable) {
//                hr.sendRejection(c);
//                continue;
//            }
//
//            // HR интервью
//            hr.conductHRInterview(c);
//            if (!c.hrInterviewPassed) {
//                hr.sendRejection(c);
//                continue;
//            }
//
//            // Техникалық интервью
//            manager.conductTechInterview(c);
//            if (!c.techInterviewPassed) {
//                hr.sendRejection(c);
//                continue;
//            }
//
//            // Екі сұхбаттан да өтті
//            hr.sendOffer(c);
//        }
//
//        System.out.println("\n===== ЭТАП 4: Оффер және қабылдау =====");
//
//        for (Candidate c : candidates) {
//            if (c.hrInterviewPassed && c.techInterviewPassed) {
//
//                // Қарапайым логика — Java барлар офферді қабылдады делік
//                if (c.resume.toLowerCase().contains("java")) {
//                    c.offerAccepted = true;
//                    System.out.println(c.name + " принял оффер.");
//                } else {
//                    System.out.println(c.name + " отказался от оффера.");
//                }
//            }
//        }
//
//        System.out.println("\n===== ЭТАП 5: Оформление сотрудника =====");
//
//        for (Candidate c : candidates) {
//            if (c.offerAccepted) {
//                db.addEmployee(c.name);
//                it.setupWorkspace(c.name);
//                vacancy.closed = true;
//            }
//        }
//
//        System.out.println("\n===== ИТОГ =====");
//        db.printAll();
//        System.out.println("Статус вакансии: " + (vacancy.closed ? "Закрыта" : "Открыта"));
//    }
//}

class Client {
    String name;

    Client(String name) {
        this.name = name;
    }

    boolean requestBooking(SystemSystem system, String date) {
        System.out.println(name + " запрашивает доступность площадки на " + date);
        return system.checkAvailability(date);
    }

    void confirmBooking(SystemSystem system, PaymentGateway gateway, String date) {
        System.out.println(name + " подтверждает бронирование на " + date);
        boolean paymentSuccess = gateway.processPayment();
        if (paymentSuccess) {
            system.confirmBooking(name, date);
        } else {
            System.out.println(name + ", оплата не прошла. Попробуйте снова.");
        }
    }

    void rateEvent(SystemSystem system) {
        System.out.println(name + " оценивает качество сервиса после мероприятия.");
        system.collectFeedback(name, 5); // например, оценка 5
    }
}

class SystemSystem {
    List<String> availableDates = new ArrayList<>();
    Admin admin;
    Manager manager;

    SystemSystem(Admin admin, Manager manager) {
        this.admin = admin;
        this.manager = manager;
        // для примера есть две доступные даты
        availableDates.add("2025-12-01");
        availableDates.add("2025-12-05");
    }

    boolean checkAvailability(String date) {
        if (availableDates.contains(date)) {
            System.out.println("Площадка доступна на " + date);
            return true;
        } else {
            System.out.println("Площадка недоступна. Выберите другую дату.");
            return false;
        }
    }

    void confirmBooking(String clientName, String date) {
        System.out.println("Бронирование подтверждено для " + clientName + " на " + date);
        admin.prepareTasks();
    }

    void collectFeedback(String clientName, int rating) {
        System.out.println("Собран отзыв от " + clientName + ": " + rating + " звезд");
        manager.receiveReport(clientName, rating);
    }
}

class PaymentGateway {
    Random random = new Random();

    boolean processPayment() {
        System.out.println("Обработка платежа через платежный шлюз...");
        boolean success = random.nextBoolean(); // случайно успешный или нет
        System.out.println("Платеж " + (success ? "успешен" : "не успешен"));
        return success;
    }
}

class Admin {
    List<Contractor> contractors = new ArrayList<>();

    void addContractor(Contractor c) {
        contractors.add(c);
    }

    void prepareTasks() {
        System.out.println("Администратор подготавливает задачи для подрядчиков.");
        for (Contractor c : contractors) {
            c.performTask();
        }
        System.out.println("Все задачи выполнены. Отчет отправлен администратору.");
    }
}

class Contractor {
    String name;

    Contractor(String name) {
        this.name = name;
    }

    void performTask() {
        System.out.println(name + " выполняет свои задачи.");
    }
}

class Manager {
    void receiveReport(String clientName, int rating) {
        System.out.println("Менеджер получил отчет: клиент " + clientName + ", оценка " + rating);
    }
}

public class Labka12 {
    public static void main(String[] args) {
        Admin admin = new Admin();
        Contractor contractor1 = new Contractor("Подрядчик 1");
        Contractor contractor2 = new Contractor("Подрядчик 2");
        admin.addContractor(contractor1);
        admin.addContractor(contractor2);

        Manager manager = new Manager();
        SystemSystem system = new SystemSystem(admin, manager);
        PaymentGateway gateway = new PaymentGateway();
        Client client = new Client("Иван");

        String date = "2025-12-01";

        if (client.requestBooking(system, date)) {
            client.confirmBooking(system, gateway, date);
            client.rateEvent(system);
        }
    }
}
