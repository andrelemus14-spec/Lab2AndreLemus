/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labo_2_al;

import java.util.ArrayList;
/**
 *
 * @author PC
 */
public class UserBase {
    
    public static ArrayList<Users> UserList = new ArrayList<>();
    
    static {
        UserList.add(new Users("Admin","Juanito123",true));
        UserList.add(new Users("Andre","123456*Juan",true));
        UserList.add(new Users("Alis", "123456*Alis",true));
    }

public static boolean updatePassword(String UserSearch, String NewPass){
    for(Users u : UserList){
        if(u.getUsername().equalsIgnoreCase(UserSearch)){
        u.setPassword(NewPass);
        return true;
            }
        }
    return false;
    }    

public static void SaveFiles(){
    
    }

}


