# Sheryians Java — Arranged Code

Saurabh ka Sheryians campus placement batch ka saara code, ek hi project mein topic-wise arranged. Ye code uske Mac ke 3 projects (**Java DSA**, **IdeaHome**, **OOPS**) se liya gaya hai — IdeaHome mein koi `.java` file nahi thi.

## Summary

- Kul **73 Java files** arrange ki gayi hain.
- IntelliJ ki 4 ek-jaisi template `Main.java` files (jo har naye project mein apne aap banti hain) hata di gayi hain — unmein tumhaara likha code nahi tha.
- Code ka logic bilkul nahi badla gaya. Sirf file sahi topic package mein gayi hai, package line theek hui hai, aur kuch confusing naamo wali files ka naam saaf kiya gaya hai (neeche index mein dikh raha hai).
- Saari 73 files **JDK 25 par compile karke test ki gayi hain — sab compile hoti hain.** Kuch programs run karke bhi check kiye gaye hain (sorting, binary search, HashMap, inheritance, anagram/frequency wale).

## Structure

```
src/
  arrays/        17 files
  basics/        9 files
  collections/   2 files
  conditionals/  13 files
  loops/         15 files
  methods/       1 files
  misc/          1 files
  oops/          6 files
  patterns/      3 files
  searching/     2 files
  sorting/       1 files
  strings/       3 files
```

## IntelliJ mein kholne ke steps

1. Zip extract karo, folder ko apne `IdeaProjects` mein rakh do.
2. IntelliJ IDEA kholo → **Open** → `sheryians-java-arranged` folder select karo → **Trust Project**.
3. `src` folder par right-click → **Mark Directory as → Sources Root** (agar pehle se marked na ho).
4. Koi bhi `.java` file kholo aur green ▶ se run karo.
5. Dhyaan rahe: tumhaara code `static void main` style mein hai, jo **Java 25** mein chalta hai. IntelliJ mein Project SDK Java 25 hi rakho (File → Project Structure → SDK). Purane Java par ye files run nahi hongi.

## Roz ka routine (2 minute)

1. Class ke baad uss din ka code sahi topic package mein nayi file bana kar daalo.
2. File ka naam iss format mein rakho: `D<day>_<Topic>_<Problem>.java`, jaise `D15_Arrays_TwoSum.java`.
3. File ki pehli line usi package ki ho, jaise `package arrays;`
4. Naya topic aaye (recursion, linked list, trees...) toh `src` ke andar usi naam ka naya package bana lo.

## Dhyaan do — adhuri / galti wali files

Arrange karte time ye files adhuri ya logic-galti wali mili. Maine inhe theek nahi kiya hai, kyunki ye tumhaari practice hai — inhe khud theek karna hi seekhna hai. Weekend revision mein inhi se shuru karo:

- **`arrays/array01.java`** — Last line mein `arr[5]` print ho raha hai jabki array ki length 5 hai — run karne par error aayega.
- **`arrays/isSorted.java`** — Adhuri hai — array banaya hai, sorted check likha hi nahi.
- **`arrays/array02.java`** — Adhuri hai — sirf array declare kiya hai.
- **`arrays/secondGreatest.java`** — Adhuri hai — sirf input liya hai, logic nahi likha. (Poora version `SecondGreatestAliBhaiya.java` mein hai.)
- **`arrays/SortedCheckAliBhaiya.java`** — Galti: `arr[i+1] < arr[1]` likha hai, `arr[i]` hona chahiye tha.
- **`arrays/GreatestAliBhaiya.java`** — Galti: loop `arr.length` tak hai aur andar `arr[i+1]` hai — last iteration par error aayega.
- **`arrays/ReverseAliBhaiya.java`** — Logic galat hai — nested loop ki wajah se result sahi reverse nahi aayega. (Sahi version `reverseArray.java` mein hai.)
- **`searching/LinearSearch01.java`** — Galti: loop `i < n` tak hai jabki `i < arr.length` hona chahiye, aur `index` set hi nahi ho raha.
- **`basics/swapping.java`** — Galti: teesri line `a = a = b;` hai, `a = a - b;` hona chahiye tha.
- **`conditionals/electricityBill.java`** — Galti: har slab mein `amount =` se purani value overwrite ho rahi hai, `amount +=` hona chahiye tha. Aur bill sirf 400 se zyada unit par print hota hai.
- **`conditionals/disc02.java`** — Adhuri hai — discount calculate/print hi nahi ho raha. (Poora version `discounts.java` mein hai.)
- **`loops/sumOfdigit.java`** — Khaali hai — sirf Scanner banaya hai.
- **`loops/sumInwhile.java`** — Galti: condition `while (a >= n)` hai, isliye loop chalega hi nahi.
- **`loops/newPrime.java`** — Galti: pehli condition `n >= 1` hai, isliye har number "Not a Prime" print hoga. `n <= 1` hona chahiye tha.
- **`loops/randomNo.java`** — Adhura hai — guess sahi/galat par kuch print nahi hota, attempts bhi kam nahi hote.
- **`loops/doWhile02.java`** — Adhura hai — calculator ke sirf addition case likha hai, do-while loop comment mein hai.
- **`oops/abstraction.java`** — Khaali class hai — abstraction ka code likhna baaki hai.
- **`collections/HashMapTry01.java`** — Adhura hai — HashMap banaya hai, frequency count likhna baaki hai.
- **`misc/Backup.java`** — Khaali hai — sirf Scanner banaya hai.

