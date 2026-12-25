/**
 * @param {number} numRows
 * @return {number[][]}
 */

var generate = function(numRows) {
    let arr = [];
    for(let i = 0; i < numRows; i++) {
        let nestArr = new Array(i + 1).fill(1);
        arr.push(nestArr);
    }

    for(let i = 2; i < arr.length; i++) {
        for(let j = 1; j < arr[i].length - 1; j++) {
            arr[i][j] = arr[i - 1][j - 1] + arr[i - 1][j];
        }
    }

    return arr;
};
