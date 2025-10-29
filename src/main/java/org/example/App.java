package org.example;

public class App {

    public static void main(String[] args) {
        BubbleSort sorter = new BubbleSort();

        Integer[] a = {70,61,72,83,38};
        Integer[] b = {7,2,76,4,99};
        Integer[] c = {28,9,13,78,19};
        Integer[] d = {68,84,41,62,18};
        Integer[] e = {37,57,40,13,50};

        Integer[] sorted_a = sorter.sort(a);
        Integer[] sorted_b = sorter.sort(b);
        Integer[] sorted_c = sorter.sort(c);
        Integer[] sorted_d = sorter.sort(d);
        Integer[] sorted_e = sorter.sort(e);

        for (int i = 0; i < sorted_a.length; i++) {
            System.out.print(sorted_a[i] + " ");
        }

        System.out.println();

        for (int i = 0; i < sorted_b.length; i++) {
            System.out.print(sorted_b[i] + " ");
        }

        System.out.println();

        for (int i = 0; i < sorted_c.length; i++) {
            System.out.print(sorted_c[i] + " ");
        }

        System.out.println();

        for (int i = 0; i < sorted_d.length; i++) {
            System.out.print(sorted_d[i] + " ");
        }

        System.out.println();

        for (int i = 0; i < sorted_e.length; i++) {
            System.out.print(sorted_e[i] + " ");
        }
    }
}
