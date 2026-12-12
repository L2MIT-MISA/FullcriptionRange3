package mg.scolarite.reinscription.service;

public class ReinscriptionException extends Exception 
{
    private static final long serialVersionUID = 1L;

    public ReinscriptionException(String message) 
    {
        super(message);
    }

    public ReinscriptionException(String message, Throwable cause) 
    {
        super(message, cause);
    }
}
