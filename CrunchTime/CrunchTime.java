import java.util.Scanner;
import java.util.Vector;
public static void main(String[] args) {
    Vector<double[]> StudyImportance = new Vector<>(); //Vector used for scalability purposes.
    System.out.println("Welcome to the CrunchTime Final Program!");
    Scanner scan = new Scanner(System.in);
    System.out.println("Please enter how much time you want to dedicate to studying (in hours).");
    double studyHours = scan.nextDouble();
    System.out.println("Please enter your class' number.");
    int classNumber = scan.nextInt();
    System.out.println("Please enter how important the final is (1-5).");
    int finalImportance = scan.nextInt();
    System.out.println("Please enter how prepared you think you are (1-5).");
    int preparedness = scan.nextInt();
    System.out.println("Enter how long you think it will take to study for this class (in hours).");
    double studyTime = scan.nextDouble();
    double[] classList = new double[5]; // doubles used in order to recommend fractional amounts of time.
    classList[0] = classNumber;
    classList[1] = finalImportance;
    classList[2] = preparedness;
    classList[3] = studyTime;
    classList[4] = finalImportance/preparedness; //Importance to preparedness ratio, useful for the algorithm.
    StudyImportance.add(classList);
    int input = 1;
    while (input != 0) { //process repeats until the user ends it.
        System.out.println("Would you like to add another class? (1 for yes, 0 for no)");
        input = scan.nextInt();
        if (input == 1) {
            System.out.println("Please enter your class' number.");
            classNumber = scan.nextInt();
            System.out.println("Please enter how important the final is (1-5).");
            finalImportance = scan.nextInt();
            System.out.println("Please enter how prepared you think you are (1-5).");
            preparedness = scan.nextInt();
            System.out.println("Enter how long you think it will take to study for this class (in hours).");
            studyTime = scan.nextDouble();
            classList = new double[5];
            classList[0] = classNumber;
            classList[1] = finalImportance;
            classList[2] = preparedness;
            classList[3] = studyTime;
            classList[4] = finalImportance/preparedness;
            StudyImportance.add(classList);
        }
    }
double[] classHolder = new double[5];
double [] greatestClass = new double[5];
int indexFlag = 0;
for(int i = 0; i < StudyImportance.size(); i++) {//Sorting process in order for the class info to be organized for the algorithm.
    greatestClass[4] = 0;
    for(int j = i; j < StudyImportance.size(); j++){
        if (greatestClass[4] < StudyImportance.get(j)[4]){
            greatestClass = StudyImportance.get(j);
            indexFlag = j;
        }
    }
    classHolder = StudyImportance.get(i);
    StudyImportance.set(i,greatestClass);
    StudyImportance.set(indexFlag, classHolder);

}
for(int i = 0; i < StudyImportance.size(); i++){ //attempts to iterate through all the classes.
        if(StudyImportance.get(i)[3] >= studyHours){// checks if the class's recommended time is more than or equal to the alloted time.
        //recommends all of the alloted time to studying, and ends the program.
            System.out.print("Recommended that you spend approximately ");
            System.out.print(studyHours);
            System.out.print(" hours studying for ");
            System.out.print((int)StudyImportance.get(i)[0]);
            System.out.println(".");
            studyHours = 0;
            System.out.println("That is all of the alloted time you have given. If you believe this is not enough");
            System.out.println("feel free to adjust the times as needed, or increase your alloted time.");
            break;
        }
        System.out.print("Recommended that you spend approximately ");
        System.out.print(0.9 * StudyImportance.get(i)[3]);// recommends studying around 90% of time to account for
        //other factors not considered like rough estimates of study time that may be too much or too little.
        System.out.print("hours studying for ");
        System.out.print((int)StudyImportance.get(i)[0]);
        System.out.println(".");
        studyHours -= (0.9 * StudyImportance.get(i)[3]); // removes the recommended time from the alloted time to ensure it doesn't overflow.
    }
}