## File index (purani jagah → nayi jagah)

| Nayi file | Purani jagah |
|---|---|
| `src/arrays/ArraySum.java` | `Java DSA /arrays/src/alibhaiya/backup01.java` |
| `src/arrays/GreatestAliBhaiya.java` | `Java DSA /arrays/src/alibhaiya/greatest.java` |
| `src/arrays/ReverseAliBhaiya.java` | `Java DSA /arrays/src/alibhaiya/reverse.java` |
| `src/arrays/SecondGreatestAliBhaiya.java` | `Java DSA /arrays/src/alibhaiya/secondgreatest.java` |
| `src/arrays/SortedCheckAliBhaiya.java` | `Java DSA /arrays/src/alibhaiya/sorted.java` |
| `src/arrays/array01.java` | `Java DSA /arrays/src/arrays/array01.java` |
| `src/arrays/array02.java` | `Java DSA /arrays/src/arrays/array02.java` |
| `src/arrays/arrays03.java` | `Java DSA /arrays/src/arrays/arrays03.java` |
| `src/arrays/deepCopy.java` | `Java DSA /arrays/src/arrays/deepCopy.java` |
| `src/arrays/greatestArray.java` | `Java DSA /arrays/src/arrays/greatestArray.java` |
| `src/arrays/isSorted.java` | `Java DSA /arrays/src/arrays/isSorted.java` |
| `src/arrays/leftRotate.java` | `Java DSA /arrays/src/arrays/leftRotate.java` |
| `src/arrays/leftRotbyK.java` | `Java DSA /arrays/src/arrays/leftRotbyK.java` |
| `src/arrays/reverseArray.java` | `Java DSA /arrays/src/arrays/reverseArray.java` |
| `src/arrays/rightRotate.java` | `Java DSA /arrays/src/arrays/rightRotate.java` |
| `src/arrays/rightRotbyk.java` | `Java DSA /arrays/src/arrays/rightRotbyk.java` |
| `src/arrays/secondGreatest.java` | `Java DSA /arrays/src/arrays/secondGreatest.java` |
| `src/basics/BufferedReaderInput.java` | `OOPS/src/stringBuilder.java` |
| `src/basics/Day01.java` | `Java DSA /CP03/src/Javabasics/Day01.java` |
| `src/basics/Day02.java` | `Java DSA /CP03/src/Javabasics/Day02.java` |
| `src/basics/Hello.java` | `Java DSA /Demo/src/Hello.java` |
| `src/basics/Main.java` | `Java DSA /Loops/src/Main.java` |
| `src/basics/NameAgeInput.java` | `OOPS/src/test.java` |
| `src/basics/Widennarrow.java` | `Java DSA /CP03/src/controlFlow/Widennarrow.java` |
| `src/basics/rateofInterest.java` | `Java DSA /CP03/src/controlFlow/rateofInterest.java` |
| `src/basics/swapping.java` | `Java DSA /CP03/src/Javabasics/swapping.java` |
| `src/collections/HashMapTry01.java` | `OOPS/src/try01.java` |
| `src/collections/collectionApi.java` | `OOPS/src/collectionApi.java` |
| `src/conditionals/Dayinamonth.java` | `Java DSA /CP03/src/controlFlow/Dayinamonth.java` |
| `src/conditionals/Discount.java` | `Java DSA /CP03/src/controlFlow/Discount.java` |
| `src/conditionals/EvenOdd.java` | `Java DSA /CP03/src/controlFlow/EvenOdd.java` |
| `src/conditionals/GenderCheck.java` | `Java DSA /CP03/src/test.java` |
| `src/conditionals/Leapyear.java` | `Java DSA /CP03/src/controlFlow/Leapyear.java` |
| `src/conditionals/cuisines.java` | `Java DSA /Loops/src/nestedLoops/cuisines.java` |
| `src/conditionals/disc02.java` | `Java DSA /CP03/src/disc02.java` |
| `src/conditionals/discounts.java` | `Java DSA /CP03/src/discounts.java` |
| `src/conditionals/electricityBill.java` | `Java DSA /CP03/src/electricityBill.java` |
| `src/conditionals/powerSession.java` | `Java DSA /CP03/src/powerSession.java` |
| `src/conditionals/switchCase.java` | `Java DSA /Demo/src/switchCase.java` |
| `src/conditionals/ternaryOperators01.java` | `Java DSA /CP03/src/controlFlow/ternaryOperators01.java` |
| `src/conditionals/triangles.java` | `Java DSA /CP03/src/controlFlow/triangles.java` |
| `src/loops/doWhile01.java` | `Java DSA /Loops/src/dowhile/doWhile01.java` |
| `src/loops/doWhile02.java` | `Java DSA /Loops/src/dowhile/doWhile02.java` |
| `src/loops/factor.java` | `Java DSA /Loops/src/forLoop/factor.java` |
| `src/loops/factorial.java` | `Java DSA /Loops/src/forLoop/factorial.java` |
| `src/loops/fibonacci.java` | `Java DSA /Loops/src/forLoop/fibonacci.java` |
| `src/loops/loops01.java` | `Java DSA /Loops/src/forLoop/loops01.java` |
| `src/loops/naturalAddn.java` | `Java DSA /Loops/src/forLoop/naturalAddn.java` |
| `src/loops/newPrime.java` | `Java DSA /Loops/src/forLoop/newPrime.java` |
| `src/loops/ntoOne.java` | `Java DSA /Loops/src/forLoop/ntoOne.java` |
| `src/loops/oneTon.java` | `Java DSA /Loops/src/forLoop/oneTon.java` |
| `src/loops/primeNo.java` | `Java DSA /Loops/src/forLoop/primeNo.java` |
| `src/loops/randomNo.java` | `Java DSA /Loops/src/dowhile/randomNo.java` |
| `src/loops/sumInwhile.java` | `Java DSA /Loops/src/whileLoop/sumInwhile.java` |
| `src/loops/sumOfdigit.java` | `Java DSA /Loops/src/whileLoop/sumOfdigit.java` |
| `src/loops/whileLoop01.java` | `Java DSA /Loops/src/whileLoop/whileLoop01.java` |
| `src/methods/methods01.java` | `Java DSA /Loops/src/methods/methods01.java` |
| `src/misc/Backup.java` | `Java DSA /CP03/src/Backup.java` |
| `src/oops/abstraction.java` | `OOPS/src/abstraction.java` |
| `src/oops/form.java` | `OOPS/src/OOP/form.java` |
| `src/oops/hierarchical.java` | `OOPS/src/hierarchical.java` |
| `src/oops/multiLevel.java` | `OOPS/src/multiLevel.java` |
| `src/oops/singleLevel.java` | `OOPS/src/singleLevel.java` |
| `src/oops/students.java` | `OOPS/src/OOP/students.java` |
| `src/patterns/alphabets.java` | `Java DSA /Loops/src/nestedLoops/alphabets.java` |
| `src/patterns/nestedLoops14.java` | `Java DSA /Loops/src/nestedLoops/nestedLoops14.java` |
| `src/patterns/stars.java` | `Java DSA /Loops/src/nestedLoops/stars.java` |
| `src/searching/LinearSearch01.java` | `Java DSA /arrays/src/search/class01.java` |
| `src/searching/binarySearch01.java` | `Java DSA /arrays/src/search/binarySearch01.java` |
| `src/sorting/sorting01.java` | `Java DSA /arrays/src/sorting/sorting01.java` |
| `src/strings/anagram.java` | `OOPS/src/OOP/anagram.java` |
| `src/strings/anagram01.java` | `OOPS/src/OOP/anagram01.java` |
| `src/strings/frequencyCount.java` | `OOPS/src/frequencyCount.java` |
