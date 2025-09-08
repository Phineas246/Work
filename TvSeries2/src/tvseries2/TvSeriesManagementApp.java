
package tvseries2;
// import scanner
import java.util.Scanner;


public class TvSeriesManagementApp {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
               StartUp();
    }

    public static void StartUp() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("LATEST SERIES - 2025");
        System.out.println("**************************************************");
        System.out.println("Enter (1) to launch menu or any other key to exit");
        String option = scanner.nextLine();
        
        //if statement that allows the user to press on 1 to launch the menu
        if (option.equals("1")) {
            Menu();
        } else {
            System.out.println("Exiting the application");
            System.exit(0);
        }
    }

    public static void Menu() {
        Scanner scanner = new Scanner(System.in);
        Series details = new Series();
        int menuOption = 0;
         //loop for munu
        do {
            System.out.println("Please select one of the following menu items: ");
            System.out.println("(1) Capture a new series");
            System.out.println("(2) Search for a series");
            System.out.println("(3) Update series age restriction");
            System.out.println("(4) Delete a series");
            System.out.println("(5) Print series report - 2025");
            System.out.println("(6) Exit Application");
            
            // message that allows the user to enter a option
            System.out.print("Enter your option: ");
            menuOption = scanner.nextInt();
            scanner.nextLine();

            // switch for menu
            switch (menuOption) {
               // case 1 to capture a series
                case 1:
                    details.CaptureSeries();
                    break;
                //case 2 to search
                case 2:
                    details.SearchSeries();
                    break;
               //case 3 to update
                case 3:
                    details.UpdateSeries();
                    break;
               //case 4 to delete
                case 4:
                    details.DeleteSeries();
                    break;
                //case 5 to show a series report
                case 5:
                    details.SeriesReport();
                    break;
                // case 6 to exit the application
                case 6:
                    details.ExitSeriesApplication();
                    break;
                default:
                    System.out.println("Invalid option, try again ");
            }
            if (menuOption != 6) {
                StartUp();
            }

        } while (menuOption != 6);
    }
}
    
    

