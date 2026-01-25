public class Product
{
    private final String ID;
    private String name;
    private String description;
    private double cost;

    public Product(String ID, String name, String description, double cost)
    {
        this.ID = ID;
        this.name = name;
        this.description = description;
        this.cost = cost;
    }

    public String getID()
    {
        return ID;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public String getDescription()
    {
        return description;
    }

    public void setDescription(String description)
    {
        this.description = description;
    }

    public double getCost()
    {
        return cost;
    }

    public void setCost(double cost)
    {
        this.cost = cost;
    }

    @Override
    public String toString()
    {
        return "Product{" +
                "ID='" + ID + '\'' +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", cost=" + cost +
                '}';
    }

    @Override
    public boolean equals(Object obj)
    {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Product other = (Product) obj;
        return ID.equals(other.ID);
    }

    public String toCSVDataString(){
        return ID + "," + name + "," + description + "," + cost;
    }

    public String toCSV()
    {
        return name + "," + description + "," + ID + "," + cost;
    }

    public String toJSONDataString()
    {
        return "{" +
                "\"ID\":\"" + ID + "\"," +
                "\"name\":\"" + name + "\"," +
                "\"description\":\"" + description + "\"," +
                "\"cost\":" + cost +
                "}";
    }

    public String toXMLDataString()
    {
        return "<Product>" +
                "<ID>" + ID + "</ID>" +
                "<Name>" + name + "</Name>" +
                "<Description>" + description + "</Description>" +
                "<Cost>" + cost + "</Cost>" +
                "</Product>";
    }
}
