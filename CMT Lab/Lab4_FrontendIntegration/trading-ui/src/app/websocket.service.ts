import { Injectable } from '@angular/core';
import { webSocket } from 'rxjs/webSocket';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class WebsocketService {
  private socket = webSocket('ws://localhost:8080/orders'); // Backend WebSocket endpoint

  getMessages(): Observable<any> {
    return this.socket.asObservable();
  }

  sendMessage(msg: any) {
    this.socket.next(msg);
  }
}
