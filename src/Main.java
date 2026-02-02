import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

class odin {
    public static void main(String[] args){
        ArrayList<String> books1=new ArrayList<>();
        books1.add("Story about my successfull business ");
        books1.add("Why Amir is my friend");
        ArrayList<String> books2=new ArrayList<>();
        books2.add("Erzhan is cool");
        books2.add("Erzhan is cool");

        for(String book:books2){
            if(!books1.contains(book)){
                books1.add(book);
            }
        }
        System.out.println(books1);
    }
}


class dva{
    public static void main(String[] args){
        ArrayList<String> movies = new ArrayList<>();
        movies.add("Fight club");
        movies.add("American Psycho");
        movies.add("Lalaland");
        movies.add("500 days of Summer");
        String longest = movies.getFirst();
        for(String movie:movies){
            if(movie.length() > longest.length()){
                longest = movie;
            }
        }
        System.out.println(longest);
    }
}


class tri{
    public static void main(String[] args){
        ArrayList<String> foods = new ArrayList<>();
        foods.add("Pizza");
        foods.add("Ne Pizza");
        foods.add("Pizza");
        foods.add("Pizza");
        int count=0;
        for(String food:foods){
            if(food.equals("Pizza")){
                count++;
            }
        }
        System.out.println(count);
    }
}


class chetire{
    public static void main(String[] args){
        ArrayList<String> fruits=new ArrayList<>();
        fruits.add("Banana");
        fruits.add("NeBanan");
        fruits.add("NeBanan");
        fruits.add("Banana");
        fruits.removeIf(fruit->fruit.equals("Banana"));
        System.out.println(fruits);
    }
}


class pyat{
    public static void main(String[] args){
        ArrayList<String> colors=new ArrayList<>();
        colors.add("Purple");
        colors.add("Light purple");
        colors.add("Dark purple");
        colors.add("Purple");
        colors.add("Light purple");
        colors.add("Dark purple");
        colors.add("Purple");
        colors.add("Light purple");
        colors.add("Dark purple");

        colors.replaceAll(ignored -> "Black");
        System.out.println(colors);
    }
}


class shest{
    public static void main(String[] args){
        ArrayList<String> sport=new ArrayList<>();
        sport.add("Football");
        sport.add("Volleyball");
        sport.add("Tennis");
        ArrayList<String> truesport=new ArrayList<>();
        truesport.add("Tennis");
        truesport.add("Football");
        System.out.println(sport.containsAll(truesport));
    }
}


class sem{
    public static void main(String[] args){
        ArrayList<String> flowers=new ArrayList<>();
        flowers.add("Rose");
        flowers.add("Lilia");
        flowers.add("I dont know more flowers than 3");
        flowers.add("Astra");
        flowers.add("Rose");
        System.out.println(flowers.indexOf("Rose"));
        System.out.println(flowers.lastIndexOf("Rose"));
    }
}


class vosem{
    public static void main(String[] args){
        ArrayList<String> animals=new ArrayList<>();
        animals.add("Dog");
        animals.add("Cat");
        animals.add("Amir");
        animals.add("Dragon");
        animals.add("Amir");
        ArrayList<String> one=new ArrayList<>();
        for(String animal:animals){
            if(!one.contains(animal)){
                one.add(animal);
            }
        }
        System.out.println(one);
    }
}


class devyat{
    public static void main(String[] args){
        ArrayList<String> city=new ArrayList<>();
        city.add("Bishkek");
        city.add("Osh");
        city.add("Washington");
        String[] array=city.toArray(new String[0]);
        System.out.println(Arrays.toString(array));
    }
}


class desyat{
    public static void main(String[] args){
        Integer[] numbers={6,7,6,7};
        ArrayList<Integer> list=new ArrayList<>(Arrays.asList(numbers));
        System.out.println(list);
    }
}

class odinatsat {
    public static void main(String[] args) {

        ArrayList<String> country1=new ArrayList<>();
        country1.add("Kyrgyzstan");
        country1.add("USA");
        country1.add("Korea");
        country1.add("Japan");

        ArrayList<String> country2=new ArrayList<>();
        country2.add("Korea");
        country2.add("South Korea");
        country2.add("Kyrgyzstan");

        ArrayList<String> all =new ArrayList<>();
        for(String c:country1){
            if(country2.contains(c)){
                all.add(c);
            }
        }
        System.out.println(all);
    }
}



