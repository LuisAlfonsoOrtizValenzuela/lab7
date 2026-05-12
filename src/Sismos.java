import java.util.*;

public class Sismos  {


    ArrayList<Sismo> sismos = new ArrayList<>();

    public Sismos(){}

    public void agregarSismo(Object region, Object epicentro, Object magnitud)
            throws SismoInvalidoException {

        if (!(region instanceof String)){
            throw new SismoInvalidoException("El region no es String");
        }

        String regionStr = (String) region;
        if (regionStr == null || regionStr.trim().isEmpty()){
            throw new SismoInvalidoException("El region esta vacio");
        }

        if (!(epicentro instanceof String)){
            throw new SismoInvalidoException("El epicentro no es String");
        }

        String epicentroStr = (String) epicentro;
        if (epicentroStr == null || epicentroStr.trim().isEmpty()){
            throw new SismoInvalidoException("El epicentro esta vacio");
        }

        if (!(magnitud instanceof Float)){
            throw new SismoInvalidoException("El magnitud no es Float");
        }

        float magnitudFloat = (Float) magnitud;
        Sismo nuevoSismo = new Sismo(regionStr, epicentroStr, magnitudFloat);
        sismos.add(nuevoSismo);
        System.out.println("Sismo registrado");



    }
}