package it.donuriello.consuntiver2.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

/**
 * Configurazione della sicurezza delle pagine dell'applicazione.
 *
 * <p>Definisce quali risorse sono pubbliche e quali richiedono autenticazione,
 * il form di login personalizzato, la gestione del logout e la codifica delle
 * password.</p>
 *
 * <p><strong>Nota:</strong> l'{@link InMemoryUserDetailsManager} qui utilizzato
 * serve solo come base di partenza per lo sviluppo. In produzione va sostituito
 * con un {@link UserDetailsService} collegato al database (es. JPA/JDBC).</p>
 */
@Configuration
public class SecurityConfig {

    /** Percorsi accessibili senza autenticazione. */
    private static final String[] PUBLIC_PATHS = {
            "/",
            "/login",
            "/css/**",
            "/js/**",
            "/images/**",
            "/webjars/**",
            "/favicon.ico",
            "/error"
    };

    /**
     * Catena dei filtri di sicurezza: regola l'accesso alle pagine,
     * il login e il logout.
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(PUBLIC_PATHS).permitAll()
                .requestMatchers("/admin/**").hasRole("ADMIN")
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .defaultSuccessUrl("/home", true)
                .failureUrl("/login?error")
                .permitAll()
            )
            .logout(logout -> logout
                .logoutRequestMatcher(new AntPathRequestMatcher("/logout"))
                .logoutSuccessUrl("/login?logout")
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID")
                .permitAll()
            )
            // Header di sicurezza di default abilitati; disabilitare il frame
            // sameorigin solo se non si usa la console H2 o simili.
            .headers(headers -> headers
                .frameOptions(frame -> frame.sameOrigin())
            );

        return http.build();
    }

    /**
     * Utenti di esempio in memoria. Da rimpiazzare con un
     * {@link UserDetailsService} basato su persistenza reale.
     */
    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
        UserDetails user = User.builder()
                .username("user")
                .password(passwordEncoder.encode("password"))
                .roles("USER")
                .build();

        UserDetails admin = User.builder()
                .username("admin")
                .password(passwordEncoder.encode("admin"))
                .roles("ADMIN", "USER")
                .build();

        return new InMemoryUserDetailsManager(user, admin);
    }

    /**
     * Encoder BCrypt usato per la codifica e la verifica delle password.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

}
