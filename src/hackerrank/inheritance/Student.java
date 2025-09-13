package hackerrank.inheritance;

public class Student extends Person{
    private int[] testScores;
    Student(String firstName, String lastName, int idNumber, int[] testscores){
        this.firstName = firstName;
        this.lastName = lastName;
        this.idNumber = idNumber;
        this.testScores = testscores;

    }

    public char calculate() {
        int sum = 0;
        for (int score : testScores) {
            sum += score;

            int avg = sum / testScores.length;


            if (avg >= 90) {
                System.out.println('O');
            } else if (avg >= 80) {
                System.out.println('E');
            } else if (avg >= 70) {
                System.out.println('A');
            } else if (avg >= 55) {
                System.out.println('P');
            } else if (avg >= 40) {
                System.out.println('D');
            } else {
                System.out.println('T');            }
        }
        return 0;
    }
}
