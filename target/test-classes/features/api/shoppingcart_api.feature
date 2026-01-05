@api
Feature: Shopping Cart API

Background:
  Given user logs in via api

@smoke
Scenario: Login and generate token
  Then token should be generated

@regression
Scenario: Get all products
  When user gets all products via api
  Then products should be returned

@regression
Scenario: Get single product
  When user gets single product via api
  Then product details should be returned

@regression
Scenario: Add item to cart
  When user adds product to cart via api
  Then cart should be created

@regression
Scenario: Update cart quantity
  And user adds product to cart via api
  When user updates cart quantity via api
  Then cart should be updated

@regression
Scenario: Remove item from cart
  And user adds product to cart via api
  When user removes product from cart via api
  Then cart should be deleted
