package dsa.upc.edu.listapp.github;



public class Faq {
    private String date;
    private String question;
    private String answer;
    private String sender;

    public Faq(String fecha, String pregunta, String respuesta, String enviador) {
        this.date = fecha;
        this.question = pregunta;
        this.answer = respuesta;
        this.sender = enviador;
    }
    public String getDate()
    {
        return this.date;
    }
    public void setDate(String d)
    {
        this.date = d;
    }

    public String getQuestion(){
        return this.question;
    }
    public void setQuestion(String q)
    {
        this.question = q;
    }

    public String getAnswer(){
        return this.answer;
    }
    public void setAnswer(String a)
    {
        this.answer = a;
    }

    public String getSender(){
        return this.sender;
    }
    public void setSender(String s)
    {
        this.sender = s;
    }
}
