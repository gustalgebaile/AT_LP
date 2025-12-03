package Exe4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class User {
    // 1. Campos privados (Encapsulamento)
    private String name;
    private String email;

    // 2. Uso de Generics (List<Address>) em vez de raw types
    private List<Address> addresses;

    public User(String name, String email) {
        this.name = name;
        this.email = email;
        // Inicializa a lista para evitar NullPointerException
        this.addresses = new ArrayList<>();
    }

    // 3. Metodo controlado para adicionar endereços
    public void addAddress(Address newAddress) {
        if (newAddress == null) {
            throw new IllegalArgumentException("O endereço não pode ser nulo.");
        }
        // Aqui poderíamos ter regras de negócio, ex: limite de 3 endereços
        this.addresses.add(newAddress);
    }

    // 4. Proteção da Lista: Retorna uma visão imutável
    public List<Address> getAddresses() {
        // Impede que classes externas façam user.getAddresses().clear()
        return Collections.unmodifiableList(this.addresses);
    }

    // Getters e Setters padrões para campos simples
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
}
