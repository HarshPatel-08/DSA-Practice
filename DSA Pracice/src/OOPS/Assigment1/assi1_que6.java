package OOPS.Assigment1;

public class assi1_que6 {
    public static void main(String[] args) {
    movie [] Movies = new movie[5];
    movie m1 = new movie("a1","aa","2 star");

    Movies[0] = m1;
        Movies[1] = new movie("a2","bb","5 star");
        Movies[2] = new movie("a3","cc","5 star");
        Movies[3] = new movie("a8","dd");
        Movies[4] = new movie("a5","ee","3 star");
    movie [] ans = m1.get5StarMovies( Movies);
    for (movie m :  ans){
        if ( m == null){
            return;
        }
        System.out.println(m.getMovie()+" : "+m.getRating());
    }
    }
}
class movie{
   private String title ;
  private   String studio;
  private  String rating;

    public movie(String title, String studio, String rating) {
        this.title = title;
        this.studio = studio;
        this.rating = rating;
    }
    public String getMovie(){
        return title;
    }
    public String getRating(){
        return rating;
    }

    public movie(String movie, String studio) {
        this.studio = studio;
        this.title = movie;
        this.rating = "5 star";
    }
    public movie [] get5StarMovies(movie [] Moives){
        int i  = 0;
        movie [] fiveStar = new movie[Moives.length];
       for(movie m : Moives){
           if (m.rating == "5 star"){
               fiveStar[i] = m;
               i++;

           }
        }
       return fiveStar;
    }


    public String getStudio() {
        return studio;
    }

    public void setStudio(String studio) {
        this.studio = studio;
    }
}