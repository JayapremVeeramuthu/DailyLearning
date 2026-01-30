/*

Regular expression in java are use to define search patterns for validating finding and
manipulating text 

java's building java.util.regex package provides the core classes 
1.pattern 
2.matcher
3.PatternSyntaxException

pattern :

represents a compile regular expression , created using pattern.compile (string regex)

matcher :

Pattern.matches()

an engine to perform match operation all the character sequence , created from the pattern
object's matcher method

PatternSyntaxException:

An Exception indicating a syntax error in a regex pattern 

Example : 

E-mail vaidation
Mobile number format checking 
Username 
Url validation
Log File analysis 
Searching words and Documents
File extention validatioon           


Regex  = Pattern matching language

used to search ,  validate   

Basic Regex syntax;

Character Classes :
[abc]
[^abc]
[a-z]
[0-9]

Predefined character classes :
\\d digit (0-9)
\\D 
\\w word character
\\W non word 
\\s white space 
\\S non white space 


Quantifiers 

* 0 or more whole number
+ 1 or more natural number
? 0 or 1 
{n} exactly n 
{n,} n or more 

{n,m} a range between n and m 


*/