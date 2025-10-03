package pt.andre.uphill;

import org.springframework.boot.SpringApplication;

public class TestUphillApplication {

	public static void main(String[] args) {
		SpringApplication.from(UphillApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
