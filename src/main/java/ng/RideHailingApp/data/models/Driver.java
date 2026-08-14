package ng.RideHailingApp.data.models;
import lombok.Data;

@Data
public class Driver {
        private String userName;
        private String fullName;
        private String id;
        private long contact;
        private String password;
        private String vehicleBrand;
        private String paymentMethod;
        private boolean isLoggedIn;
    }

