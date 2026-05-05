
public class Heater
{  
     private double temperatura;
     private double maximo;
     private double minimo;
     private double increment;
public Heater()
{
    minimo = -273.15;
    maximo = 1000.0;
    temperatura = 15.0;
    increment = 5.0;
}
public void warmer()
{
    assert((temperatura + increment) <= maximo);
    
       temperatura = temperatura + increment;
    
}
public void cooler()
{
    assert((temperatura - increment) >= minimo);
    temperatura = temperatura - increment;
}
public double getTemperatura()
{
    return temperatura;
}
public void setIncrement(double NewIncrement)
{
    assert(increment <= maximo);
    assert(increment >= minimo);
    increment = NewIncrement;
}
}