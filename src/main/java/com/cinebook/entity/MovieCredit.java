
package com.cinebook.entity;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Embeddable
public class MovieCredit {

    @NotBlank(message = "Person name is required")
    @Size(max = 150)
    private String name;

    @NotBlank(message = "Role is required")
    @Size(max = 100)
    private String role;

    @Size(max = 150)
    private String characterName;

    @Size(max = 1000)
    private String photoUrl;

    public MovieCredit() {
    }

    public MovieCredit(String name, String role,
                       String characterName, String photoUrl) {
        this.name = name;
        this.role = role;
        this.characterName = characterName;
        this.photoUrl = photoUrl;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getCharacterName() {
        return characterName;
    }

    public void setCharacterName(String characterName) {
        this.characterName = characterName;
    }

    public String getPhotoUrl() {
        return photoUrl;
    }

    public void setPhotoUrl(String photoUrl) {
        this.photoUrl = photoUrl;
    }
}
