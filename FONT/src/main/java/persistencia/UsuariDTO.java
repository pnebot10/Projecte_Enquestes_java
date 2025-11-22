package persistencia;

import domini.Pair;

import java.util.ArrayList;

public class UsuariDTO {
    private String username;
    private String password;

    private ArrayList<Integer> plantilles;

    public UsuariDTO() {}

    public UsuariDTO(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public UsuariDTO(String username, String password, ArrayList<Integer> plantilles) {
        this.username = username;
        this.password = password;
        this.plantilles = plantilles;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public ArrayList<Integer> getPlantilles() {
        return plantilles;
    }

    public void setPlantilles(ArrayList<Integer> plantilles) {
        this.plantilles = plantilles;
    }
}
