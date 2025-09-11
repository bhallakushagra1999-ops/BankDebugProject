-----------------------CLONE THIS PROJECT AND TRY TO RESOLVE BUGS----------------------------
Fix Account.deposit() so negative deposits are not allowed.

Fix Account.withdraw() so overdraft is correctly checked (amount > balance).

Fix Bank.transfer() so negative transfers are not allowed.

Fix Customer.getTotalBalance() to correctly sum all accounts.

Fix BankUtils.richestCustomer() so it always returns the true richest customer, even if some accounts have 0 or negative balances.

(Optional) Add exception handling in Main so program doesn’t crash on invalid operations. 
