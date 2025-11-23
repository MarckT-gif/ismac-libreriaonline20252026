package com.distribuida.principal;

import com.distribuida.beans.Cliente;

public class ClientePrincipal {

    public static void main (String[] args) {

        Cliente cliente = new Cliente(1, "1723601470","Juan","Taipe"
                ,"Av. Tumbaco","0989950500","jtaipe@correo.com");


        System.out.println(cliente.toString());


    }

}
