package co.egen.somch.opd;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
@ComponentScan(basePackages = {"co.egen.somch.common"})
@EnableAspectJAutoProxy
public class LoadComponent {
}
