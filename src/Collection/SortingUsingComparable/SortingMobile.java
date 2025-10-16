package Collection.SortingUsingComparable;

import java.util.*;

public class SortingMobile {
    public static void main(String[] args) {
        Mobile mobile1=new Mobile("Apple",128,130000);
        Mobile mobile2=new Mobile("Xiaomi",1024,98000);
        Mobile mobile3=new Mobile("Samsung",256,120000);

        List<Mobile> mobileList=new ArrayList<>();
        mobileList.add(mobile1);
        mobileList.add(mobile2);
        mobileList.add(mobile3);

        Collections.sort(mobileList);
        System.out.println("Sorting based on memory of mobiles");
        for (Mobile m :
                mobileList) {
            System.out.println(m.toString());
        }

        //we want sorting based on price
        Comparator<Mobile> comparator=new Comparator<>() {
            @Override
            public int compare(Mobile m1, Mobile m2) {
                if (m1.getPrice()>m2.getPrice())
                    return 1;
                else if (m1.getPrice()<m2.getPrice())
                    return -1;
                else
                    return 0;
            }
        };

        Collections.sort(mobileList,comparator);
        System.out.println("Sorting based on price of mobiles");
        for (Mobile m :
                mobileList) {
            System.out.println(m.toString());
        }


    }
}
