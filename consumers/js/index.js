'use strict';

const { lateFee } = require('@ibaizj/lendit-pricing');
const { version } = require('@ibaizj/lendit-pricing/package.json');

console.log(`version ${version}: the fee after 20 days is ${lateFee(20).toFixed(2)}`);
