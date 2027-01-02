# Majority Element II

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer array of size `n`, find all elements that appear more than `⌊n / 3⌋` times.

 

Original
Java
 **Example 1:** 

```
Input: nums = [3,2,3]
Output: [3]

```

 **Example 2:** 

```
Input: nums = [1]
Output: [1]

```

 **Example 3:** 

```
Input: nums = [1,2]
Output: [1,2]

```

 

 **Constraints:** 

- `1 <= nums.length <= 5 * 104`
- `-109 <= nums[i] <= 109`

 

 **Follow up:** Could you solve the problem in linear time and in `O(1)` space?

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 76.12%)  
**Memory:** 52.1 MB (beats 39.60%)  
**Submitted:** 2027-01-02T16:34:47.768Z  

```java
class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n = nums.length;
        int count1 = 0 , count2= 0;
        int maj1 = 0 ,maj2 = 0 ; 

        for(int i =0 ; i< n; i++){

            if (count1 > 0 && nums[i] == maj1) {
                count1++; // agar count 0 hai to naj i 1 hoga
            } else if (count2 > 0 && nums[i] == maj2) {
                count2++;
            } else if (count1 == 0) {
                maj1 = nums[i];
                count1 = 1;
            } else if (count2 == 0) {
                maj2 = nums[i];
                count2 = 1;
            } else {
                count1--;
                count2--;
            }
        }

        count1 = 0;
        count2 = 0;

        for (int i = 0; i < n; i++) {
            if (nums[i] == maj1) {
                count1++;
            } else if (nums[i] == maj2) {
                count2++;
            }
        }

        List<Integer> ans = new ArrayList<>();

        if (count1 > n / 3) {
            ans.add(maj1);
        }

        if (count2 > n / 3) {
            ans.add(maj2);
        }

        return ans;
        } 
    }

```

---

[View on LeetCode](https://leetcode.com/problems/majority-element-ii/)