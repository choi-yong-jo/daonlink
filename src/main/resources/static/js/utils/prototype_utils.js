/**
 * prototype Utils
 * 2025-02-27
 */

/**
 * LPAD 적용
 * @param len
 * @param padStr
 */
String.prototype.lpad = function ( len, padStr )
{
    let val = this;
    return do_utils.lpad( val, len, padStr );
}

/**
 * RPAD 적용
 * @param len
 * @param padStr
 */
String.prototype.rpad = function ( len, padStr )
{
    let val = this;
    return do_utils.rpad( val, len, padStr );
}