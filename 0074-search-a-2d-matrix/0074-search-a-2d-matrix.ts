function searchMatrix(matrix: number[][], target: number): boolean {
    var m = matrix.length, n = matrix[0].length;
    var l = 0, h = m*n-1;
    while(l<=h){
        var mid = Math.floor((l+h)/2);
        var i = Math.floor(mid / n);
        var j = mid%n;
        if(matrix[i][j] == target){
            return true;
        }
        else if( matrix[i][j] < target ){
            l = mid+1;
        }
        else h = mid-1;
    }
    return false;
};