import java.sql.*;
import java.util.ArrayList;

class DbConnection
{

    private Connection connection;
    String url = "jdbc:mysql://localhost:3306/cashbook_app";
    String username = "root";
    String password = "12345";

    public DbConnection()
    {
        try
        {
            connection = DriverManager.getConnection(url, username, password);
        }

        catch (SQLException e)
        {
            e.printStackTrace();
        }
    }

    public void insertCostumer (Costumer costumer)
    {
        String query = "INSERT INTO costumers (cId, cName, cCredit, cDebit, cBalance) VALUES (?,?,?,?,?)" ;

        try
        {
            PreparedStatement pStatement = connection.prepareStatement(query);

            pStatement.setInt(1, costumer.id);
            pStatement.setString(2, costumer.name);
            pStatement.setDouble(3, costumer.getCredit());
            pStatement.setDouble(4, costumer.getDebit());
            pStatement.setDouble(5, costumer.getBalance());

            pStatement.executeUpdate();
        }

        catch (SQLException e)
        {
            e.printStackTrace();
        }
    }

    public void deleteCostumer (int id)
    {
        String query = "DELETE FROM costumers WHERE cId = ?";

        try
        {
            PreparedStatement pStatement = connection.prepareStatement(query);

            pStatement.setInt(1, id);

            pStatement.executeUpdate();

        }

        catch (SQLException e)
        {
            e.printStackTrace();
        }
    }

    public void updateCostumerId (int newId, int prevId)
    {
        String query = "UPDATE costumers SET cId = ? WHERE cId = ?";

        try
        {
            PreparedStatement pStatement = connection.prepareStatement(query);

            pStatement.setInt(1, newId);
            pStatement.setInt(2, prevId);

            pStatement.executeUpdate();
        }

        catch (SQLException e)
        {
            e.printStackTrace();
        }
    }

    public void readCostumer (ArrayList<Costumer> costumerArray)
    {
        String query = "SELECT * FROM costumers";

        try
        {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);

            while (resultSet.next())
            {
                    
                int id = resultSet.getInt("cId");
                String name = resultSet.getString("cName");
                double credit = resultSet.getDouble("cCredit");
                double debit = resultSet.getDouble("cDebit");
                double balance = resultSet.getDouble("cBalance");

                costumerArray.add(new Costumer(id, name, credit, debit, balance));
            }    
        }

        catch (SQLException e)
        {
            e.printStackTrace();
        }
    }

    public void createTransactionTable(String tableName)
    {
        tableName = tableName.replace("\\s", "").toLowerCase();
            
        String query = "CREATE TABLE `"+tableName+"` (tId int, tDate varchar(15), tName varchar(20), tCredit double, tDebit double, tBalance double)";

        try
        {
            Statement statement = connection.createStatement();
            statement.executeUpdate(query);
        }

        catch (SQLException e)
        {
            e.printStackTrace();
        }
    }

    public void deleteTable (String tableName)
    {
        tableName = tableName.replace("\\s", "").toLowerCase();
    
        String query = "DROP TABLE IF EXISTS `"+tableName+"`"; 

        try
        {
            Statement statement = connection.createStatement();
            statement.executeUpdate(query);
        }

        catch (SQLException e)
        {
            e.printStackTrace();
        }
    }

    public void insertTransaction(String tableName, int id, Transaction transaction)
    {
        String query = "INSERT INTO `"+tableName+"` (tId, tDate, tName, tCredit, tDebit, tBalance) VALUES (?,?,?,?,?,?)";

        try
        {
            PreparedStatement pStatement = connection.prepareStatement(query);

            pStatement.setInt(1, id);
            pStatement.setString(2, transaction.date);
            pStatement.setString(3, transaction.details);
            pStatement.setDouble(4, transaction.getCredit());
            pStatement.setDouble(5, transaction.getDebit());
            pStatement.setDouble(6, transaction.getBalance());

            pStatement.executeUpdate();
        }

        catch (SQLException e)
        {
            e.printStackTrace();
        }
    }

    public void updateCostumerSummary (Costumer costumer)
    {
        String query = "UPDATE costumers SET cCredit = ?, cDebit = ?, cBalance = ? WHERE cId = ?";

        try
        {
            PreparedStatement pStatement = connection.prepareStatement(query);
            
            pStatement.setDouble(1, costumer.getCredit());
            pStatement.setDouble(2, costumer.getDebit());
            pStatement.setDouble(3, costumer.getBalance());
            pStatement.setInt(4, costumer.id);

            pStatement.executeUpdate();
        }

        catch (SQLException e)
        {
            e.printStackTrace();
        }
    }

    public void readTransaction(String tableName, ArrayList<Transaction> transactionArray)
    {
        String query = "SELECT * FROM `"+tableName+"`";

        try
        {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);

            while(resultSet.next())
            {
                String date = resultSet.getString("tDate");
                String details = resultSet.getString("tName");
                double credit = resultSet.getDouble("tCredit");
                double debit = resultSet.getDouble("tDebit");
                double balance = resultSet.getDouble("tBalance");

                transactionArray.add(new Transaction(date, details, credit, debit, balance));
            }
        }

        catch (SQLException e)
        {
            e.printStackTrace(); 
        }
    }
}