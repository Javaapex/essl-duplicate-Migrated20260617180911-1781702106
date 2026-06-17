# Instructions

- Following Playwright test failed.
- Explain why, be concise, respect Playwright best practices.
- Provide a snippet of code with the fix, if possible.

# Test info

- Name: functional.spec.ts >> Submit empty form on /register shows validation error
- Location: functional.spec.ts:61:5

# Error details

```
Test timeout of 30000ms exceeded.
```

```
Error: locator.click: Test timeout of 30000ms exceeded.
Call log:
  - waiting for locator('input[type=submit], button[type=submit]')

```

# Page snapshot

```yaml
- generic [ref=e5]:
  - heading "Registration" [level=2] [ref=e6]
  - textbox "Firstname" [ref=e8]
  - textbox "Lastname" [ref=e10]
  - textbox "Email" [ref=e12]
  - textbox "Password" [ref=e14]
  - textbox [ref=e16]:
    - /placeholder: Birthdate
  - textbox "Phone" [ref=e18]
  - textbox "Address" [ref=e20]
  - button "Register" [ref=e21] [cursor=pointer]
  - paragraph [ref=e23]:
    - text: Already have an account?
    - link "Login here" [ref=e24] [cursor=pointer]:
      - /url: /
```

# Test source

```ts
  1  | import { test, expect } from '@playwright/test';
  2  | 
  3  | const baseUrl = process.env.BASE_URL || 'http://localhost:60133';
  4  | 
  5  | test.describe('Home Page', () => {
  6  |   test.beforeEach(async ({ page }) => {
  7  |     await page.goto(`${baseUrl}/`);
  8  |   });
  9  | 
  10 |   test('/ displays heading Sign in to your account page renders correctly', async ({ page }) => {
  11 | await expect(page.locator('text=Sign in to your account')).toBeVisible();
  12 |   });
  13 | 
  14 |   test('form submission works correctly', async ({ page }) => {
  15 | await page.locator('[placeholder="Enter email"]').fill('test@example.com');
  16 | await page.locator('[placeholder="Enter password"]').fill('TestPassword123!');
  17 | await page.locator('button:has-text("Login"), input[type=submit], button[type=submit]').click();
  18 | await expect(page.locator('text=500')).toBeHidden();
  19 | await expect(page.locator('text=Exception')).toBeHidden();
  20 |   });
  21 | });
  22 | test('Submit empty form on / shows validation error', async ({ page }) => {
  23 |   const response = await page.goto(`${baseUrl}/`);  
  24 |   expect(response).not.toBeNull();  
  25 |   expect(response!.status()).toBeLessThan(500);
  26 | await page.locator('input[type=submit], button[type=submit]').click();
  27 | await expect(page.locator('text=500 Internal Server Error')).toBeHidden();
  28 | await expect(page.locator('text=NullPointerException')).toBeHidden();
  29 | await expect(page.locator('body')).toBeVisible();
  30 | });
  31 | test('Verify /profile displays heading Profile Information', async ({ page }) => {
  32 |   const response = await page.goto(`${baseUrl}/profile`);  
  33 |   expect(response).not.toBeNull();  
  34 |   expect(response!.status()).toBeLessThan(500);
  35 | await expect(page.locator('text=Profile Information')).toBeVisible();
  36 | });
  37 | test.describe('Register Page', () => {
  38 |   test.beforeEach(async ({ page }) => {
  39 |     await page.goto(`${baseUrl}/register`);
  40 |   });
  41 | 
  42 |   test('/register displays heading Registration page renders correctly', async ({ page }) => {
  43 | await expect(page.locator('text=Registration')).toBeVisible();
  44 |   });
  45 | 
  46 |   test('form submission works correctly', async ({ page }) => {
  47 | await page.locator('[placeholder="Firstname"]').fill('Firstname');
  48 | await page.locator('[placeholder="Lastname"]').fill('Lastname');
  49 | await page.locator('[placeholder="Email"]').fill('test@example.com');
  50 | await page.locator('[placeholder="Password"]').fill('TestPassword123!');
  51 | await page.locator('[placeholder="Birthdate"]').fill('2026-01-15');
  52 | await page.locator('[placeholder="Phone"]').fill('Phone');
  53 | await page.locator('[placeholder="Address"]').fill('Address');
  54 | await page.locator('button:has-text("Register"), input[type=submit], button[type=submit]').click();
  55 | await expect(page.locator('text=500')).toBeHidden();
  56 | await expect(page.locator('text=Exception')).toBeHidden();
  57 | await expect(page.locator('a[href*=\'/\']')).toBeVisible();
  58 | await expect(page.locator('a[href*=\'/\']')).toBeVisible();
  59 |   });
  60 | });
  61 | test('Submit empty form on /register shows validation error', async ({ page }) => {
  62 |   const response = await page.goto(`${baseUrl}/register`);  
  63 |   expect(response).not.toBeNull();  
  64 |   expect(response!.status()).toBeLessThan(500);
> 65 | await page.locator('input[type=submit], button[type=submit]').click();
     |                                                               ^ Error: locator.click: Test timeout of 30000ms exceeded.
  66 | await expect(page.locator('text=500 Internal Server Error')).toBeHidden();
  67 | await expect(page.locator('text=NullPointerException')).toBeHidden();
  68 | await expect(page.locator('body')).toBeVisible();
  69 | });
  70 | 
```