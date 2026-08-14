package org.techhub.Model;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class UserModel {
       private int userId;
       private String name;
       private String email;
       private String contact;
       private String role;
       private String Password;
       private boolean satatus;
}
