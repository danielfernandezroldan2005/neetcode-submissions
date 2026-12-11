class Solution:
    def replaceElements(self, arr: List[int]) -> List[int]:
        def obtainBiggest(arr: List[int], pos: int) -> int:
            max = -1
            for i in range(pos + 1, len(arr)):
                if max < arr[i]:
                    max = arr[i]
            
            return max
    
        solution = []

        for i in range(0, len(arr)):
            max = obtainBiggest(arr, i)
            
            solution.append(max)

        return solution