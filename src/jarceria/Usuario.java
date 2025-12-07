package jarceria;

public class Usuario {
    
    private String mNombre;
    private String mPass;
    private String mCorreoElectronico;
   
    public String getNombre() {
        return mNombre;
    }

    /**
     * @param mNombre the mNombre to set
     */
    public void setNombre(String mNombre) {
        this.mNombre = mNombre;
    }

    /**
     * @return the mPass
     */
    public String getPass() {
        return mPass;
    }

    /**
     * @param mPass the mPass to set
     */
    public void setPass(String mPass) {
        this.mPass = mPass;
    }

    /**
     * @return the mCorreoElectronico
     */
    public String getCorreoElectronico() {
        return mCorreoElectronico;
    }

    /**
     * @param mCorreoElectronico the mCorreoElectronico to set
     */
    public void setCorreoElectronico(String mCorreoElectronico) {
        this.mCorreoElectronico = mCorreoElectronico;
    }

}