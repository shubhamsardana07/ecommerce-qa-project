# Manual Test Cases – Login

**Pre-condition (all):** Browser open at https://www.saucedemo.com. Valid user `standard_user` / `secret_sauce`.

| ID | Title | Steps | Test data | Expected result | Priority | Automated |
|---|---|---|---|---|---|---|
| TC_LOGIN_001 | Valid login | 1. Enter username 2. Enter password 3. Click Login | standard_user / secret_sauce | Products page opens | High | Yes |
| TC_LOGIN_002 | Locked-out user | Enter credentials, click Login | locked_out_user / secret_sauce | Error: "Epic sadface: Sorry, this user has been locked out." | High | Yes |
| TC_LOGIN_003 | Wrong password | Enter credentials, click Login | standard_user / wrong_password | Error: username and password do not match any user | High | Yes |
| TC_LOGIN_004 | Unknown user | Enter credentials, click Login | unknown_user / secret_sauce | Error: username and password do not match any user | Medium | Yes |
| TC_LOGIN_005 | Empty username | Leave username blank, enter password, click Login | "" / secret_sauce | Error: "Username is required" | Medium | Yes |
| TC_LOGIN_006 | Empty password | Enter username, leave password blank, click Login | standard_user / "" | Error: "Password is required" | Medium | Yes |
| TC_LOGIN_007 | Logout | Log in, open menu, click Logout | standard_user | Login page shown | Medium | Yes |
| TC_LOGIN_008 | Password is masked | Type in password field | any | Characters shown as dots | Low | No |
| TC_LOGIN_009 | Direct URL access without login | Open /inventory.html without logging in | – | Redirected to login with an access error | High | No |
| TC_LOGIN_010 | Error message can be dismissed | Trigger an error, click the X | – | Error disappears | Low | No |
