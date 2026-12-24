# largest-element-in-array4009

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** 0.66 s  
**Memory:** N/A  
**Submitted:** 2026-12-24T11:25:35.134Z  

```java
class Solution {
    public static int largest(int[] arr) {
     int largest = arr[0];
      
      for (int i = 0 ; i < arr.length ;i++){
          if (arr [i] > largest) {
           largest = arr[i] ;
          }
      }
       return largest ; 
    }
}
 
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/largest-element-in-array4009/1)