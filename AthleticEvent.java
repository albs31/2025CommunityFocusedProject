public class AthleticEvent   // Add your class name here!
{

    // 1. write 3 instance variables for class: private type variableName; 
    private String sport;
    private String date;
    private String location;
    private String teamName;

    // 2. Add a constructor with 3 parameters to set all of the instance variables to the given parameters.
    public AthleticEvent (String sportIn, String dateIn, String locationIn, String teamNameIn){
        sport = sportIn;
        date = dateIn;
        location = locationIn;
        teamName = teamNameIn;
    }

     // 2. Add a constructor with 3 parameters to set all of the instance variables to the given parameters.
    public AthleticEvent (String sportIn, String dateIn, String locationIn){
        sport = sportIn;
        date = dateIn;
        location = locationIn;
    }

    // 3. Write a print() method that uses System.out.println to print out all the instance variables.
    public void print (){
        System.out.println("Sport=" + sport);
        System.out.println("Date=" + date);
        System.out.println("Location=" + location);
        System.out.println("TeamName=" + teamName);
    }

    // 4. Create accessor (get) methods for each of the instance variables.
    public String getSport(){
        return sport;
    }
     public String getDate(){
        return date;
    }
     public String getLocation(){
        return location;
    }
     public String getTeamName(){
        return teamName;
    }

    // 5. Create mutator (set) methods for each of the instance variables.
     public void setSport(String sportIn){
         sport=sportIn;
    }
     public void setDate(String dateIn){
        date=dateIn;
    }
     public void setLocation(String locationIn){
        location=locationIn;
    }
     public void setTeamName(String teamNameIn){
        teamName=teamNameIn;
    }

    // 6. Create a toString() method that returns all the information in the instance variables.
    public String toString() {
        return "Sport[name=" + sport + ", date=" + date + ", location=" + location + ", teamName=" + teamName + "]";
    }

    // 7. Write an additional method for your class that takes a parameter.
    // For example, there could be a print method with arguments that indicate how you want to print out
    // the information, e.g. print(format) could print the data according to an argument that is "plain"
    // or "table" where the data is printed in a table drawn with dashes and lines (|).
    public void print (String format){
        if(format.equals("plain")){
          toString();
        } 
        if(format.equals("table")){
        System.out.println("===================================================");
        System.out.println("===================================================");
        System.out.println("||Sport= " + sport);
        System.out.println("===================================================");
        System.out.println("||Date= " + date);
        System.out.println("===================================================");
        System.out.println("||Location= " + location);
        System.out.println("===================================================");
        System.out.println("||TeamName= " + teamName);
        System.out.println("===================================================");
        System.out.println("===================================================");
        }
    }    


    // 8. Write a main method that constructs at least 2 objects of your class
    // using the constructor and then calls all of the methods that you created above to test them.
    public static void main(String[] args)
    {
       // Construct 2 objects of your class using the constructor with different values
        AthleticEvent e1 = new AthleticEvent("Golf", "12.12.2005", "RBHS", "RBHS");
        AthleticEvent e2 = new AthleticEvent("Badminton", "12.19.2005", "DelNorte", "RBHS");

        // call all of the objects methods to test them
        // Test print method
        e1.print();
        e2.print();

        // Test accessor (get) methods
        System.out.println(e1.getTeamName());
        System.out.println(e2.getSport());

        // Test mutator (set) methods
        e1.setLocation("BlackMountain");
        System.out.println("Updated location: " + e1.getLocation());

        // Test toString()
        System.out.println(e1.toString());
        System.out.println(e2.toString());

        // Test extra method
        e1.print("table");
        e2.print("plain");
    }
}
