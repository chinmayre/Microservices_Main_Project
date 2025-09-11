package com.cybage.demo.CBT.config;

import com.cybage.demo.CBT.entities.SpringBatchUserModel;
import org.springframework.batch.item.ItemProcessor;

public class SpringBatchUserProcessor implements ItemProcessor<SpringBatchUserModel, SpringBatchUserModel> {
    @Override
    public SpringBatchUserModel process(SpringBatchUserModel item) throws Exception {

//        HERE WE CAN PROCESS THE DOCUMENT AND MODIFY IT AS WE WANT
//        WE CAN ALSO ALTER THE DATA HERE AND EVEN ADD/UPDATE ANY NEW PROPERTY WHICH MAY NOT EXIST IN THE CSV FILE


        item.setFirstName(item.getFirstName().toUpperCase());
        item.setLastName(item.getLastName().toUpperCase());

        return item;
    }
}
