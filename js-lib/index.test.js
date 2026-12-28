'use strict';

const assert = require('node:assert/strict');
const { test } = require('node:test');

const { lateFee } = require('./index.js');

test('the first 14 days are free', () => {
  assert.equal(lateFee(0), 0);
  assert.equal(lateFee(14), 0);
});

test('each late day costs 50 cents', () => {
  assert.equal(lateFee(15), 0.5);
  assert.equal(lateFee(20), 3);
  assert.equal(lateFee(33), 9.5);
});

test('the fee is never higher than 10', () => {
  assert.equal(lateFee(34), 10);
  assert.equal(lateFee(100), 10);
});
