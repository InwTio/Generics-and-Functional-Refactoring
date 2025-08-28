public class Pair<k,v>{
    private final k key;
    private final v value;

    public Pair(k key, v value){
        this.key = key;
        this.value = value;
    }

    public k getKey(){
        return this.key;
    }

     public v getValue(){
        return this.value;
    }
}