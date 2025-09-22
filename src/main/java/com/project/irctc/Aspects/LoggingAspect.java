package com.project.irctc.Aspects;


import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/*I
Aspect Oriented Programming is used to seperate cross-cutting concerns from the buisness logic
 */
@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);


    @Before("execution(* com.project.irctc.Service.Implementations.TrainServiceImplementation.*(..)")
    public void logBeforeMethod(){

        logger.info("Logging before Method exection");

    }
}
