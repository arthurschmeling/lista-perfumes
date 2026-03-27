package perfumes;

import java.util.ArrayList;

public class gerenciadorPerfume {
    private ArrayList <String> listaPerfume;
    
    public gerenciadorPerfume(){
        this.listaPerfume= new ArrayList<String>();
    }

    public void adicionar(String nome){
        listaPerfume.add(nome);
        System.out.println("nome adicionado com sucesso");
    }

    public void exibirNomes(){
        if (listaPerfume.isEmpty()){
            System.out.println("a lista esta vazia");
        }else{
            for(int i=0; i<listaPerfume.size(); i++){
                System.out.println("-" +listaPerfume.get(i));
            }
        }
    }

    public int buscarNome(String nome){
        return listaPerfume.indexOf(nome);
    }

    public void editar(String nomeAntigo,String nomeNovo){
        int indice= buscarNome(nomeAntigo);
        if (indice != -1){
            listaPerfume.set(indice, nomeNovo);
            System.out.println("nome: "+nomeAntigo +" alterado para " +nomeNovo +" com sucesso");
        }else{
            System.out.println("o nome: "+nomeAntigo+ " nao foi encontrado");
        }
    }

    public void excluir(String nome){
        if (listaPerfume.remove(nome)){
            System.out.println("nome " +nome+" removido com sucesso");
        }else{
            System.out.println("nome "+ nome +" nao existe na lista");
        }
    }

   
    public void ordenarLista(){
        if(listaPerfume.isEmpty()){
            System.out.println("a lista esta vazia");
        }else{
            java.util.Collections.sort(listaPerfume);
            System.out.println("lista ordenada com sucesso");
        }
    }

    public void esvaziarLista(){
        listaPerfume.clear();
        System.out.println("A lista foi esvaziada com sucesso");
    }

    public int contar(){
        return listaPerfume.size();
    }

    public ArrayList<String> getLista(){
        return listaPerfume;
    }
}