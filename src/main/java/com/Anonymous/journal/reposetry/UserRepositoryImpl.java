package com.Anonymous.journal.reposetry;

import com.Anonymous.journal.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import java.util.List;

// So now interaction with mongoDB by criteria instead of Repository
public class UserRepositoryImpl {

    @Autowired
    private MongoTemplate mongoTemplate;

    public List<User> getUserForSA(){
        Query query = new Query();
        query.addCriteria(Criteria.where("userName").is("Bhavya"));
        List<User> users = mongoTemplate.find(query, User.class);
        return users;
    }
}
