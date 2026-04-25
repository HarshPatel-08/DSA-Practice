package Arrays;

public class Q12WhyDoesTheArrayIndexStartFromZero {
//    Why does the Array index start from Zero?
//Java arrays zero-based isliye hote hain kyunki memory addressing me offset 0 se start hota hai, aur ye tradition C/C++ se continue hua. Ye calculation aur performance dono ke liye easy aur efficient hai.

//    1. Memory Address ka Logic
//
//    Array ek continuous block of memory hota hai.

//    Suppose array arr[5] hai, aur iska starting memory address 1000 hai.

//    Agar index 0 ko arr[0] bole, to iska address = 1000 + (0 * size_of_element) → 1000.

//    arr[1] → 1000 + (1 * size_of_element).

//    Matlab index number direct offset ka kaam karta hai. Agar 0 se start karte ho to calculation simple ho jata hai.
}
