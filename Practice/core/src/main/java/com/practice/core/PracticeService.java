package com.practice.core;

import org.osgi.service.component.annotations.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
@Component(service = PracticeService.class, immediate = true)
public class PracticeService {

    private static final Logger LOG = LoggerFactory.getLogger(PracticeService.class);

    // Example method (adapted from your main logic)
    public void execute() {
        LOG.info("Hello and welcome!");
        for (int i = 1; i <= 5; i++) {
            LOG.info("i = {}", i);
        }
    }
}
