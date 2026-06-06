export class AddressEntry {
  public id?: string | null;
  public firstName: string;
  public lastName: string;
  public phone?: string | null;
  public email?: string | null;
  public notes?: string | null;
  constructor(
    firstName: string,
    lastName: string,
    phone?: string | null,
    email?: string | null,
    notes?: string | null
  ) {
    this.id = null;
    this.firstName = firstName;
    this.lastName = lastName;
    this.phone = phone;
    this.email = email;
    this.notes = notes;
  }
  toObject() {
    return {
      id: this.id || null,
      firstName: this.firstName,
      lastName: this.lastName,
      phone: this.phone || null,
      email: this.email || null,
      notes: this.notes || null,
    };
  }
}
