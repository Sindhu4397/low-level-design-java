public class EmployeeDAOImpl implements EmployeeDAO{
    @Override
    public void create(String client, EmployeeDo obj) throws Exception {
        //creates a new row
        System.out.println("Created a new row in the employee table");
    }

    @Override
    public void delete(String client, int employeeId) throws Exception {
        //Delete a row
        System.out.println("Deleted row with employeeId:" + employeeId);

    }

    @Override
    public EmployeeDo get(String client, int employeeId) throws Exception {

        //Fetch row
        System.out.println("Fetching data from the DB");
        return new EmployeeDo();
    }
}
