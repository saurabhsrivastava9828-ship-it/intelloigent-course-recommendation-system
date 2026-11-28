import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.*;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Comparator;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class Main {

    private static final String DATA_DIR = "data";
    private static final String DATA_FILE = DATA_DIR + File.separator + "students.dat";

    private final Color primary = new Color(37, 75, 120);
    private final Color background = new Color(244, 247, 251);
    private final Color green = new Color(39, 150, 95);

    private Database db;
    private Student currentStudent;
    private JFrame frame;

    private JTextField nameField;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> interestBox;
    private JComboBox<String> skillBox;
    private JComboBox<String> careerBox;

    private JTextField loginUsername;
    private JPasswordField loginPassword;

    private JComboBox<Course> courseSelector;
    private JComboBox<Lesson> lessonSelector;
    private JTextArea lessonArea;
    private JTextArea courseInfoArea;
    private DefaultListModel<String> recommendationModel;
    private DefaultListModel<String> activityModel;

    private JLabel welcomeLabel;
    private JLabel totalCoursesLabel;
    private JLabel completedCoursesLabel;
    private JLabel studyHoursLabel;
    private JLabel completedLessonsLabel;
    private JLabel completedExercisesLabel;
    private JProgressBar progressBar;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Main app = new Main();
            app.loadDatabase();
            app.showStartPage();
        });
    }

    private void loadDatabase() {
        File folder = new File(DATA_DIR);
        if (!folder.exists()) {
            folder.mkdirs();
        }

        try (ObjectInputStream in =
                     new ObjectInputStream(new FileInputStream(DATA_FILE))) {
            db = (Database) in.readObject();
        } catch (Exception e) {
            db = new Database();
        }

        if (db.courses.isEmpty()) {
            addCourses();
            saveDatabase();
        }
    }

    private void saveDatabase() {
        try {
            File folder = new File(DATA_DIR);
            if (!folder.exists()) {
                folder.mkdirs();
            }

            try (ObjectOutputStream out =
                         new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
                out.writeObject(db);
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(
                    frame, "Unable to save data: " + e.getMessage()
            );
        }
    }

    private void addCourses() {
        Course java = new Course(
                1, "Java Programming",
                "Software Development", "Beginner",
                "Software Developer",
                "Learn Java programming from the basics."
        );

        java.lessons.add(new Lesson("Introduction to Java",
                "Java is a programming language used to create desktop, web and enterprise applications.\n\n" +
                "Java programs are compiled into bytecode that runs on the Java Virtual Machine (JVM).\n\n" +
                "Important terms:\n• JDK: Tools for developing Java programs.\n" +
                "• JVM: Executes Java bytecode.\n• JRE: Runtime components for running Java applications."));

        java.lessons.add(new Lesson("Variables and Data Types",
                "Variables store information in a program.\n\n" +
                "Common Java data types:\n• int: Whole numbers\n• double: Decimal numbers\n" +
                "• char: A single character\n• boolean: true or false\n• String: Text\n\n" +
                "Example:\nint age = 20;\ndouble price = 25.5;\nString name = \"Aman\";\n"));

        java.lessons.add(new Lesson("Conditional Statements",
                "Conditional statements allow a program to make decisions.\n\n" +
                "Example:\nint number = 8;\nif (number % 2 == 0) {\n" +
                "    System.out.println(\"Even\");\n} else {\n" +
                "    System.out.println(\"Odd\");\n}\n\n" +
                "The if statement checks a condition. The else block runs when the condition is false."));

        java.lessons.add(new Lesson("Loops",
                "Loops repeat a block of code.\n\n" +
                "A for loop example:\nfor (int i = 1; i <= 5; i++) {\n" +
                "    System.out.println(i);\n}\n\n" +
                "A while loop continues while its condition is true.\n" +
                "Use loops when you need to repeat an operation."));

        java.lessons.add(new Lesson("Object-Oriented Programming",
                "Object-oriented programming organizes programs using classes and objects.\n\n" +
                "Class: A blueprint for objects.\nObject: An instance of a class.\n" +
                "Inheritance: Allows a class to reuse another class's properties and methods.\n" +
                "Encapsulation: Combines data and methods and controls access to data.\n" +
                "Polymorphism: Allows one interface or method name to have different implementations."));

        java.exercises.add(new Exercise(
                "What is the correct data type for the whole number 25?",
                new String[]{"double", "int", "boolean", "String"}, 1,
                "int stores whole numbers."
        ));

        java.exercises.add(new Exercise(
                "Which keyword is used to create a class in Java?",
                new String[]{"define", "object", "class", "newclass"}, 2,
                "The class keyword declares a class."
        ));

        java.exercises.add(new Exercise(
                "What is the output of 10 % 3?",
                new String[]{"3", "1", "0", "10"}, 1,
                "The % operator returns the remainder. The remainder is 1."
        ));

        Course ai = new Course(
                2, "Artificial Intelligence",
                "Artificial Intelligence", "Beginner",
                "AI Engineer",
                "Understand AI concepts and intelligent systems."
        );

        ai.lessons.add(new Lesson("Introduction to AI",
                "Artificial Intelligence (AI) is a field of computing that develops systems capable of performing tasks that normally require human intelligence.\n\n" +
                "Applications include voice assistants, image recognition, recommendation systems and language processing.\n\n" +
                "AI systems can use rules, search methods, machine learning and other techniques."));

        ai.lessons.add(new Lesson("Types of AI",
                "AI can be classified by capability and functionality.\n\n" +
                "Narrow AI: Designed for specific tasks, such as image recognition.\n" +
                "General AI: A hypothetical system with broad human-like capabilities.\n\n" +
                "Many practical AI applications today are examples of narrow AI."));

        ai.lessons.add(new Lesson("Search and Problem Solving",
                "AI systems can search possible states to find solutions.\n\n" +
                "Breadth-First Search explores nearby states first.\n" +
                "Depth-First Search explores one path deeply before backtracking.\n" +
                "Heuristics estimate how close a state is to a goal.\n\n" +
                "Search methods are useful in games, planning and route finding."));

        ai.lessons.add(new Lesson("Knowledge Representation",
                "Knowledge representation describes information in a form a computer can process.\n\n" +
                "Examples include logical statements, rules, graphs and semantic networks.\n\n" +
                "A rule might be: IF a student passes all required subjects, THEN the student is eligible to graduate."));

        ai.lessons.add(new Lesson("Applications of AI",
                "AI is used in healthcare, education, transport, agriculture and finance.\n\n" +
                "Examples include medical image analysis, learning recommendations, fraud detection and traffic prediction.\n\n" +
                "AI systems should be evaluated for accuracy, fairness, privacy and reliability."));

        ai.exercises.add(new Exercise(
                "Which of these is an example of AI?",
                new String[]{"A basic light switch", "Image recognition", "A plain notebook", "A ruler"},
                1, "Image recognition is a common AI application."
        ));

        ai.exercises.add(new Exercise(
                "What does a heuristic do in search?",
                new String[]{"Deletes all states", "Estimates closeness to a goal", "Stores passwords", "Compiles Java"},
                1, "A heuristic estimates how promising a state is."
        ));

        ai.exercises.add(new Exercise(
                "Which is a common AI application?",
                new String[]{"Fraud detection", "A paper clip", "A chair", "A plain pencil"},
                0, "AI can help detect unusual transaction patterns."
        ));

        Course ml = new Course(
                3, "Machine Learning",
                "Machine Learning", "Intermediate",
                "Machine Learning Engineer",
                "Learn how computers find patterns in data."
        );

        ml.lessons.add(new Lesson("Introduction to Machine Learning",
                "Machine Learning (ML) is a branch of AI that enables systems to learn patterns from data.\n\n" +
                "Instead of writing every rule manually, developers train models using examples.\n\n" +
                "Applications include prediction, classification, recommendation and anomaly detection."));

        ml.lessons.add(new Lesson("Supervised Learning",
                "Supervised learning uses labelled examples.\n\n" +
                "Classification predicts categories, such as spam or not spam.\n" +
                "Regression predicts numerical values, such as house prices.\n\n" +
                "The model learns a relationship between input features and known outputs."));

        ml.lessons.add(new Lesson("Unsupervised Learning",
                "Unsupervised learning works with data without predefined target labels.\n\n" +
                "Clustering groups similar data points.\n" +
                "Dimensionality reduction represents data using fewer features.\n\n" +
                "These methods can help discover structure in a dataset."));

        ml.lessons.add(new Lesson("Training and Testing",
                "A dataset is often divided into training and testing portions.\n\n" +
                "The training set is used to fit the model.\n" +
                "The testing set evaluates how well it performs on unseen examples.\n\n" +
                "Overfitting occurs when a model learns training details too closely and performs poorly on new data."));

        ml.lessons.add(new Lesson("Model Evaluation",
                "Evaluation measures model performance.\n\n" +
                "Classification metrics include accuracy, precision, recall and F1 score.\n" +
                "Regression metrics include mean absolute error and mean squared error.\n\n" +
                "Choose metrics according to the problem and consequences of incorrect predictions."));

        ml.exercises.add(new Exercise(
                "Which learning type uses labelled data?",
                new String[]{"Supervised", "Unsupervised", "Random guessing", "None"},
                0, "Supervised learning uses input examples with known labels."
        ));

        ml.exercises.add(new Exercise(
                "Which task predicts a continuous number?",
                new String[]{"Classification", "Regression", "Sorting", "Encryption"},
                1, "Regression predicts numerical values."
        ));

        ml.exercises.add(new Exercise(
                "What is overfitting?",
                new String[]{"A model works only with new data", "A model fits training data too closely", "A model has no parameters", "A dataset has no rows"},
                1, "Overfitting can reduce performance on unseen data."
        ));

        Course ds = new Course(
                4, "Data Science",
                "Data Science", "Beginner",
                "Data Scientist",
                "Learn data analysis, statistics and interpretation."
        );

        ds.lessons.add(new Lesson("Introduction to Data Science",
                "Data Science combines statistics, computing and domain knowledge to extract useful information from data.\n\n" +
                "A typical workflow includes asking a question, collecting data, cleaning it, analysing it, communicating results and evaluating conclusions."));

        ds.lessons.add(new Lesson("Types of Data",
                "Numerical data represents quantities.\nCategorical data represents groups or labels.\n\n" +
                "Discrete data is countable, such as the number of students.\n" +
                "Continuous data can take values within a range, such as height.\n\n" +
                "Understanding data types helps determine suitable analysis methods."));

        ds.lessons.add(new Lesson("Mean, Median and Mode",
                "Mean = Sum of all values / Number of values.\n\n" +
                "Example: 2, 4, 6\nMean = (2 + 4 + 6) / 3 = 4.\n\n" +
                "Median is the middle value after sorting.\n" +
                "Mode is the most frequently occurring value.\n\n" +
                "The median is often less affected by extreme values than the mean."));

        ds.lessons.add(new Lesson("Data Cleaning",
                "Data cleaning improves data quality.\n\n" +
                "Common tasks include handling missing values, removing duplicates, correcting inconsistent formats and checking invalid values.\n\n" +
                "Always understand why data is missing before deciding how to handle it."));

        ds.lessons.add(new Lesson("Data Visualization",
                "Visualizations help communicate patterns.\n\n" +
                "Bar charts compare categories.\nLine charts show trends over time.\n" +
                "Histograms show numerical distributions.\nScatter plots show relationships between two numerical variables.\n\n" +
                "Choose a chart that matches your question."));

        ds.exercises.add(new Exercise(
                "What is the mean of 2, 4 and 6?",
                new String[]{"2", "3", "4", "6"}, 2,
                "The mean is (2 + 4 + 6) / 3 = 4."
        ));

        ds.exercises.add(new Exercise(
                "Which chart is commonly used to show trends over time?",
                new String[]{"Line chart", "Pie chart only", "Word cloud", "Map only"},
                0, "A line chart is commonly used for trends over time."
        ));

        ds.exercises.add(new Exercise(
                "What should you do with duplicate records during data cleaning?",
                new String[]{"Always multiply them", "Identify and handle them appropriately", "Ignore all data quality", "Convert all to text"},
                1, "Duplicate handling depends on the dataset and task."
        ));

        Course web = new Course(
                5, "Web Development",
                "Web Development", "Beginner",
                "Web Developer",
                "Learn how websites are structured and styled."
        );

        web.lessons.add(new Lesson("How Websites Work",
                "A website is accessed using a web browser.\n\n" +
                "The browser requests resources from a server using HTTP or HTTPS.\n" +
                "The server responds with content such as HTML, CSS, JavaScript and images.\n\n" +
                "HTML structures a page, CSS styles it, and JavaScript can add browser-side interactivity."));

        web.lessons.add(new Lesson("HTML Fundamentals",
                "HTML defines the structure of a webpage.\n\n" +
                "Example:\n<!DOCTYPE html>\n<html>\n<body>\n" +
                "<h1>My First Page</h1>\n<p>Hello, world!</p>\n" +
                "</body>\n</html>\n\n" +
                "Headings, paragraphs, links and images are common HTML elements."));

        web.lessons.add(new Lesson("CSS Fundamentals",
                "CSS controls the appearance of webpages.\n\n" +
                "Example:\nh1 {\n  color: blue;\n  font-size: 28px;\n}\n\n" +
                "CSS can control colours, spacing, typography, layout and responsive design."));

        web.lessons.add(new Lesson("Forms and Links",
                "HTML links use the anchor element.\n" +
                "Example: <a href=\"page.html\">Open page</a>\n\n" +
                "Forms collect information from users using inputs, labels and buttons.\n\n" +
                "Good forms should have clear labels and accessible controls."));

        web.lessons.add(new Lesson("Responsive Design",
                "Responsive design helps pages work across different screen sizes.\n\n" +
                "Useful techniques include flexible layouts, relative units, flexible images and CSS media queries.\n\n" +
                "Test the page on mobile and desktop layouts."));

        web.exercises.add(new Exercise(
                "Which language structures a webpage?",
                new String[]{"HTML", "SQL", "Java bytecode", "CSV"},
                0, "HTML defines webpage structure."
        ));

        web.exercises.add(new Exercise(
                "Which technology styles a webpage?",
                new String[]{"CSS", "HTML only", "A database", "JAR"},
                0, "CSS controls visual presentation."
        ));

        web.exercises.add(new Exercise(
                "Which HTML element creates a hyperlink?",
                new String[]{"<p>", "<a>", "<h1>", "<table>"},
                1, "The anchor element creates a hyperlink."
        ));

        Course cyber = new Course(
                6, "Cyber Security",
                "Cyber Security", "Beginner",
                "Cyber Security Analyst",
                "Learn security fundamentals and safe computing."
        );

        cyber.lessons.add(new Lesson("Introduction to Cyber Security",
                "Cyber security protects computers, networks and information from unauthorized access, damage and disruption.\n\n" +
                "The CIA triad means:\nConfidentiality: Only authorized people can access information.\n" +
                "Integrity: Information remains accurate and trustworthy.\n" +
                "Availability: Systems and information remain accessible when needed."));

        cyber.lessons.add(new Lesson("Common Cyber Threats",
                "Phishing tricks people into revealing information or opening harmful links.\n" +
                "Malware is software designed to cause harm or perform unauthorized actions.\n" +
                "Ransomware can encrypt files and demand payment.\n" +
                "Social engineering manipulates people into unsafe actions.\n\n" +
                "Be cautious with unexpected messages and attachments."));

        cyber.lessons.add(new Lesson("Passwords and Authentication",
                "Use long, unique passwords for different accounts.\n" +
                "A password manager can help create and store unique passwords.\n" +
                "Multi-factor authentication adds another verification step.\n\n" +
                "Never share passwords or verification codes with untrusted people."));

        cyber.lessons.add(new Lesson("Network Security",
                "Network security helps protect devices and communications.\n\n" +
                "Firewalls control network traffic according to rules.\n" +
                "HTTPS encrypts communication between a browser and a website.\n" +
                "Updates help fix known security vulnerabilities.\n\n" +
                "Use trusted networks and secure router settings."));

        cyber.lessons.add(new Lesson("Safe Computing",
                "Install software from trusted sources.\n" +
                "Keep operating systems and applications updated.\n" +
                "Back up important files.\n" +
                "Verify website addresses before entering credentials.\n" +
                "Report suspicious messages instead of clicking their links."));

        cyber.exercises.add(new Exercise(
                "What is phishing?",
                new String[]{"A method to trick users into revealing information", "A computer monitor", "A programming loop", "A backup drive"},
                0, "Phishing uses deceptive messages or websites to trick people."
        ));

        cyber.exercises.add(new Exercise(
                "Which action improves account security?",
                new String[]{"Reusing one password everywhere", "Sharing verification codes", "Using unique passwords and MFA", "Ignoring updates"},
                2, "Unique passwords and multi-factor authentication improve security."
        ));

        cyber.exercises.add(new Exercise(
                "What does the confidentiality principle protect?",
                new String[]{"Access by unauthorized people", "Screen brightness", "File colour", "Internet speed"},
                0, "Confidentiality limits information access to authorized parties."
        ));

        Course cloud = new Course(
                7, "Cloud Computing",
                "Cloud Computing", "Intermediate",
                "Cloud Engineer",
                "Understand cloud services and infrastructure."
        );

        cloud.lessons.add(new Lesson("Introduction to Cloud Computing",
                "Cloud computing provides computing resources over a network.\n\n" +
                "Resources can include servers, storage, databases and applications.\n" +
                "Cloud services can help organizations scale resources and avoid managing all physical infrastructure themselves."));

        cloud.lessons.add(new Lesson("Cloud Service Models",
                "IaaS provides virtualized computing infrastructure.\n" +
                "PaaS provides a platform for building and deploying applications.\n" +
                "SaaS provides ready-to-use software over a network.\n\n" +
                "The service model determines which responsibilities belong to the provider and the customer."));

        cloud.lessons.add(new Lesson("Cloud Deployment Models",
                "Public cloud services are provided for use by multiple customers.\n" +
                "Private cloud infrastructure is dedicated to an organization.\n" +
                "Hybrid cloud combines private infrastructure with public cloud services.\n\n" +
                "The appropriate model depends on requirements, costs and policies."));

        cloud.lessons.add(new Lesson("Cloud Storage",
                "Cloud storage keeps data on remotely managed infrastructure.\n\n" +
                "Object storage is useful for files and unstructured data.\n" +
                "Block storage provides storage volumes for applications.\n" +
                "File storage organizes data in files and directories.\n\n" +
                "Access controls and backups are important for protecting data."));

        cloud.lessons.add(new Lesson("Cloud Security",
                "Cloud security involves identity management, access controls, encryption, monitoring and secure configuration.\n\n" +
                "Cloud providers and customers share security responsibilities.\n" +
                "Understand who manages operating systems, applications, data and physical infrastructure for your chosen service."));

        cloud.exercises.add(new Exercise(
                "Which cloud model provides ready-to-use software?",
                new String[]{"IaaS", "PaaS", "SaaS", "LAN"},
                2, "SaaS delivers ready-to-use software."
        ));

        cloud.exercises.add(new Exercise(
                "What does IaaS provide?",
                new String[]{"Virtualized infrastructure", "Only a word processor", "A programming language", "A physical notebook"},
                0, "IaaS provides computing infrastructure such as virtual machines and storage."
        ));

        cloud.exercises.add(new Exercise(
                "Which practice improves cloud security?",
                new String[]{"Publicly sharing all credentials", "Applying access controls", "Disabling all updates", "Using no backups"},
                1, "Access controls restrict resources to authorized users."
        ));

        Course oop = new Course(
                8, "Advanced Java and OOP",
                "Software Development", "Advanced",
                "Software Developer",
                "Explore inheritance, interfaces and exception handling."
        );

        oop.lessons.add(new Lesson("Inheritance",
                "Inheritance allows a subclass to reuse and extend a superclass.\n\n" +
                "Example:\nclass Animal {\n    void sound() {\n        System.out.println(\"Sound\");\n    }\n}\n" +
                "class Dog extends Animal {\n}\n\n" +
                "Dog inherits the accessible methods of Animal."));

        oop.lessons.add(new Lesson("Interfaces",
                "An interface defines a contract that implementing classes agree to follow.\n\n" +
                "Example:\ninterface Printable {\n    void print();\n}\n\n" +
                "A class implements an interface and provides the required method implementations."));

        oop.lessons.add(new Lesson("Exception Handling",
                "Exception handling deals with exceptional situations during execution.\n\n" +
                "try contains code that may throw an exception.\ncatch handles a matching exception.\nfinally can perform cleanup.\n\n" +
                "Use specific exception types and avoid silently ignoring failures."));

        oop.lessons.add(new Lesson("Collections",
                "The Java Collections Framework provides reusable data structures.\n\n" +
                "List stores an ordered collection.\nSet stores unique elements.\nMap stores key-value associations.\n\n" +
                "ArrayList is a commonly used implementation of List."));

        oop.lessons.add(new Lesson("File Handling",
                "Java supports file operations through APIs such as java.io and java.nio.file.\n\n" +
                "Use try-with-resources for resources that should be closed automatically.\n" +
                "Handle IOException when file operations fail.\n" +
                "Choose a file format that suits the data and its future maintenance."));

        oop.exercises.add(new Exercise(
                "Which keyword creates a subclass?",
                new String[]{"extends", "inherits", "superclass", "import"},
                0, "The extends keyword is used for class inheritance."
        ));

        oop.exercises.add(new Exercise(
                "Which collection stores unique elements?",
                new String[]{"List", "Set", "ArrayList only", "String"},
                1, "Set is designed to store unique elements."
        ));

        oop.exercises.add(new Exercise(
                "Which block handles an exception?",
                new String[]{"catch", "class", "package", "return"},
                0, "A catch block handles matching exceptions."
        ));

        db.courses.add(java);
        db.courses.add(ai);
        db.courses.add(ml);
        db.courses.add(ds);
        db.courses.add(web);
        db.courses.add(cyber);
        db.courses.add(cloud);
        db.courses.add(oop);
    }

    private void setupFrame(String title) {
        if (frame != null) {
            frame.dispose();
        }

        frame = new JFrame(title);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1100, 750);
        frame.setMinimumSize(new Dimension(850, 600));
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setLocationRelativeTo(null);
    }

    private JButton button(String text) {
        JButton b = new JButton(text);
        b.setFont(new Font("Arial", Font.BOLD, 14));
        b.setFocusPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    private JPanel whitePanel() {
        JPanel p = new JPanel();
        p.setBackground(Color.WHITE);
        p.setBorder(new EmptyBorder(20, 20, 20, 20));
        return p;
    }

    private JLabel title(String text, int size) {
        JLabel l = new JLabel(text, SwingConstants.CENTER);
        l.setFont(new Font("Arial", Font.BOLD, size));
        l.setForeground(primary);
        return l;
    }

    private void showStartPage() {
        if (db.students.isEmpty()) {
            showRegistrationPage();
        } else {
            showLoginPage();
        }
    }

    private void showRegistrationPage() {
        setupFrame("Intelligent Course Recommendation System - Registration");

        JPanel root = new JPanel(new GridBagLayout());
        root.setBackground(background);

        JPanel form = whitePanel();
        form.setLayout(new GridLayout(0, 2, 12, 14));

        nameField = new JTextField(20);
        usernameField = new JTextField(20);
        passwordField = new JPasswordField(20);

        interestBox = new JComboBox<>(new String[]{
                "Software Development",
                "Artificial Intelligence",
                "Machine Learning",
                "Data Science",
                "Web Development",
                "Cyber Security",
                "Cloud Computing"
        });

        skillBox = new JComboBox<>(new String[]{
                "Beginner", "Intermediate", "Advanced"
        });

        careerBox = new JComboBox<>(new String[]{
                "Software Developer",
                "AI Engineer",
                "Machine Learning Engineer",
                "Data Scientist",
                "Web Developer",
                "Cyber Security Analyst",
                "Cloud Engineer"
        });

        form.add(new JLabel("Full Name"));
        form.add(nameField);

        form.add(new JLabel("Username"));
        form.add(usernameField);

        form.add(new JLabel("Password"));
        form.add(passwordField);

        form.add(new JLabel("Interest"));
        form.add(interestBox);

        form.add(new JLabel("Skill Level"));
        form.add(skillBox);

        form.add(new JLabel("Career Goal"));
        form.add(careerBox);

        JButton register = button("CREATE ACCOUNT");
        JButton login = button("ALREADY REGISTERED? LOGIN");

        form.add(register);
        form.add(login);

        register.addActionListener(e -> registerStudent());
        login.addActionListener(e -> showLoginPage());

        JPanel content = new JPanel(new BorderLayout(15, 25));
        content.setBackground(background);
        content.add(title("Intelligent Course Recommendation System", 27),
                BorderLayout.NORTH);
        content.add(form, BorderLayout.CENTER);

        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        c.insets = new Insets(20, 20, 20, 20);
        root.add(content, c);

        frame.add(root);
        frame.setVisible(true);
    }

    private void registerStudent() {
        String name = nameField.getText().trim();
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (name.isEmpty() || username.isEmpty() || password.isEmpty()) {
            message("Please fill in all fields.");
            return;
        }

        if (password.length() < 6) {
            message("Password must contain at least 6 characters.");
            return;
        }

        for (Student s : db.students) {
            if (s.username.equalsIgnoreCase(username)) {
                message("This username already exists.");
                return;
            }
        }

        Student s = new Student(
                nextStudentId(), name, username, hashPassword(password),
                interestBox.getSelectedItem().toString(),
                skillBox.getSelectedItem().toString(),
                careerBox.getSelectedItem().toString()
        );

        db.students.add(s);
        db.activities.add(username + " registered");
        saveDatabase();

        JOptionPane.showMessageDialog(
                frame, "Account created successfully. Please log in."
        );

        showLoginPage();
    }

    private void showLoginPage() {
        setupFrame("Intelligent Course Recommendation System - Login");

        JPanel root = new JPanel(new GridBagLayout());
        root.setBackground(background);

        JPanel form = whitePanel();
        form.setLayout(new GridLayout(0, 2, 12, 18));

        loginUsername = new JTextField(20);
        loginPassword = new JPasswordField(20);

        form.add(new JLabel("Username"));
        form.add(loginUsername);

        form.add(new JLabel("Password"));
        form.add(loginPassword);

        JButton login = button("LOGIN");
        JButton register = button("CREATE NEW ACCOUNT");

        form.add(login);
        form.add(register);

        login.addActionListener(e -> loginStudent());
        register.addActionListener(e -> showRegistrationPage());

        JPanel content = new JPanel(new BorderLayout(15, 25));
        content.setBackground(background);
        content.add(title("Intelligent Course Recommendation System", 27),
                BorderLayout.NORTH);
        content.add(form, BorderLayout.CENTER);

        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        c.insets = new Insets(20, 20, 20, 20);
        root.add(content, c);

        frame.add(root);
        frame.setVisible(true);
    }

    private void loginStudent() {
        String username = loginUsername.getText().trim();
        String password = new String(loginPassword.getPassword());

        for (Student s : db.students) {
            if (s.username.equalsIgnoreCase(username)
                    && verifyPassword(password, s.password)) {

                currentStudent = s;

                if (currentStudent.completedLessons == null) {
                    currentStudent.completedLessons = new ArrayList<>();
                }
                if (currentStudent.completedExercises == null) {
                    currentStudent.completedExercises = new ArrayList<>();
                }
                if (currentStudent.completedCourseIds == null) {
                    currentStudent.completedCourseIds = new ArrayList<>();
                }

                db.activities.add(username + " logged in");
                saveDatabase();
                showDashboard();
                return;
            }
        }

        message("Invalid username or password.");
    }

    private String hashPassword(String password) {
        try {
            int iterations = 120000;
            byte[] salt = new byte[16];
            new SecureRandom().nextBytes(salt);

            PBEKeySpec spec = new PBEKeySpec(
                    password.toCharArray(), salt, iterations, 256
            );

            byte[] hash = SecretKeyFactory
                    .getInstance("PBKDF2WithHmacSHA256")
                    .generateSecret(spec).getEncoded();

            spec.clearPassword();

            return "PBKDF2$" + iterations + "$"
                    + Base64.getEncoder().encodeToString(salt) + "$"
                    + Base64.getEncoder().encodeToString(hash);

        } catch (Exception e) {
            throw new IllegalStateException("Password hashing failed.", e);
        }
    }

    private boolean verifyPassword(String password, String stored) {
        if (stored == null) {
            return false;
        }

        try {
            String[] parts = stored.split("\\$");

            if (parts.length != 4 || !parts[0].equals("PBKDF2")) {
                return false;
            }

            int iterations = Integer.parseInt(parts[1]);
            byte[] salt = Base64.getDecoder().decode(parts[2]);
            byte[] expected = Base64.getDecoder().decode(parts[3]);

            PBEKeySpec spec = new PBEKeySpec(
                    password.toCharArray(), salt, iterations,
                    expected.length * 8
            );

            byte[] actual = SecretKeyFactory
                    .getInstance("PBKDF2WithHmacSHA256")
                    .generateSecret(spec).getEncoded();

            spec.clearPassword();

            return MessageDigest.isEqual(expected, actual);

        } catch (Exception e) {
            return false;
        }
    }

    private void showDashboard() {
        setupFrame("Intelligent Course Recommendation System");

        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBackground(background);
        root.setBorder(new EmptyBorder(15, 18, 18, 18));

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(primary);
        header.setBorder(new EmptyBorder(15, 20, 15, 20));

        welcomeLabel = new JLabel("Welcome, " + currentStudent.name);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 24));
        welcomeLabel.setForeground(Color.WHITE);

        JButton logout = button("LOGOUT");
        logout.addActionListener(e -> {
            currentStudent = null;
            showLoginPage();
        });

        header.add(welcomeLabel, BorderLayout.CENTER);
        header.add(logout, BorderLayout.EAST);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("Arial", Font.BOLD, 14));

        tabs.addTab("Home", createHomePanel());
        tabs.addTab("Course Recommendations", createRecommendationPanel());
        tabs.addTab("Study & Practice", createStudyPanel());
        tabs.addTab("My Progress", createProgressPanel());

        root.add(header, BorderLayout.NORTH);
        root.add(tabs, BorderLayout.CENTER);

        frame.add(root);
        frame.setVisible(true);
        refreshHome();
    }

    private JPanel createHomePanel() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(background);
        panel.setBorder(new EmptyBorder(18, 18, 18, 18));

        JPanel stats = new JPanel(new GridLayout(2, 2, 12, 12));
        stats.setBackground(background);

        totalCoursesLabel = new JLabel();
        completedCoursesLabel = new JLabel();
        studyHoursLabel = new JLabel();
        completedLessonsLabel = new JLabel();

        stats.add(statCard("Available Courses", totalCoursesLabel));
        stats.add(statCard("Completed Courses", completedCoursesLabel));
        stats.add(statCard("Study Hours", studyHoursLabel));
        stats.add(statCard("Lessons Completed", completedLessonsLabel));

        JPanel center = whitePanel();
        center.setLayout(new BorderLayout(10, 10));

        JLabel heading = title("Your Learning Dashboard", 22);

        JTextArea intro = new JTextArea(
                "Welcome to your personalised learning space!\n\n" +
                "Explore the recommended courses based on your interests, skills and career goal.\n\n" +
                "Open Study & Practice to read lessons, attempt quizzes and track your learning.\n\n" +
                "Your account and progress are saved locally so you can continue later."
        );

        intro.setEditable(false);
        intro.setLineWrap(true);
        intro.setWrapStyleWord(true);
        intro.setFont(new Font("Arial", Font.PLAIN, 16));
        intro.setBackground(Color.WHITE);

        center.add(heading, BorderLayout.NORTH);
        center.add(intro, BorderLayout.CENTER);

        panel.add(stats, BorderLayout.NORTH);
        panel.add(center, BorderLayout.CENTER);

        return panel;
    }

    private JPanel statCard(String label, JLabel value) {
        JPanel p = new JPanel(new GridLayout(2, 1, 5, 5));
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 225, 230)),
                new EmptyBorder(12, 12, 12, 12)
        ));

        JLabel name = new JLabel(label, SwingConstants.CENTER);
        name.setFont(new Font("Arial", Font.BOLD, 15));

        value.setHorizontalAlignment(SwingConstants.CENTER);
        value.setFont(new Font("Arial", Font.BOLD, 25));
        value.setForeground(primary);

        p.add(name);
        p.add(value);

        return p;
    }

    private JPanel createRecommendationPanel() {
        JPanel panel = whitePanel();
        panel.setLayout(new BorderLayout(12, 12));

        JLabel heading = title("Recommended Courses For You", 22);

        JTextArea description = new JTextArea(
                "Recommendations are calculated using your interest, skill level and career goal.\n" +
                "Matching interest contributes 50 points, matching skill level 20 points, " +
                "and matching career goal 30 points."
        );

        description.setEditable(false);
        description.setLineWrap(true);
        description.setWrapStyleWord(true);
        description.setBackground(Color.WHITE);
        description.setFont(new Font("Arial", Font.PLAIN, 14));

        recommendationModel = new DefaultListModel<>();
        JList<String> list = new JList<>(recommendationModel);
        list.setFont(new Font("Arial", Font.PLAIN, 15));

        JButton refresh = button("REFRESH RECOMMENDATIONS");
        JButton open = button("OPEN SELECTED COURSE");

        refresh.addActionListener(e -> refreshRecommendations());
        open.addActionListener(e -> {
            int index = list.getSelectedIndex();
            if (index < 0) {
                message("Select a course first.");
                return;
            }

            Course c = courseFromRecommendation(
                    recommendationModel.getElementAt(index)
            );

            if (c != null) {
                showCourseDetails(c);
            }
        });

        JPanel buttons = new JPanel(new FlowLayout());
        buttons.setBackground(Color.WHITE);
        buttons.add(refresh);
        buttons.add(open);

        panel.add(heading, BorderLayout.NORTH);
        panel.add(description, BorderLayout.PAGE_START);
        panel.add(new JScrollPane(list), BorderLayout.CENTER);
        panel.add(buttons, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createStudyPanel() {
        JPanel panel = new JPanel(new BorderLayout(12, 12));
        panel.setBackground(background);
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel top = whitePanel();
        top.setLayout(new GridLayout(0, 2, 10, 10));

        courseSelector = new JComboBox<>();
        for (Course course : db.courses) {
            courseSelector.addItem(course);
        }

        lessonSelector = new JComboBox<>();
        JButton loadCourse = button("LOAD COURSE");
        JButton loadLesson = button("OPEN LESSON");
        JButton completeLesson = button("MARK LESSON COMPLETED");
        JButton practice = button("PRACTICE EXERCISES");

        top.add(new JLabel("Choose Course"));
        top.add(courseSelector);
        top.add(new JLabel("Choose Lesson"));
        top.add(lessonSelector);
        top.add(loadCourse);
        top.add(loadLesson);

        lessonArea = new JTextArea();
        lessonArea.setEditable(false);
        lessonArea.setLineWrap(true);
        lessonArea.setWrapStyleWord(true);
        lessonArea.setFont(new Font("Arial", Font.PLAIN, 16));
        lessonArea.setMargin(new Insets(15, 15, 15, 15));

        JScrollPane lessonScroll = new JScrollPane(lessonArea);

        JPanel buttons = new JPanel(new FlowLayout());
        buttons.setBackground(Color.WHITE);
        buttons.add(completeLesson);
        buttons.add(practice);

        loadCourse.addActionListener(e -> loadSelectedCourse());
        loadLesson.addActionListener(e -> loadSelectedLesson());
        completeLesson.addActionListener(e -> completeSelectedLesson());
        practice.addActionListener(e -> startPractice());

        courseSelector.addActionListener(e -> loadSelectedCourse());

        panel.add(top, BorderLayout.NORTH);
        panel.add(lessonScroll, BorderLayout.CENTER);
        panel.add(buttons, BorderLayout.SOUTH);

        loadSelectedCourse();

        return panel;
    }

    private JPanel createProgressPanel() {
        JPanel panel = whitePanel();
        panel.setLayout(new BorderLayout(15, 15));

        JLabel heading = title("My Learning Progress", 23);

        JPanel stats = new JPanel(new GridLayout(3, 2, 12, 12));
        stats.setBackground(Color.WHITE);

        completedCoursesLabel = new JLabel();
        completedLessonsLabel = new JLabel();
        completedExercisesLabel = new JLabel();
        studyHoursLabel = new JLabel();

        stats.add(new JLabel("Courses completed:"));
        stats.add(completedCoursesLabel);

        stats.add(new JLabel("Lessons completed:"));
        stats.add(completedLessonsLabel);

        stats.add(new JLabel("Exercises answered correctly:"));
        stats.add(completedExercisesLabel);

        stats.add(new JLabel("Study hours recorded:"));
        stats.add(studyHoursLabel);

        progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true);

        JPanel progressPanel = new JPanel(new BorderLayout(10, 10));
        progressPanel.setBackground(Color.WHITE);
        progressPanel.add(new JLabel("Overall learning completion"),
                BorderLayout.NORTH);
        progressPanel.add(progressBar, BorderLayout.CENTER);

        activityModel = new DefaultListModel<>();
        JList<String> activities = new JList<>(activityModel);

        JPanel activityPanel = new JPanel(new BorderLayout(8, 8));
        activityPanel.setBackground(Color.WHITE);
        activityPanel.add(new JLabel("Recent Activities"), BorderLayout.NORTH);
        activityPanel.add(new JScrollPane(activities), BorderLayout.CENTER);

        JPanel center = new JPanel(new BorderLayout(15, 15));
        center.setBackground(Color.WHITE);
        center.add(stats, BorderLayout.NORTH);
        center.add(progressPanel, BorderLayout.CENTER);
        center.add(activityPanel, BorderLayout.SOUTH);

        panel.add(heading, BorderLayout.NORTH);
        panel.add(center, BorderLayout.CENTER);

        refreshProgress();

        return panel;
    }

    private void loadSelectedCourse() {
        if (courseSelector == null || lessonSelector == null) {
            return;
        }

        Course course = (Course) courseSelector.getSelectedItem();

        lessonSelector.removeAllItems();

        if (course == null) {
            lessonArea.setText("No course available.");
            return;
        }

        for (Lesson lesson : course.lessons) {
            lessonSelector.addItem(lesson);
        }

        lessonArea.setText(
                course.name + "\n\n" + course.description +
                "\n\nChoose a lesson and click OPEN LESSON."
        );
    }

    private void loadSelectedLesson() {
        Course course = (Course) courseSelector.getSelectedItem();
        Lesson lesson = (Lesson) lessonSelector.getSelectedItem();

        if (course == null || lesson == null) {
            message("Select a course and lesson.");
            return;
        }

        String key = lessonKey(course, lesson);

        lessonArea.setText(
                "COURSE: " + course.name + "\n" +
                "LESSON: " + lesson.name + "\n\n" +
                lesson.content + "\n\n" +
                "Status: " +
                (currentStudent.completedLessons.contains(key)
                        ? "Completed" : "Not completed")
        );

        currentStudent.studyHours++;
        saveDatabase();
        refreshProgress();
    }

    private void completeSelectedLesson() {
        Course course = (Course) courseSelector.getSelectedItem();
        Lesson lesson = (Lesson) lessonSelector.getSelectedItem();

        if (course == null || lesson == null) {
            message("Select a lesson first.");
            return;
        }

        String key = lessonKey(course, lesson);

        if (currentStudent.completedLessons.contains(key)) {
            message("You have already completed this lesson.");
            return;
        }

        currentStudent.completedLessons.add(key);
        db.activities.add(currentStudent.username +
                " completed lesson: " + lesson.name);

        saveDatabase();
        loadSelectedLesson();
        refreshHome();
        refreshProgress();

        message("Lesson marked as completed!");
    }

    private void startPractice() {
        Course course = (Course) courseSelector.getSelectedItem();

        if (course == null || course.exercises.isEmpty()) {
            message("No exercises are available for this course.");
            return;
        }

        int correct = 0;
        int attempted = 0;

        for (int i = 0; i < course.exercises.size(); i++) {
            Exercise ex = course.exercises.get(i);
            String key = exerciseKey(course, i);

            if (currentStudent.completedExercises.contains(key)) {
                continue;
            }

            Object answer = JOptionPane.showInputDialog(
                    frame,
                    "Question " + (i + 1) + " of " + course.exercises.size()
                            + "\n\n" + ex.question,
                    course.name + " - Practice",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    ex.options,
                    ex.options[0]
            );

            if (answer == null) {
                break;
            }

            attempted++;

            int selected = -1;
            for (int j = 0; j < ex.options.length; j++) {
                if (ex.options[j].equals(answer.toString())) {
                    selected = j;
                    break;
                }
            }

            if (selected == ex.correctIndex) {
                correct++;
                currentStudent.completedExercises.add(key);
                JOptionPane.showMessageDialog(
                        frame, "Correct!\n\n" + ex.explanation
                );
            } else {
                JOptionPane.showMessageDialog(
                        frame,
                        "Not quite correct.\n\nCorrect answer: "
                                + ex.options[ex.correctIndex]
                                + "\n\n" + ex.explanation
                );
            }
        }

        db.activities.add(currentStudent.username + " practised " + course.name);
        saveDatabase();
        refreshHome();
        refreshProgress();

        JOptionPane.showMessageDialog(
                frame,
                "Practice session finished!\n\nQuestions attempted: "
                        + attempted + "\nCorrect answers: " + correct
                        + "\n\nCorrectly answered exercises are recorded."
        );
    }

    private void showCourseDetails(Course course) {
        StringBuilder text = new StringBuilder();

        text.append("Course: ").append(course.name).append("\n\n");
        text.append("Category: ").append(course.category).append("\n");
        text.append("Level: ").append(course.level).append("\n");
        text.append("Career: ").append(course.career).append("\n\n");
        text.append(course.description).append("\n\n");
        text.append("Lessons:\n");

        for (int i = 0; i < course.lessons.size(); i++) {
            text.append(i + 1).append(". ")
                    .append(course.lessons.get(i).name).append("\n");
        }

        text.append("\nPractice questions: ")
                .append(course.exercises.size());

        JOptionPane.showMessageDialog(
                frame, text.toString(), "Course Details",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void refreshHome() {
        if (totalCoursesLabel == null) {
            return;
        }

        totalCoursesLabel.setText(String.valueOf(db.courses.size()));
        completedCoursesLabel.setText(String.valueOf(
                currentStudent.completedCourseIds.size()
        ));
        studyHoursLabel.setText(String.valueOf(currentStudent.studyHours));
        completedLessonsLabel.setText(String.valueOf(
                currentStudent.completedLessons.size()
        ));

        refreshRecommendations();
        refreshProgress();
    }

    private void refreshRecommendations() {
        if (recommendationModel == null) {
            return;
        }

        recommendationModel.clear();

        ArrayList<RecommendationResult> results = new ArrayList<>();

        for (Course course : db.courses) {
            if (currentStudent.completedCourseIds.contains(course.id)) {
                continue;
            }

            int score = 0;
            ArrayList<String> reasons = new ArrayList<>();

            if (course.category.equalsIgnoreCase(currentStudent.interest)) {
                score += 50;
                reasons.add("Interest matches");
            }

            if (course.level.equalsIgnoreCase(currentStudent.skillLevel)) {
                score += 20;
                reasons.add("Skill level matches");
            }

            if (course.career.equalsIgnoreCase(currentStudent.careerGoal)) {
                score += 30;
                reasons.add("Career goal matches");
            }

            if (score >= 30) {
                results.add(new RecommendationResult(
                        course, score, String.join(", ", reasons)
                ));
            }
        }

        if (results.isEmpty()) {
            for (Course course : db.courses) {
                if (!currentStudent.completedCourseIds.contains(course.id)) {
                    results.add(new RecommendationResult(
                            course, 0, "General recommendation"
                    ));
                }

                if (results.size() == 3) {
                    break;
                }
            }
        }

        results.sort(
                Comparator.comparingInt(
                        RecommendationResult::getScore
                ).reversed()
        );

        db.recommendations.removeIf(
                r -> r.studentId == currentStudent.id
        );

        for (RecommendationResult result : results) {
            recommendationModel.addElement(
                    result.course.id + " | " + result.course.name
                            + " | Score: " + result.score + "%"
                            + " | " + result.reason
            );

            db.recommendations.add(new Recommendation(
                    currentStudent.id,
                    result.course.id,
                    result.score,
                    result.reason
            ));
        }

        saveDatabase();
    }

    private void refreshProgress() {
        if (completedCoursesLabel == null || progressBar == null) {
            return;
        }

        completedCoursesLabel.setText(String.valueOf(
                currentStudent.completedCourseIds.size()
        ));

        completedLessonsLabel.setText(String.valueOf(
                currentStudent.completedLessons.size()
        ));

        completedExercisesLabel.setText(String.valueOf(
                currentStudent.completedExercises.size()
        ));

        studyHoursLabel.setText(String.valueOf(currentStudent.studyHours));

        int totalLessons = 0;
        int totalExercises = 0;

        for (Course course : db.courses) {
            totalLessons += course.lessons.size();
            totalExercises += course.exercises.size();
        }

        int totalTasks = totalLessons + totalExercises;
        int done = currentStudent.completedLessons.size()
                + currentStudent.completedExercises.size();

        int percent = totalTasks == 0
                ? 0 : (int) (done * 100.0 / totalTasks);

        progressBar.setValue(Math.min(100, percent));
        progressBar.setString(percent + "% completed");

        if (activityModel != null) {
            activityModel.clear();

            for (int i = db.activities.size() - 1, count = 0;
                 i >= 0 && count < 15; i--) {

                String activity = db.activities.get(i);

                if (activity.toLowerCase().contains(
                        currentStudent.username.toLowerCase())) {
                    activityModel.addElement(activity);
                    count++;
                }
            }
        }
    }

    private Course courseFromRecommendation(String text) {
        try {
            int separator = text.indexOf(" | ");
            int id = Integer.parseInt(text.substring(0, separator));

            for (Course course : db.courses) {
                if (course.id == id) {
                    return course;
                }
            }
        } catch (Exception ignored) {
        }

        return null;
    }

    private String lessonKey(Course course, Lesson lesson) {
        return course.id + ":" + lesson.name;
    }

    private String exerciseKey(Course course, int index) {
        return course.id + ":exercise:" + index;
    }

    private int nextStudentId() {
        int max = 0;

        for (Student s : db.students) {
            max = Math.max(max, s.id);
        }

        return max + 1;
    }

    private void message(String text) {
        JOptionPane.showMessageDialog(frame, text);
    }

    static class Database implements Serializable {
        private static final long serialVersionUID = 1L;

        ArrayList<Student> students = new ArrayList<>();
        ArrayList<Course> courses = new ArrayList<>();
        ArrayList<Recommendation> recommendations = new ArrayList<>();
        ArrayList<String> activities = new ArrayList<>();
    }

    static class Student implements Serializable {
        private static final long serialVersionUID = 1L;

        int id;
        String name;
        String username;
        String password;
        String interest;
        String skillLevel;
        String careerGoal;
        int studyHours;

        ArrayList<String> completedLessons = new ArrayList<>();
        ArrayList<String> completedExercises = new ArrayList<>();
        ArrayList<Integer> completedCourseIds = new ArrayList<>();

        Student(
                int id,
                String name,
                String username,
                String password,
                String interest,
                String skillLevel,
                String careerGoal) {

            this.id = id;
            this.name = name;
            this.username = username;
            this.password = password;
            this.interest = interest;
            this.skillLevel = skillLevel;
            this.careerGoal = careerGoal;
        }
    }

    static class Course implements Serializable {
        private static final long serialVersionUID = 1L;

        int id;
        String name;
        String category;
        String level;
        String career;
        String description;

        ArrayList<Lesson> lessons = new ArrayList<>();
        ArrayList<Exercise> exercises = new ArrayList<>();

        Course(
                int id,
                String name,
                String category,
                String level,
                String career,
                String description) {

            this.id = id;
            this.name = name;
            this.category = category;
            this.level = level;
            this.career = career;
            this.description = description;
        }

        @Override
        public String toString() {
            return name + " (" + level + ")";
        }
    }

    static class Lesson implements Serializable {
        private static final long serialVersionUID = 1L;

        String name;
        String content;

        Lesson(String name, String content) {
            this.name = name;
            this.content = content;
        }

        @Override
        public String toString() {
            return name;
        }
    }

    static class Exercise implements Serializable {
        private static final long serialVersionUID = 1L;

        String question;
        String[] options;
        int correctIndex;
        String explanation;

        Exercise(
                String question,
                String[] options,
                int correctIndex,
                String explanation) {

            this.question = question;
            this.options = options;
            this.correctIndex = correctIndex;
            this.explanation = explanation;
        }
    }

    static class Recommendation implements Serializable {
        private static final long serialVersionUID = 1L;

        int studentId;
        int courseId;
        int score;
        String reason;

        Recommendation(
                int studentId,
                int courseId,
                int score,
                String reason) {

            this.studentId = studentId;
            this.courseId = courseId;
            this.score = score;
            this.reason = reason;
        }
    }

    static class RecommendationResult {
        Course course;
        int score;
        String reason;

        RecommendationResult(
                Course course,
                int score,
                String reason) {

            this.course = course;
            this.score = score;
            this.reason = reason;
        }

        int getScore() {
            return score;
        }
    }
}