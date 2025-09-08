
package tvseries2;
//import ArrayList
import java.util.ArrayList;
import java.util.Scanner;


class Series {
    private static ArrayList<SeriesModel> store = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    // method to capture a series
    public void CaptureSeries() {
        System.out.println("CAPTURE A NEW SERIES");
        System.out.println("********************************");

        System.out.print("Enter the series id: ");
        String id = scanner.nextLine();

        System.out.print("Enter the series name: ");
        String name = scanner.nextLine();

        String age;
       // loop for age restriction
        while (true) {
            System.out.print("Enter the series age restriction: ");
            age = scanner.nextLine();
            try {
                int ageNum = Integer.parseInt(age);
                if (ageNum >= 2 && ageNum <= 18) {
                    break;
                } else {
                    System.out.println("You have entered a incorrect series age!!");
                }
            } catch (NumberFormatException e) {
                System.out.println("You have entered a incorrect series age!!");
            }
        }

        System.out.print("Enter the number of episodes for " + name + ": ");
        String episodes = scanner.nextLine();

        store.add(new SeriesModel(id, name, age, episodes));
        System.out.println("Series processed successfully!!!");
    }

    //method for SearchSeries
    public void SearchSeries() {
        System.out.print("Enter the series id to search: ");
        String id = scanner.nextLine();

        SeriesModel found = findSeriesById(id);
        if (found != null) {
            System.out.println("**********************************");
            System.out.println("SERIES ID: " + found.SeriesId);
            System.out.println("SERIES NAME: " + found.SeriesName);
            System.out.println("SERIES AGE RESTRICTION: " + found.SeriesAge);
            System.out.println("SERIES NUMBER OF EPISODES: " + found.SeriesNumberOfEpisodes);
            System.out.println("**********************************");
        } else {
            System.out.println("**********************************");
            System.out.println("Series with Series Id: " + id + " was not found!");
            System.out.println("**********************************");
        }
    }

    // Mehtod for Update series
    public void UpdateSeries() {
        System.out.print("Enter the series id to update: ");
        String id = scanner.nextLine();

        SeriesModel found = findSeriesById(id);
        if (found != null) {
            System.out.print("Enter the series name: ");
            found.SeriesName = scanner.nextLine();

            String age;
            while (true) {
                System.out.print("Enter the age restriction: ");
                age = scanner.nextLine();
                try {
                    int ageNum = Integer.parseInt(age);
                    if (ageNum >= 2 && ageNum <= 18) {
                        found.SeriesAge = age;
                        break;
                    } else {
                        System.out.println("You have entered a incorrect series age!!");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("You have entered a incorrect series age!!");
                }
            }

            System.out.print("Enter the number of episodes: ");
            found.SeriesNumberOfEpisodes = scanner.nextLine();

            System.out.println("Series updated successfully!");
        } else {
            System.out.println("Series not found!");
        }
    }

    //Method for Delete series
    public void DeleteSeries() {
        System.out.print("Enter the series id to delete: ");
        String id = scanner.nextLine();

        SeriesModel found = findSeriesById(id);
        if (found != null) {
            System.out.println("Are you sure you want to delete series " + id + " from the system? Yes (y) to delete.");
            String confirm = scanner.nextLine();
            if (confirm.equalsIgnoreCase("y")) {
                store.remove(found);
                System.out.println("********************************************");
                System.out.println("Series with Series Id: " + id + " Was deleted");
                System.out.println("********************************************");
            }
        } else {
            System.out.println("Series not found!");
        }
    }

    //Method for Print report
    public void SeriesReport() {
        if (store.isEmpty()) {
            System.out.println("No series available.");
        } else {
            int count = 1;
            for (SeriesModel s : store) {
                System.out.println("Series " + count);
                System.out.println("***********************************");
                System.out.println("SERIES ID: " + s.SeriesId);
                System.out.println("SERIES NAME: " + s.SeriesName);
                System.out.println("SERIES AGE RESTRICTION: " + s.SeriesAge);
                System.out.println("NUMBER OF EPISODES: " + s.SeriesNumberOfEpisodes);
                System.out.println("***********************************");
                count++;
            }
        }
    }

    //Method for Exit application
    public void ExitSeriesApplication() {
        System.out.println("Exiting TV Series Application. Goodbye!");
        System.exit(0);
    }

    // Helper method
    private SeriesModel findSeriesById(String id) {
        for (SeriesModel s : store) {
            if (s.SeriesId.equals(id)) {
                return s;
            }
        }
        return null;
    }
}
