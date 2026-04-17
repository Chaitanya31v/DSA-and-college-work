function counter(a) {

    let count = 1;

    if (a == 0)
        count++;

    function inner(b) {

        console.log(count)
        count++;

        if (b == 0)
            return count;

        return inner();
    } }