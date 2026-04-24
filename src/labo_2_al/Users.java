/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labo_2_al;

/**
 *
 * @author PC
 */
public class Users {
    
    private String Username;
    private String Password;
    private boolean Activo;
    
    public Users(String Username, String Password, boolean Activo){
        this.Username = Username;
        this.Password = Password;
        this.Activo = Activo; 
    }
    
        public String getUsername(){
        return Username;
        }
        
        public String getPassword(){
            return Password;
        }
        
        public boolean isActivo(){
            return Activo;
        }
        
        public void setPassword(String Password){
            this.Password = Password;
        }
        
        public void setActivo(boolean Activo ){
            this.Activo = Activo;   
        }
}
