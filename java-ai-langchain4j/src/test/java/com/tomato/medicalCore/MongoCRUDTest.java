package com.tomato.medicalCore;

import com.tomato.medicalCore.bean.ChatMessages;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.mongodb.core.MongoTemplate;

@SpringBootTest
public class MongoCRUDTest {
    @Autowired
    private MongoTemplate mongoTemplate;

    @Test
    public void testInsert() {
    }

}



