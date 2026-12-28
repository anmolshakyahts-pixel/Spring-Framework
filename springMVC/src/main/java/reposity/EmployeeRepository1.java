package reposity;


import org.springframework.data.repository.CrudRepository;
import entits.Employee;

public interface EmployeeRepository1 extends CrudRepository<Employee,Long>{
	public Iterable<Employee> getByName(String name);

}
