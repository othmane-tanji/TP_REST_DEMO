package org.sid.rest_tp.service;

import com.sun.source.doctree.IndexTree;
import org.sid.rest_tp.model.User;
import org.springframework.http.server.DelegatingServerHttpResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class UserService {
    private List<User> userList;
    public UserService(){
        userList = new ArrayList<>();
        User user1 =new User(1,"othmane","othmane@gmail.com");
        User user2 =new User(2,"tanji","tanji@gmail.com");
        userList.add(user1);
        userList.add(user2);

    }
    public User getUser(int id){
        for(User user:userList){
            if(id==user.getId()){
                return user;
            }

        }
        return null;
    }

    public void suppUser (Integer id){
        for(User user:userList){
            if(id==user.getId()){
                userList.remove(user);
            }
        }
    }

    public List<User> getUserList() {
        return userList;
    }

    public String updateUser(int id ,User user){
        int i = 0;
        for(User usr:userList){
            if(usr.getId() == id){
                userList.set(i,user);
                return String.format("l'utilisateur a ete bien modifié",id);

            }
            else
                i++;
        }
        return String.format("user dont exist",id);
    }

    public String addUser(User user){
        userList.add(user);
        return String.format("user added succesfully",user.getId());
    }
}
