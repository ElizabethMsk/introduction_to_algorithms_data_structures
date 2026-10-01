package pract2;

public class TestAuthors{
    public static  void  main(String[] args){
        Author author=new Author("Edgar Alan Poe", "edgar_poe@gmail.com",'n');
        System.out.println(author);
        author.setEmail("poet_edgar_poe@gmail.com");
        author.setGender('m');
        System.out.println(author.getEmail());
        System.out.println(author.toString());
    }
}