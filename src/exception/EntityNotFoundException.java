package exception;

public class EntityNotFoundException extends RegistrationException {
    public EntityNotFoundException(String entityName, String id) {
        super(entityName + " with ID '" + id + "' was not found.");
    }
}