class dvenadtsat {
    public static void main(String[] args) {

        ArrayList<String> names=new ArrayList<>();
        names.add("Amir");
        names.add("Erzhan");
        names.add("Tilek");
        names.add("Iskhak");
        names.add("Uluk");
        for(int i=names.size()-1;i >= 0;i--){
            if(names.get(i).length() % 2==0){
                names.remove(i);
            }
        }
        System.out.println(names);
    }
}



class trinadsat {
    public static void main(String[] args) {
        ArrayList<String> songs = new ArrayList<>();
        songs.add("Muras");
        songs.add("Believer");
        songs.add("Why do you call me when you high");
        songs.add("R U Mine");
        String shortest = songs.getFirst();
        for(String s : songs){
            if(s.length()<shortest.length()){
                shortest=s;
            }
        }
        System.out.println(shortest);
    }
}



class chetirnadsat {
    public static void main(String[] args) {
        ArrayList<String> words=new ArrayList<>();
        words.add("Amir");
        words.add("Erzhan");
        words.add("Diana");
        words.add("Ulana");
        words.add("Aigerim");
        words.replaceAll(s -> s.replaceAll("[aeiouAEIOU]", "*"));
        System.out.println(words);
    }
}



class piyatnadsat {
    public static void main(String[] args) {
        ArrayList<Integer> n=new ArrayList<>();
        n.add(1);
        n.add(2);
        n.add(3);
        n.add(4);
        n.add(5);

        ArrayList<Integer> even=new ArrayList<>();
        ArrayList<Integer> odd=new ArrayList<>();

        for(int n2:n){
            if(n2%2==0){
                even.add(n2);
            }else{
                odd.add(n2);
            }
        }

        System.out.println("even: " +even);
        System.out.println("odd: " +odd);
    }
}



class shestnadsat {
    public static void main(String[] args) {

        ArrayList<String> days=new ArrayList<>();
        days.add("Monday");
        days.add("Tuesday");
        days.add("Wednesday");
        days.add("Chetverg");
        days.add("Friday");
        Collections.rotate(days,2);
        System.out.println(days);
    }
}



class semnadtsat {
    public static void main(String[] args) {

        ArrayList<String> students=new ArrayList<>();
        students.add("Amir");
        students.add(null);
        students.add("Erhznan");
        students.add(null);
        students.removeAll(Collections.singleton(null));
        System.out.println(students);
    }
}



class vosemnadtsat {
    public static void main(String[] args) {
        ArrayList<String> movies=new ArrayList<>();
        movies.add("1+1");
        movies.add("Solo Leveling");
        movies.add("Weak Hero");
        movies.add("Kaipylak");
        for(int i=0;i<movies.size();i++){
            for(int j=i+1;j<movies.size();j++){
                if(movies.get(i).length()<movies.get(j).length()){
                    String tmp=movies.get(i);
                    movies.set(i,movies.get(j));
                    movies.set(j,tmp);
                }
            }
        }

        System.out.println(movies.get(1));
    }
}



class devyatnadsat {
    public static void main(String[] args) {
        ArrayList<String> fruits=new ArrayList<>();
        fruits.add("Bananana");
        fruits.add("Kiwi");
        fruits.add("DragonFRUIT                          .");
        ArrayList<Integer> lengths=new ArrayList<>();
        for(String f:fruits){
            lengths.add(f.length());
        }
        System.out.println(lengths);
    }
}


class dvatsat {
    public static void main(String[] args) {
        ArrayList<ArrayList<String>> students=new ArrayList<>();
        ArrayList<String> notcoolstudent =new ArrayList<>();
        notcoolstudent.add("Amir");
        notcoolstudent.add("Aigerim");
        ArrayList<String> goodcoolstudent =new ArrayList<>();
        goodcoolstudent.add("Diana");
        goodcoolstudent.add("Ulana");
        students.add(notcoolstudent);
        students.add(goodcoolstudent);
        for(ArrayList<String> st:students){
            System.out.println(st);
        }
    }
}
