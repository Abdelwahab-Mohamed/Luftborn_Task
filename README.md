This project implements an automated UI testing framework for eBay using Java + Selenium + TestNG following industry best practices.

The framework automates the following user flow:

Navigate to https://www.ebay.com/

Validate landing on the main page

Search for "mazda mx-5"

Validate search results

Print/log the number of results

Apply filter → Transmission → Manual

Validate filter is applied via URL parameter

Design Pattern used : Page Object Model ,Data Driven using JSON & Factory for driver initialization