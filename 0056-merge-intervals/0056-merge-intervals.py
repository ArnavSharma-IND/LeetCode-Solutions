class Solution:
    def merge(self, intervals: list[list[int]]) -> list[list[int]]:
        #sort the list by the first element
        intervals.sort(key = lambda item: item[0])
        output = []
        start, end = intervals[0][0], intervals[0][1]
        for interval in intervals[1::]:
            if interval[0]>end:
                output.append([start,end])
                start = interval[0]
                end = interval[1]
            elif interval[1]>end:
                end = interval[1]
            else:
                continue
        output.append([start,end])
        
        return output

        