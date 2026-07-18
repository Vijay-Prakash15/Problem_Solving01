Question 2: Thumb Tiredness (Keypad Message Decoding)
Problem Statement

A mobile phone uses the traditional numeric keypad where multiple letters are mapped to the same key.

The keypad mapping is:

2 -> ABC
3 -> DEF
4 -> GHI
5 -> JKL
6 -> MNO
7 -> PQRS
8 -> TUV
9 -> WXYZ

Typing a character requires pressing its key multiple times.

For example:

A → 1 press
B → 2 presses
C → 3 presses
S → 4 presses

The thumb gets tired according to the total number of key presses required.

Given a message consisting only of uppercase English letters, determine the total thumb tiredness, i.e., the total number of key presses needed to type the message.

Spaces (if present) require one key press.

Input Format
A single string S representing the message.
Output Format

Print the total number of key presses required.

Constraints
1 ≤ |S| ≤ 10^5
S contains uppercase English letters and spaces only.
Sample Input
HELLO
Sample Output
13
Explanation
H → 2
E → 2
L → 3
L → 3
O → 3

Total = 2+2+3+3+3 = 13




Method 1 (Recommended): Frequency/Mapping Array

Ek int[] press = new int[26] banao jisme har letter ke liye required presses store kar do.

int[] press = {
    1,2,3,      // A B C
    1,2,3,      // D E F
    1,2,3,      // G H I
    1,2,3,      // J K L
    1,2,3,      // M N O
    1,2,3,4,    // P Q R S
    1,2,3,      // T U V
    1,2,3,4     // W X Y Z
};

Access:

char ch = 'F';
System.out.println(press[ch - 'A']);   // 3

String ke liye:

int ans = 0;

for(char ch : s.toCharArray()){
    if(ch == ' ')
        ans++;
    else
        ans += press[ch - 'A'];
}
Time: O(n)
Space: O(1)
Method 2: HashMap
HashMap<Character, Integer> map = new HashMap<>();

map.put('A',1);
map.put('B',2);
map.put('C',3);
...
map.put('Z',4);

Ye bhi sahi hai, lekin unnecessary hai kyunki characters continuous hain.

Method 3: Keypad String Traversal
String[] keys = {
    "ABC",
    "DEF",
    "GHI",
    "JKL",
    "MNO",
    "PQRS",
    "TUV",
    "WXYZ"
};

Har character ke liye search karo ki kis string me hai aur uska index + 1 answer me add kar do.

for(char ch : s.toCharArray()){
    if(ch == ' '){
        ans++;
        continue;
    }

    for(String key : keys){
        int idx = key.indexOf(ch);
        if(idx != -1){
            ans += idx + 1;
            break;
        }
    }
}

Ye readable hai, lekin har character ke liye 8 groups search honge.

Time: O(8 × n) ≈ O(n)

Method 4: Mathematical (Not Recommended)

ASCII aur keypad groups dekhkar formula banane ki koshish kar sakte ho, lekin PQRS aur WXYZ me 4 letters hone ki wajah se conditions complicated ho jati hain.