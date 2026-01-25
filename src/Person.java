import java.util.Calendar;

public class Person {
    private String IDNum;
    private String firstName;
    private String lastName;
    private String title;
    private int YOB;

    public Person(String IDNum, String firstName, String lastName, String title, int YOB){
        this.IDNum = IDNum;
        this.firstName = firstName;
        this.lastName = lastName;
        this.title = title;
        this.YOB = YOB;
    }

    public String getIDNum() {
        return IDNum;
    }

    public void setIDNum(String IDNum) {
        this.IDNum = IDNum;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getYOB() {
        return YOB;
    }

    public void setYOB(int YOB) {
        this.YOB = YOB;
    }

    @Override
    public String toString(){
        return "Person{"+
                "IDNum=" + IDNum +'\''+
                ", firstName='" + firstName +'\'' +
                ", lastName='" + lastName +'\'' +
                ", title='" + title +'\'' +
                ", YOB='" + YOB +'\'' +
                '}';
    }

    @Override
    public boolean equals(Object obj)
    {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Person other = (Person) obj;
        return IDNum.equals(other.IDNum);
    }

    public String toCSVDataString(){
        return IDNum + "," + firstName + "," + lastName + "," + title + "," + YOB;
    }

    public String fullName()
    {
        return firstName + " " + lastName;
    }

    public String formalName()
    {
        return title + " " + firstName + " " + lastName;
    }

    public int getAge(int year)
    {
        return year - YOB;

    }public int getAge()
    {
        int year = Calendar.getInstance().get(Calendar.YEAR);
        return year - YOB;
    }

    public String toCSV()
    {
        return firstName + "," + lastName + "," + IDNum + "," + title + "," + YOB;
    }

    public String toXMLDataString()
    {
        return "<Person>" +
                "<ID>" + IDNum + "</ID>" +
                "<FirstName>" + firstName + "</FirstName>" +
                "<LastName>" + lastName + "</LastName>" +
                "<Title>" + title + "</Title>" +
                "<YOB>" + YOB + "</YOB>" +
                "</Person>";
    }

    public String toJSONDataString()
    {
        return "{"+
                "\"ID\":\"" + IDNum + "\"," +
                "\"firstName\":\"" + firstName + "\", " +
                "\"lastName\":\"" + lastName + "\", " +
                "\"title\":\"" + title + "\", " +
                "\"YOB\":" + YOB + " }";
    }


}
