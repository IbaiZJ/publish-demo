# @ibaizj/lendit-pricing

Calculates the late fee of LendIt: 0.50 per day after 14 days, up to 10.00.

```js
const { lateFee } = require('@ibaizj/lendit-pricing');

lateFee(20); // 3
```
