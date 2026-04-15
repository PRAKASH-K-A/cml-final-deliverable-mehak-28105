import { Component, OnInit } from '@angular/core';
import { WebsocketService } from '../websocket.service';

@Component({
  selector: 'app-trade-ticker',
  template: `
    <h2>Trade Ticker</h2>
    <ul>
      <li *ngFor="let trade of trades">
        Trade ExecID={{trade.execId}} | Order={{trade.orderId}} | Qty={{trade.qty}} | Price={{trade.price}}
      </li>
    </ul>
  `
})
export class AngularTradeTicker implements OnInit {
  trades: any[] = [];

  constructor(private wsService: WebsocketService) {}

  ngOnInit(): void {
    this.wsService.getMessages().subscribe({
      next: (msg) => {
        if (msg.type === 'TRADE') {
          console.log('Trade received:', msg);
          this.trades.push(msg);
        }
      },
      error: (err) => console.error('WebSocket error:', err)
    });
  }
}
