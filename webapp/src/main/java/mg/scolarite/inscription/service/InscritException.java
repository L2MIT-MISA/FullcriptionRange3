package mg.scolarite.inscription.service;

public class InscritException extends Exception
{
    private static final long serialVersionUID = 1L;

    public InscritException(String message)
    {
        super(message);
    }

    public InscritException(String message, Throwable cause)
    {
        super(message, cause);
    }
}
