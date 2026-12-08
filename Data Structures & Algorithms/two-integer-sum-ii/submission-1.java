class Solution {
    public int[] twoSum(int[] numbers, int target) { //numbers = [1,2,3,4], target = 3
        int left = 0;
        int right = numbers.length -  1; //1
        int[] response = new int[2];

        while(left < right){ //O(n) walk with pointers to find the indices
            int sum = numbers[left] + numbers[right]; //3
            //check if sum are equals the target;
            if(sum == target){
                response[0] = left + 1;
                response[1] = right + 1;
                break;
            } else if(sum < target) { //shift to the right if sum are lower
                left++;
            } else { //shift to the left if sum are higher
                right--;
            }
        }

        return response;
    }
}
/*
always one valid solution

must be O(1) space
target
the index cant be equals but the numbers yes.

[]
pode haver numeros negativos
-3 + 6 = 3
1,2 = 3
-3,3,4,6 - target 3 é igual a 3 então retorna o resultado
1,2,3,4 - target 3
1 + 4 = 5 é maior que 3 então diminui pra esquerda

index1 precisa ser menor que index2

*/