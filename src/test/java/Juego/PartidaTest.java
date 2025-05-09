package Juego;

import Juego.Clases.Arma;
import Juego.Clases.Enemigo;
import Juego.Clases.Escudo;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
class PartidaTest {

    @Test
    //test solo para comprobar la conexion con la base de datos desde casa
    void TestConexionConBaseDeDatos() {
        assertTrue(Partida.ComprobarConexion());
    }
    @Nested
    class TestsArmaAleatoria{
        @Test
        void TestArmaAleatoria1(){
            Arma a = Partida.ArmaAleatoria(1);
            System.out.println(a);
            assertTrue(a instanceof Arma);
        }

        @Test
        void TestArmaAleatoria2(){
            Arma a = Partida.ArmaAleatoria(2);
            System.out.println(a);
            assertTrue(a instanceof Arma);
        }

        @Test
        void TestArmaAleatoria3(){
            Arma a = Partida.ArmaAleatoria(3);
            System.out.println(a);
            assertTrue(a instanceof Arma);
        }

        @Test
        void TestArmaAleatoria4(){
            Arma a = Partida.ArmaAleatoria(4);
            System.out.println(a);
            assertTrue(a instanceof Arma);
        }
    }

    @Nested
    class TestsEscudoAleatoria{
        @Test
        void TestEscudoAleatoria1(){
            Escudo e = Partida.EscudoAleatorio(1);
            System.out.println(e);
            assertTrue(e instanceof Escudo);
        }

        @Test
        void TestEscudoAleatoria2(){
            Escudo e = Partida.EscudoAleatorio(2);
            System.out.println(e);
            assertTrue(e instanceof Escudo);
        }

        @Test
        void TestEscudoAleatoria3(){
            Escudo e = Partida.EscudoAleatorio(3);
            System.out.println(e);
            assertTrue(e instanceof Escudo);
        }

        @Test
        void TestEscudoAleatoria4(){
            Escudo e = Partida.EscudoAleatorio(4);
            System.out.println(e);
            assertTrue(e instanceof Escudo);
        }
    }

    @Nested
    class TestEnemigoAleatorio{
        @Test
        void TestEnemigoAleatorio1(){
            Enemigo e = Partida.EnemigoAleatorio(1);
            System.out.println(e);
            System.out.println(e.getEscudo());
            System.out.println(e.getArma());
            assertTrue(e instanceof Enemigo);
        }
        @Test
        void TestEnemigoAleatorio2(){
            Enemigo e = Partida.EnemigoAleatorio(2);
            System.out.println(e);
            System.out.println(e.getEscudo());
            System.out.println(e.getArma());
            assertTrue(e instanceof Enemigo);
        }
        @Test
        void TestEnemigoAleatorio3(){
            Enemigo e = Partida.EnemigoAleatorio(3);
            System.out.println(e);
            System.out.println(e.getEscudo());
            System.out.println(e.getArma());
            assertTrue(e instanceof Enemigo);
        }
        @Test
        void TestEnemigoAleatorio4(){
            Enemigo e = Partida.EnemigoAleatorio(4);
            System.out.println(e);
            System.out.println(e.getEscudo());
            System.out.println(e.getArma());
            assertTrue(e instanceof Enemigo);
        }
    }




}