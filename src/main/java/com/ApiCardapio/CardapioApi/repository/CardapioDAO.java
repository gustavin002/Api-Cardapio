/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ApiCardapio.CardapioApi.repository;

import com.ApiCardapio.CardapioApi.model.CardapioModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class CardapioDAO {
    
    public List<CardapioModel> dados (){
        List<CardapioModel> lista = new ArrayList();
    
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = null;
            ResultSet rs = null;
            stmt = conn.prepareStatement("SELECT * FROM itens");
            rs = stmt.executeQuery();
            
            while(rs.next()){
                
                CardapioModel itens = new CardapioModel();
                itens.setId(rs.getInt("id"));
                itens.setNome(rs.getString("nome"));
                itens.setPreco(rs.getDouble("preco"));
                itens.setCategoria(rs.getString("categoria"));
                itens.setDisponivel(rs.getBoolean("disponivel"));
                
                lista.add(itens);
            }
            
        } catch (SQLException e){
            e.printStackTrace();
        }
        return lista;
    }
    
    
    
}
