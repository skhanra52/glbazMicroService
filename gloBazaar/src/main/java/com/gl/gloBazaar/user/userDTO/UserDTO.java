package com.gl.gloBazaar.user.userDTO;

import java.util.List;

public class UserDTO {

    private Long id;
    private String userName;
    private String email;


    public Long getId() {
        return id;
    }

    // only expose product IDs (not whole objects)
    private List<Long> productIds;

    public void setId(Long id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Long> getProductIds() {
        return productIds;
    }

    public void setProductIds(List<Long> productIds) {
        this.productIds = productIds;
    }
}
