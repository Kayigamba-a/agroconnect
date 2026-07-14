# AgroConnect MVC

## Dependency Management

## Admin login test
- Phone: `0783006224`
- Password: `admin123`
- Role: `ADMIN`

## What was fixed
- database connection now points to `agrimarket`
- login works with the sample admin user above
- admin can add any user role from the dashboard
- admin can still approve or suspend pending users
- seed SQL matches the full schema

## changes that need to be made:


prices need to be updatable and editable in both market oversight and government and flagable
and in admin i need to be able to suspend a user and make it go back to pending, 
## to run
java -cp ".\build;.\mysql-connector-j-8.0.33.jar" agroconnect.Main