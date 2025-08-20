package aprender.dev.cfa.CursoDeNinjas;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class Controller {
 @GetMapping("/")
 public String BoasVindas() {
	 return "Olá";
 }
}
