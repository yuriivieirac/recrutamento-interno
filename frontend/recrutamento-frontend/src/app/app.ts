import { Component, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Vaga, VagaService } from './services/vaga';

@Component({
  selector: 'app-root',
  imports: [CommonModule],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App implements OnInit {

  vagas = signal<Vaga[]>([]);

  constructor(private vagaService: VagaService) {}

  ngOnInit(): void {
    this.vagaService.listar().subscribe({
      next: (dados) => {
        console.log('Vagas recebidas:', dados);
        this.vagas.set(dados);
      },
      error: (erro) => {
        console.error('Erro ao buscar vagas:', erro);
      }
    });
  }

  candidatar(vagaId: number): void {
    const usuarioId = 1;

    this.vagaService.candidatar(usuarioId, vagaId).subscribe({
      next: () => {
        alert('Candidatura realizada com sucesso!');
      },
      error: (erro) => {
        console.error('Erro ao realizar candidatura:', erro);
        alert('Não foi possível realizar a candidatura.');
      }
    });
  }
}
