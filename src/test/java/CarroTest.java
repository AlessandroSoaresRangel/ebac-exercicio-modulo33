import org.example.dao.*;
import org.example.domain.Acessorio;
import org.example.domain.Carro;
import org.example.domain.Marca;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

public class CarroTest {

    private ICarroDao carroDao = null;
    private IMarcaDao marcaDao = null;
    private IAcessorioDao acessorioDao = null;

    @Before
    public void init() {
       carroDao = new CarroDao();
       marcaDao = new MarcaDao();
       acessorioDao = new AcessorioDao();

    }

    @Test
    public void cadastrar() {
        List<Carro> carros = new ArrayList<>();
        List<Acessorio> acessorios = new ArrayList<>();

        Carro carro = new Carro();
        carros.add(carro);
        Marca marca = new Marca();
        Acessorio acessorio = new Acessorio();

        acessorios.add(acessorio);
        acessorio.setNome("test Acessorio");
        acessorio.setCarros(carros);

        //marca.setCarro(carro);
        marca.setNome("test Marca");

        carro.setMarca(marca);
        carro.setCor("azul");
        carro.setModelo("test Carro");
        carro.setAcessorios(acessorios);

        marca = marcaDao.inserirMarca(marca);
        acessorio = acessorioDao.inserirAcessorio(acessorio);
        carro = carroDao.inserirCarro(carro);

        assert marca != null;
        assert acessorio != null;
        assert carro != null;


    }
}
