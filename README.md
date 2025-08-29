Anagram Finder
AnagramFinder is a simple Java program that identifies and groups anagrams from a given input file.
Two words are considered anagrams if they contain the same letters but in a different order.
For example:
race ⇔ care ⇔ acre
The program reads words from a file and prints groups of anagrams on separate lines.
________________________________________
 Features
•	Reads words from an input file (one word per line).
•	Groups words into anagram sets using a hash-based approach.
•	Prints each set on one line (words separated by spaces).
•	Handles both lowercase and uppercase words (case-insensitive).
•	Easy to extend for larger datasets.
________________________________________
Input file (sample.txt)
act
cat
tree
race
care
acre
bee
listen
silent
enlist
google
gooegl
top
pot
opt

Output
act cat
acre care race
tree
bee
listen silent enlist
google gooegl
top pot opt

Requirements
•	I use Java 24
•	A text file with words to analyze (one word per line).
________________________________________
How to Run
1.	Clone the repository
2.	git clone https://github.com/<Adrianmail1>/AnagramFinder.git
3.	cd AnagramFinder
4.	Compile the program
5.	javac -d out src/AnagramFinder.java
6.	Run the program with the input file
7.	java -cp out AnagramFinder sample.txt
________________________________________ How It Works
1.	Each word is normalized (trimmed, converted to lowercase).
2.	The characters of the word are sorted alphabetically to create a unique key.
o	Example: "care" → "acer".
3.	Words with the same key are grouped together in a HashMap.
4.	The groups are printed, one per line.
________________________________________Design Decisions
•	Data structure:
A HashMap<String, List<String>> was chosen because:
o	Fast lookup (O(1) average time).
o	Natural grouping by sorted key.
•	Case-insensitivity:
Words are converted to lowercase to avoid treating "Cat" and "cat" as different.
•	Readability > Error Handling:
Since this is an internship task, code readability and clarity were prioritized over defensive coding.
________________________________________Scalability Considerations
•	For 10 million words:
o	The current HashMap solution works but may require more memory.
o	Consider using a streaming approach (process and flush results in chunks).
•	For 100 billion words:
o	A single machine is insufficient.
o	Use distributed computing (Hadoop / Spark) where words are partitioned across multiple nodes.
o	Each node groups partial results, then they are merged in a reduce step.
________________________________________
👨‍💻 Author
Adrian Cojocaru
•	🌍 Languages: English, Romanian, Italian, Russian
•	💼 Junior Java Developer – passionate about software development
•	🔗 LinkedIn
________________________________________

