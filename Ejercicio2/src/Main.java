public class Main {
    public static void main(String[] args) {

        int[] vec1 = {2, 6, 4, 5, 8, 9, 6, 4};
        int[] vec2 = {10, 2, 5, 10, 4, 7, 5, 6};

        int aux;

        aux = vec1[1];
        vec1[1] = vec2[1];
        vec2[1] = aux;

        aux = vec1[3];
        vec1[3] = vec2[3];
        vec2[3] = aux;

        aux = vec1[5];
        vec1[5] = vec2[5];
        vec2[5] = aux;

        aux = vec1[7];
        vec1[7] = vec2[7];
        vec2[7] = aux;

        System.out.println("vec1:");
        System.out.println(vec1[0]);
        System.out.println(vec1[1]);
        System.out.println(vec1[2]);
        System.out.println(vec1[3]);
        System.out.println(vec1[4]);
        System.out.println(vec1[5]);
        System.out.println(vec1[6]);
        System.out.println(vec1[7]);

        System.out.println("vec2:");
        System.out.println(vec2[0]);
        System.out.println(vec2[1]);
        System.out.println(vec2[2]);
        System.out.println(vec2[3]);
        System.out.println(vec2[4]);
        System.out.println(vec2[5]);
        System.out.println(vec2[6]);
        System.out.println(vec2[7]);
    }
}