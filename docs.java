/**
 * why always hello world?
 * @author samad
 * @since 2022
 * @version 0.1
 * @see <a href="https://docs.oracle.com/en/java/javase/14/docs/api/index.html">java docs</a>
 */

 public class docs{
    /**
     *
     * @param args a and b
     */
    public static void main(String[] args) {
        System.out.println("bye world!");
    }

    /**
     *
     * @param a this is the first arguments to add
     * @param b this is the second arguments to add
     * @return the sum of a and b
     * @throws Exception if a = 0
     * @deprecated this method is deprecated please use "+" operator
     */
    static void  add(int a , int b) throws Exception {
        if(a==0){
            throw new Exception();
        }
        System.out.println(a+b);
    }

}