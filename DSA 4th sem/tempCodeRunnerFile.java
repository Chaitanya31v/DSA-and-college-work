while(a<b) {
              int temp = nums[a];
            nums[a] = nums[b];
            nums[b] = temp;
            a++;
            b--;