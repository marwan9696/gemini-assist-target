import java.util.List;

public class UserService {
    // Bug: throws NullPointerException when input is null or empty
    public List<String> getUsers(List<String> input) {
        return input.subList(0, input.size());
    }
}
