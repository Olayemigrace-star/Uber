package ng.RideHailingApp.data.models;
import lombok.Data;

@Data
public class Rider {

        private String userName;
        private String fullName;
        private String id;
        private int contact;
        private String password;
        private boolean isLoggedIn;

    }
