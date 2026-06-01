package metier;

import dao.ContactDAO;
import entities.Contact;

import java.util.List;
import java.util.stream.Collectors;

public class ContactService {

    private ContactDAO dao = new ContactDAO();

    public void ajouterContact(Contact c) {
        dao.add(c);
    }

    public List<Contact> getTousLesContacts() {
        return dao.getAll();
    }

    public List<Contact> rechercherParNom(String nom) {
        String recherche = nom.toLowerCase();
        return dao.getAll()
                  .stream()
                  .filter(c -> c.getNom().toLowerCase().contains(recherche))
                  .collect(Collectors.toList());
    }


    public long compterContacts() {
        return dao.getAll().stream().count();
    }

    public void updateContact(Contact c) {
        dao.update(c);
    }

    public void deleteContact(Contact c) {
        dao.delete(c);
    }
}
