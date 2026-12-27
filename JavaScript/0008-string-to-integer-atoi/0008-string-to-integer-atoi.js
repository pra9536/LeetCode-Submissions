/**
 * @param {string} s
 * @return {number}
 */
var myAtoi = function(s) {
     let res = 0;
    let i = 0;

    let sign = 1;

    for(i = 0; i<s.length; i++) {
        if(s.charAt(i) != ' ') break;
    }

    if(i == s.length) return 0;

    if(s.charAt(i) == '-') {
        sign = -1;
        i++;
    }
    else if(s.charAt(i) == '+') {
        i++;
    }

    for(; i<s.length; i++) {
        let ch = s.charAt(i);

        if(ch < '0' || ch > '9') break;

        let val = ch - '0';

        res = res * 10  +val;

        if(res * sign < -2147483648) return -2147483648;
        if(res * sign > 2147483647) return 2147483647;

    }

    return res * sign;
};