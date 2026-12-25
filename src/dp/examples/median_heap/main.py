import heapq


def median(arr:list[int]) -> int:
    maximun_left:list[int] = []
    maximun_right:list[int] = []
    

    for x in arr:
        if not maximun_left or x <= -maximun_left[0]:
            heapq.heappush(maximun_left, -x)
        else:
            heapq.heappush(maximun_right, x)

        if len(maximun_left) > len(maximun_right):
            heapq.heappush(maximun_right, -heapq.heappop(maximun_left))
        elif len(maximun_right) > len(maximun_left):
            heapq.heappush(maximun_left, -heapq.heappop(maximun_right))
            

    if len(maximun_left) > len(maximun_left):
        return -maximun_left[0]

    return (-maximun_left[0] + maximun_right[0])//2




if __name__ == "__main__":
    print("Median: {}".format(median([3, 4, 1, 6, 7, 4, 8, 2, 8, 4, 5])))
    print("Median: {}".format(median([2, 6, 2, 8, 9, 4, 7, 11, 4, 13])))