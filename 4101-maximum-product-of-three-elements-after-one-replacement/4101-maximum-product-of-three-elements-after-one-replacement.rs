impl Solution {
    pub fn max_product(nums: Vec<i32>) -> i64 {
        let mut a : Vec<i64> = nums.iter().map(|&x| (x as i64).abs()).collect();
        a.sort();

        let n = a.len();
        let i = a[n-1];
        let j = a[n-2];

       return i * j * 100000 ; 
    }
}