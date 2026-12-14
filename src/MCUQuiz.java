package PACKAGE_NAME;

import java.util.Scanner;


class Score { // makes statements about how big of a fan of the MCU the user is
    private double quizScore;

    public Score(double quizScore) {
        this.quizScore = quizScore;
    }

    public double getQuizScore() {
        return quizScore;
    }

    public void setQuizScore(double quizScore) {
        this.quizScore = quizScore;
    }

    public void checkScore(String userName) { // this is what will be displayed at the end of the program
        System.out.println("--- RESULT ---");
        System.out.println(userName + ", your score is: " + quizScore + "/80");

        if (quizScore == 80) {
            System.out.println("Wow! " + userName + " is a big Marvel fan!");
        } else if (quizScore >= 60) {
            System.out.println("Nice! " + userName + " knows their Marvel stuff!");
        } else if (quizScore >= 40) {
            System.out.println("Seems like " + userName + " isn't that into Marvel...!");
        } else {
            System.out.println(userName + ", have you ever watched a Marvel film before?");
        }


    }
}


class User { // stores the data for the user information
    private Score score;
    private String name;
    private int age;
    private String date;
    private String collegeYear;
    private String favoriteSuperhero;
    private String favoriteVillain;


    public User(Score score, String name, int age, String date, String collegeYear, String favoriteSuperhero, String favoriteVillain) {
       this.score = score;
        this.name = name;
        this.age = age;
        this.date = date;
        this.collegeYear = collegeYear;
        this.favoriteSuperhero = favoriteSuperhero;
        this.favoriteVillain = favoriteVillain;
    }

    public Score getScore() {
        return score;
    }


    public String getName() {
        return name;
    }


    public int getAge() {
        return age;
    }


    public String getCollegeYear() {
        return collegeYear;
    }

    public String getFavoriteSuperhero() {
        return favoriteSuperhero;
    }


    public String getFavoriteVillain() {
        return favoriteVillain;
    }


    public void showUser() { // the information that will be displayed at the end of the program
        System.out.println("--- Superhero Quiz Profile ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Quiz date: " + date);
        System.out.println("College year: " + collegeYear);
        System.out.println("Favorite superhero: " + favoriteSuperhero);
        System.out.println("Favorite villain: " + favoriteVillain);
    }


}
public class MCUQuiz {  // this class asks the user questions and calls back the score and user class to display information
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("What is your name? ");
        String name = input.nextLine();


        System.out.print("How old are you? ");
        Integer age = input.nextInt();
        input.nextLine();


        System.out.print("What is today's date? ");
        String date = input.nextLine();


        System.out.print("What college year are you in (Freshman, Sophomore, Junior, Senior)? ");
        String year = input.nextLine();


        System.out.print("Who is your favorite superhero? ");
        String hero = input.nextLine();


        System.out.print("Who is your favorite villain? ");
        String villain = input.nextLine();


        System.out.println("=====================================");
        System.out.println("  WELCOME TO THE MCU QUIZ!  ");
        System.out.println("=====================================");
        System.out.println("This test will show if you're a REAL Marvel fan that's ready for Doomsday.");
        System.out.println("There are 8 questions (10 points each). Good luck!");

        double currentScore = 0;
        String[] questions;
        String[][] options;
        char[] answers;
        char answer;

        questions = new String[]{
                "1. What is Dr. Doom’s real name?\n",
                "2. Who has Doom collected to join his team?\n",
                "3. In 'Avengers: Endgame', what year do Tony and Steve travel to to get the Tesseract?\n",
                "4. Who surpasses Doom in power?\n",
                "5. Who was one of the main reasons to ruin the timeline that brought us Doomsday?\n",
                "6. Which 2025 film included a brief appearance by Doom?\n",
                "7. In the comics, which country does Doctor Doom rule?\n",
                "8. Which Spider-Man might make an appearance in Doomsday?\n",


        };

        options = new String[][]{
                {"A. George", "B. Richard", "C. Victor", "D. Clinton"},
                {"A. Iron man, ultron, Bruce Banner, Ant man", "B. Bruce Banner, Scarlet Witch, Dr. Strange, and Wong", "C. Black Widow, Gamoura, Spider-Man, Hawkeye", "D. Captain America, Loki, Thor, and Nebula"},
                {"A. 1945", "B. 1970", "C. 2012", "D. 1984"},
                {"A. Galactus", "B.Thanos", "C. Ultron", "D. Magneto"},
                {"A. Dr. Strange", "B. Spider-Man", "C. Loki", "D. Steve Rodgers"},
                {"A. Thunderbolts", "B. Captain America: Brave New World", "C. Ironheart", "D. The Fantastic Four: First Steps"},
                {"A. Sokovia", "B. Latveria", "C. Wakanda", "D. Genosha"},
                {"A. Tom Holland", "B. Tobey Maguire", "C.Andrew Garfield", "D. Nicholas Hammond"},
                };


        answers = new char[]{
                'C',
                'B',
                'B',
                'A',
                'D',
                'D',
                'B',
                'B',

        };


        for (int i = 0; i < questions.length; i++) {
            System.out.println(questions[i]);


            for (String option : options[i]) {
                System.out.println(option);
            }


            System.out.print("Enter your answer: ");
            answer = input.next().charAt(0);


            if (answer == answers[i]) {
                currentScore += 10;
            }


        }

        Score userScore = new Score(currentScore);
        User player = new User(userScore, name, age, date, year, hero, villain);
        player.showUser();
        player.getScore().checkScore(player.getName());

        input.close();



    }
}



