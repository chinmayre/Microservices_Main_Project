package com.cybage.demo.CBT.config;

import com.cybage.demo.CBT.entities.SpringBatchUserModel;
import com.cybage.demo.CBT.repositories.SpringBatchUserRepository;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.data.RepositoryItemWriter;
import org.springframework.batch.item.database.builder.JdbcBatchItemWriterBuilder;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.LineMapper;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.batch.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.batch.item.file.mapping.DefaultLineMapper;
import org.springframework.batch.item.file.transform.DelimitedLineTokenizer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;

@Configuration
public class SpringBatchConfig {

    @Autowired
    private SpringBatchUserRepository springBatchUserRepository;

    @Autowired
    private JobCompletionNotificationImpl listener;

    @Bean
    public Job job(JobRepository jobRepository, Step steps) {
        return new JobBuilder("importUsers", jobRepository)
                .listener(listener)
                .start(steps)
                .build();
    }

    @Bean
    public Step steps(JobRepository jobRepository, PlatformTransactionManager transactionManager) {
        return new StepBuilder("csv-import-steps", jobRepository)
                .<SpringBatchUserModel, SpringBatchUserModel>chunk(10, transactionManager)
                .reader(reader())
                .processor(processor())
                .writer(writer())
                .build();
    }

    @Bean
    public FlatFileItemReader<SpringBatchUserModel> reader() {
        return new FlatFileItemReaderBuilder<SpringBatchUserModel>()
                .name("userItemReader")
                .resource(new ClassPathResource("people-1000.csv"))
                .linesToSkip(1)
                .lineMapper(lineMapper())
                .targetType(SpringBatchUserModel.class)
                .build();
    }

//    ********************************************************************************************
//    INSTEAD OF USING lineMapper WE CAN ALSO USE delimited PROPERTY IN FlatFileItemReaderBuilder
//    @Bean
//    public FlatFileItemReader<Product> reader() {
//        return new FlatFileItemReaderBuilder<Product>()
//                .name("itemReader")
//                .resource(new ClassPathResource("people-1000.csv"))
//                .delimited()
//                .names("id", "userId", "firstName", "lastName", "gender", "email", "phone", "dateOfBirth", "jobTitle")
//                .targetType(Product.class)
//                .build();
//    }
//    ********************************************************************************************

    private LineMapper<SpringBatchUserModel> lineMapper() {
        DefaultLineMapper<SpringBatchUserModel> lineMapper = new DefaultLineMapper<>();
        DelimitedLineTokenizer lineTokenizer = new DelimitedLineTokenizer();
        lineTokenizer.setDelimiter(",");
        lineTokenizer.setStrict(false);
        lineTokenizer.setNames("id", "userId", "firstName", "lastName", "gender", "email", "phone", "dateOfBirth", "jobTitle");

        BeanWrapperFieldSetMapper<SpringBatchUserModel> fieldSetMapper = new BeanWrapperFieldSetMapper<>();
        fieldSetMapper.setTargetType(SpringBatchUserModel.class);

        lineMapper.setLineTokenizer(lineTokenizer);
        lineMapper.setFieldSetMapper(fieldSetMapper);

        return lineMapper;
    }

    @Bean
    public SpringBatchUserProcessor processor() {
        return new SpringBatchUserProcessor();
    }

    @Bean
    public RepositoryItemWriter<SpringBatchUserModel> writer() {
        RepositoryItemWriter<SpringBatchUserModel> writer = new RepositoryItemWriter<>();
        writer.setRepository(springBatchUserRepository);
        writer.setMethodName("save");
        return writer;
    }

//    **********************************************************************************************************
//    THIS IS A DIFFERENT WAY TO INSERT DATA IN THE DATABASE USING QUERY and JdbcBatchItemWriter
//    **********************************************************************************************************
//    //    writer
//    @Bean
//    public ItemWriter<SpringBatchUserModel> itemWriter(DataSource dataSource) {
//
//        return new JdbcBatchItemWriterBuilder<SpringBatchUserModel>()
//                .sql("insert into products(product_id,title,description,price,discount,discounted_price)values(:productId, :title, :description, :price, :discount, :discountedPrice)")
//                .dataSource(dataSource)
//                .beanMapped()
//                .build();
//
//    }

}
