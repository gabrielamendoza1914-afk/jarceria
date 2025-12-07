package jarceria;

import java.util.ArrayList;

public class Main {

    public static String mUsuario;
    public static String mPass;

    public static boolean mEsVendedor;
    public static boolean mEsAdmin;

    public static ArrayList<Usuario> mListaDeUsuarios = new ArrayList();

    public static void main(String[] args) {

        ArrayList<String> mListaDeRoles = new ArrayList();

        mListaDeRoles.add("Administrador");
        mListaDeRoles.add("Vendedor");

        Usuario usuario1 = new Usuario();
        usuario1.setNombre("Admin");
        usuario1.setPass("1234");
        usuario1.setCorreoElectronico("rmolinah@gmail.com");
       
        mListaDeRoles = new ArrayList();
        mListaDeRoles.add("Administrador");

        //Vamos a agregar el usuario por defecto a la lista de usuarios (este siempre va a existir que se ejecute el programa)
        mListaDeUsuarios.add(usuario1); //Tiene el rol de administrador y vendedor
  

        InicioSesion login = new InicioSesion();
        login.setVisible(true);

    }

}
