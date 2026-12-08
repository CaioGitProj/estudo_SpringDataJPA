package br.com.caiogit.datajpa.libraryapi.service;

import br.com.caiogit.datajpa.libraryapi.model.Client;
import br.com.caiogit.datajpa.libraryapi.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ClientService
{
    private final ClientRepository clientRepository;

    public Client salvar(Client client)
    {
        return clientRepository.save(client);
    }


    public Client obterPorClientId(String clientId)
    {
        return clientRepository.findByClientId(clientId);
    }
}
