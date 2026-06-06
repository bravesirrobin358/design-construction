import { Injectable, inject } from '@angular/core';
import {
  Firestore,
  collection,
  collectionData,
  addDoc,
  doc,
  setDoc,
  deleteDoc,
} from '@angular/fire/firestore';
import { Observable } from 'rxjs';
import { AddressEntry } from '../address-entry';
import { AuthService } from '../../authentication/auth.service';

@Injectable({
  providedIn: 'root',
})
export class AddressDbService {
  private firestore: Firestore = inject(Firestore);
  private authService: AuthService = inject(AuthService);
  getAddresses(): Observable<AddressEntry[]> {
    const addresses = collection(
      this.firestore,
      'abooks',
      this.authService.userid,
      'addresses'
    );
    return collectionData(addresses, { idField: 'id' }) as Observable<
      AddressEntry[]
    >;
  }

  createAddress(address: AddressEntry) {
    const addresses = collection(
      this.firestore,
      'abooks',
      this.authService.userid,
      'addresses'
    );
    delete address.id;
    // @ts-ignore
    address.id = null;
    console.log(address.toObject());
    return addDoc(addresses, address.toObject());
  }

  updateAddress(address: AddressEntry) {
    const addressId = address.id;
    delete address.id;
    const addresses = collection(
      this.firestore,
      'abooks',
      this.authService.userid,
      'addresses'
    );
    const addressRef = doc(addresses, addressId!);
    // @ts-ignore
    return setDoc(addressRef, address);
  }

  deleteAddress(addressId: string): Promise<void> {
    const addresses = collection(
      this.firestore,
      'abooks',
      this.authService.userid,
      'addresses'
    );
    const addressRef = doc(addresses, addressId);
    return deleteDoc(addressRef);
  }
}
