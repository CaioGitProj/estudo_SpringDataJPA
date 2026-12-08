package br.com.caiogit.datajpa.libraryapi.controller.restController;

import br.com.caiogit.datajpa.libraryapi.model.Client;
import br.com.caiogit.datajpa.libraryapi.service.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
public class ClientController
{
    private final ClientService clientService;


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void salvar(@RequestBody Client client)
    {
        clientService.salvar(client);
    }
}
