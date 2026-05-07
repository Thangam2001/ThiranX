package service;

import exception.RegistrationException;
import model.Employee;
import repository.RegisterRepository;
import util.PasswordUtil;

public class RegisterService {
    private final RegisterRepository registerRepository;

    public RegisterService(RegisterRepository registerRepository) {
        this.registerRepository = registerRepository;
    }

    public void isValidRegistration(Employee employee) throws RegistrationException {
        if(employee.getName()==null || employee.getName().trim().isEmpty()){
            throw new RegistrationException("Name is Required");
        }
        if(employee.getEmail()==null || !employee.getEmail().matches("[a-zA-Z0-9+_.-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")){
            throw new RegistrationException("Invalid email format!");
        }
        if(employee.getPassword()==null || employee.getPassword().length()<8){
            throw new RegistrationException("Password must be 8 characters!");
        }
        if(employee.getMobileNo().matches("[6-9][0-9]{10}")){
            throw new RegistrationException("Invalid Mobile Number format!");
        }
        if(!Character.isUpperCase(employee.getPassword().charAt(0))){
            throw new RegistrationException("First letter of password must be uppercase!");
        }
        if(registerRepository.existsByEmail(employee.getEmail())){
            throw new RegistrationException("Email is already registered!");
        }
    }

    public boolean processRegistration (Employee employee) {
        String hashedPassword = PasswordUtil.hashPassword(employee.getPassword());
        employee.setPassword(hashedPassword);
        return registerRepository.saveEmployee(employee);
    }
}
