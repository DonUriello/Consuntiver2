package it.donuriello.consuntiver2.web;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controller delle pagine principali dell'applicazione.
 */
@Controller
public class HomeController {

    /** Pagina pubblica di benvenuto. */
    @GetMapping("/")
    public String index() {
        return "index";
    }

    /** Pagina di login personalizzata. */
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    /** Area riservata, accessibile solo dopo l'autenticazione. */
    @GetMapping("/home")
    public String home(Authentication authentication, Model model) {
        model.addAttribute("username", authentication.getName());
        return "home";
    }

}
