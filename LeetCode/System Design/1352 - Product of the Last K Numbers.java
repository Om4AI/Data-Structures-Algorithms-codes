import java.util.*;

class ProductOfNumbers {
    List<Integer> l;
    int prod;
    int zeroLatest;
    public ProductOfNumbers() {
        l = new ArrayList<>();
        prod = 1;
        zeroLatest = -1;
    }

    public void add(int num) {
        if (num==0){
            zeroLatest = l.size();
            prod = 1;
            l.add(prod);
        }
        else{
            l.add(prod * num);
            prod *= num;
        }
    }

    public int getProduct(int k) {
        int n = l.size();
        if (k==n){
            if (zeroLatest!=-1) return 0;
            else return l.get(n-1);
        }
        else{
            // Current selection will include a zero
            if ((n-k-1)<zeroLatest) return 0;
            else{
                return (int)(l.get(n-1)/l.get(n-k-1));
            }
        }
    }
}

/**
 * Your ProductOfNumbers object will be instantiated and called as such:
 * ProductOfNumbers obj = new ProductOfNumbers();
 * obj.add(num);
 * int param_2 = obj.getProduct(k);
 */