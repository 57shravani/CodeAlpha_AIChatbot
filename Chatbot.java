
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Chatbot {

    private String userName = "";

    public String getResponse(String message) {

        String input = message.toLowerCase().trim();

        if (input.isEmpty()) {
            return "Please type something!";
        }

        if (input.contains("my name is")) {
            String[] parts = input.split("my name is", 2);

            if (parts.length > 1 && !parts[1].trim().isEmpty()) {
                userName = parts[1].trim();
                userName = userName.substring(0, 1).toUpperCase()
                        + userName.substring(1);

                return "Nice to meet you, " + userName + "!";
            }
        }

        if (input.matches(".*\\b(hi|hello|hey|hii)\\b.*")) {
            if (!userName.isEmpty()) {
                return "Hello " + userName + "! How can I help you?";
            }
            return "Hello! Welcome to AI Chatbot. How can I help you?";
        }

        if (input.contains("good morning")) {
            return "Good morning! Have a wonderful day!";
        }

        if (input.contains("good afternoon")) {
            return "Good afternoon! How can I help you?";
        }

        if (input.contains("good evening")) {
            return "Good evening! What would you like to know?";
        }

        if (input.contains("what is my name") ||
                input.contains("do you know my name")) {
            if (userName.isEmpty()) {
                return "I don't know your name yet. Tell me: My name is ...";
            }
            return "Your name is " + userName + ".";
        }

        if (input.contains("what is your name") ||
                input.contains("who are you")) {
            return "I am Nova, your Java-based virtual chatbot assistant!";
        }

        if (input.contains("time")) {
            String time = LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("hh:mm a"));
            return "The current time is " + time + ".";
        }

        if (input.contains("date") || input.contains("today")) {
            String date = LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("dd-MM-yyyy"));
            return "Today's date is " + date + ".";
        }

        if (input.contains("java")) {
            return "Java is an object-oriented programming language "
                    + "used to build desktop, web and mobile applications.";
        }

        if (input.contains("python")) {
            return "Python is a beginner-friendly programming language "
                    + "used in AI, Machine Learning, Data Science and Automation.";
        }

        if (input.contains("oops") || input.contains("object oriented")) {
            return "OOP stands for Object-Oriented Programming. "
                    + "Its four main concepts are Encapsulation, "
                    + "Inheritance, Polymorphism and Abstraction.";
        }

        if (input.contains("arraylist")) {
            return "ArrayList is a resizable collection in Java "
                    + "that can store multiple objects.";
        }

        if (input.contains("internship")) {
            return "An internship gives students practical experience "
                    + "and helps them develop professional skills.";
        }

        if (input.contains("project")) {
            return "Projects help you apply programming concepts "
                    + "to solve real-world problems.";
        }

        if (input.contains("github")) {
            return "GitHub is a platform used to store, manage "
                    + "and share code using Git.";
        }

        if (input.contains("help")) {
            return "You can ask me about Java, Python, OOP, ArrayList, "
                    + "Internships, Projects, GitHub, Date and Time.";
        }

        if (input.contains("thank")) {
            return "You're welcome! Happy to help you.";
        }

        if (input.matches(".*\\b(bye|goodbye|exit)\\b.*")) {
            return "Goodbye! Have a great day. Keep learning!";
        }

        return "Sorry, I don't understand that yet. "
                + "Type 'help' to see what I can answer.";
    }
}
