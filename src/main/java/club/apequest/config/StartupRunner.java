package club.apequest.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import club.apequest.services.PoolInfoService;

@Component
public class StartupRunner implements CommandLineRunner {

    private final PoolInfoService poolInfoService;

    @Autowired
    public StartupRunner(PoolInfoService poolInfoService) {
        this.poolInfoService = poolInfoService;
    }

    @Override
    public void run(String... args) throws Exception {
        poolInfoService.fetchConnectionPoolStats();
    }
}