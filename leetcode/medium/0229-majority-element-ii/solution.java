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
