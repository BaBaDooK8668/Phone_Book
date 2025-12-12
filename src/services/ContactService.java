package services;

import java.util.ArrayList;
import models.Contact;

public class ContactService {

	private ArrayList<Contact> contacts = new ArrayList<Contact>();
	
	public void insertContact(String f, String l, String p)
	{
		System.out.println(f + " " + l + " " + p);
		Contact contact = new Contact(f, l, p);
		
		this.contacts.add(contact);
	}
	
	public void printContactList() {
		for (int i = 0; i < this.contacts.size(); i++)
		{
			/*System.out.println(this.contacts.get(i).getFirstName() + " " 
				+ this.contacts.get(i).getLastName() + " "
				+ this.contacts.get(i).getPhone()); */
			System.out.println(this.contacts.get(i));
		}
	}
	
	public void serchContacts(String search)
	{
		for (int i = 0; i < this.contacts.size(); i++)
		{
			if (this.contacts.get(i).getFirstName().equals(search) || this.contacts.get(i).getLastName().equals(search))
			{
				System.out.println(this.contacts.get(i).getFirstName() + " "
							+ this.contacts.get(i).getLastName() + " "
							+ this.contacts.get(i).getPhone());
			}
		}
	}
	
	public void contactslenght()
	{
		int contactsLenght = this.contacts.size();
		System.out.println(contactsLenght);
		
	}
}
