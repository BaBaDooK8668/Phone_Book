import java.util.Scanner;

import services.ContactService;

public class PhoneBookApplication {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		boolean isRunning = true;
		
		ContactService contactService = new ContactService();
		
		while(isRunning /* == true */ )
		{
			System.out.println("RUBRICA TELEFONICA");
			System.out.println("1) Aggiungi contatto");
			System.out.println("2) Visualizza rubrica");
			System.out.println("3) Cerca contatto");
			System.out.println("4) Esci");
			System.out.println("5) Num. Contatti:");
			System.out.println("Seleziona:");
			
			String choose = scanner.nextLine();
			
			if(choose.equals("1")) {
				// System.out.println("TODO: aggiungere contatto");
				System.out.println("Inserisci nome contatto: ");
				String firstName = scanner.nextLine();
				
				System.out.println("Inserisci cognome contatto: ");
				String lastName = scanner.nextLine();
				
				System.out.println("Inserisci numero contatto: ");
				String phone = scanner.nextLine();
				
				contactService.insertContact(firstName, lastName, phone);
			}
			
			else if(choose.equals("2")) {
				System.out.println("TODO: visualizza rubrica");
				contactService.printContactList();
			}
			
			else if(choose.equals("3")) {
				System.out.println("Quale contatto vuoi cercare?: ");
				String name = scanner.nextLine();
				contactService.serchContacts(name);
			}
			
			else if(choose.equals("4")) {
				isRunning = false;
			}
			else if(choose.equals("5")) {
				System.out.println("Il totale dei contatti è: ");
				contactService.contactslenght();
			}
			
			else {
				System.out.println("Scegli un numero valido");
			}
		}
		
		System.out.println("Programma terminato");
		System.exit(0);
		
		scanner.close();
	}

}
