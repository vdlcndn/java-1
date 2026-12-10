# ☕ Unit 01: Intro to Java (Kid-Friendly Guide!)

> **Para kanino ito?** Para sa kahit sinong gustong matuto ng Java — kahit 10 years old ka pa lang! Walang nakakalitong salita dito, puro madadaling paliwanag at halimbawa lang. 🚀

---

## 📚 Ano ang mga matututunan natin sa Unit 1?

1. **Lesson 1:** Programming Basics (Paano mag-isip ang computer?)
2. **Lesson 2:** A Glimpse of Java Programming (Saan galing ang Java at bakit siya sikat?)
3. **Lesson 3:** Creating and Running Java Programs (Paano gumawa ng unang Java program?)
4. **Lesson 4:** Classes, Interfaces, and Packages (Paano magtanong sa user at maglagay ng notes sa code?)

---

# 🟢 Lesson 1: Programming Basics

## 💻 Hardware vs. Software vs. Program

Isipin mo ang isang **robot** o **computer**:
- **Hardware:** Ito ang mga parte na **nahahawakan mo** — tulad ng screen, keyboard, mouse, at mismong computer box.
- **Program:** Ito ay isang **listahan ng mga utos** para sundin ng computer (parang recipe sa pagluluto!).
- **Software:** Ito ang tawag sa **lahat ng programs** na nagsasabi sa computer kung ano ang gagawin (tulad ng games, browser, at apps).

---

## 🗣️ Tatlong Klase ng Programming Languages

Hindi marunong mag-Tagalog o mag-English ang computer. Kailangan natin ng "translator" para magkaintindihan tayo!

| Klase | Paano ito isinusulat? | Madaling intindihin? |
| :--- | :--- | :--- |
| **1. Machine Language** | Puro `0` at `1` lang (binary). Ito ang natural na wika ng computer. | 😵 Sobrang hirap para sa tao! |
| **2. Assembly Language** | Gumagamit ng maiikling symbols o code words (mnemonics). Gumagamit ng **Assembler** para gawing `0` at `1`. | 🤔 Medyo mahirap pa rin. |
| **3. High-Level Language** | Gumagamit ng mga salitang parang English tulad ng `read`, `write`, at `add`! Gumagamit ng **Compiler** o **Interpreter** para isalin sa machine language. | 😄 Madali para sa tao! Dito kabilang ang **Java**! |

> **Tandaan:** Ang bawat high-level language ay may sariling **syntax** — parang grammar rules sa English o Filipino!

---

## 🐛 Debugging at Tatlong Klase ng Errors (Bugs!)

Kapag may mali sa code mo, ang tawag doon ay **bug**. Ang paghahanap at pag-aayos ng mga bug ay tinatawag na **Debugging**.

May **3 klase ng errors**:

1. **Syntax Error** (Mali sa grammar/typing)
   - Parang nakalimutan mong maglagay ng tuldok o panipi (`"`).
   - Madali itong makita kasi maglalagay ng **pulang guhit** ang editor mo!
   - *Halimbawa:*
     ```java
     System.out.println("This is a syntax error ); // Kulang ng closing " !
     ```

2. **Run-time Error** (Nag-crash habang tumatakbo)
   - Pinilit mong i-run ang program kahit may problema, kaya bigla itong huminto o nag-error habang tumatakbo.

3. **Logic Error** (Tumatakbo pero mali ang sagot!)
   - Walang pulang guhit at hindi nag-crash, pero **mali ang lumabas na resulta** dahil mali ang plano o math mo.
   - *Halimbawa:* Gusto mong i-check kung ang `1` ay **mas maliit** sa `2`, pero ang nilagay mo ay `>` (greater than):
     ```java
     System.out.println("Number 1 is less than number 2: ");
     System.out.println(1 > 2); // Lalabas ay "false" kahit dapat "true"!
     ```

---

## 🧱 Object-Oriented Programming (OOP)

Ang **OOP** ay isang paraan ng paggawa ng program na parang naglalaro ka ng **LEGO** o tumitingin sa totoong mundo. Lahat ng bagay ay ginagawa nating **Objects** para puwedeng gamitin ulit ang code at hindi paulit-ulit!

### 3 Mahahalagang Salita sa OOP:

1. **Object** — Isang bagay sa program na may **State** (katangian/impormasyon) at **Behavior** (ginagawa).
   - *Halimbawa (Aso / Dog):*
     - **State:** Pangalan, kulay, breed, gutom ba?
     - **Behavior:** Tumatahol (`bark`), humahabol ng bola (`fetch`), kumakawag ang buntot (`wag tail`).
2. **Method** — Ito ang tawag sa mga **aksyon** o **ginagawa** ng isang object (parang verbs!).
3. **Class** — Ito ang **blueprint** o **hulmahan** (parang cookie cutter!) kung saan ginagawa ang mga objects.
   - *Halimbawa:* Ang `Fish` class ay may blueprint na: *Name, Age, Breed, Gender*. Mula sa isang blueprint, makakagawa ka ng maraming isda tulad nina *Jops*, *Karen*, at *Fhiel*!

### 3 Powers (Design Principles) ng OOP:

- **1. Encapsulation (Pagtatago ng Detalye / "Capsule")**
  - Parang isang **remote control** o **kapsula**: pinipindot mo lang ang buttons sa labas, pero nakatago sa loob ang mga nakakalitong wires. Tinatawag din itong *information hiding*.
- **2. Polymorphism (Isang Utos, Iba-ibang Aksyon)**
  - Isang method o utos lang ang ibibigay mo, pero iba-iba ang gagawin depende kung sino ang gumagawa!
  - *Halimbawa:* Sabihin mong `"Magsalita!"` — ang aso ay tatahol, ang pusa ay magme-meow.
- **3. Inheritance (Mana-mana ng Katangian)**
  - Puwedeng magpasa ng katangian ang isang **Parent Class** (superclass) sa mga **Child Classes** (subclasses) para hindi ka na paulit-ulit mag-type ng code!
  - *Halimbawa:*
    - Ang `Vehicle` (Sasakyan) ay may **gulong**.
    - Ang `Bus`, `Motorcycle`, at `Car` ay **nagmamana** ng pagkakaroon ng gulong mula sa `Vehicle` (pero puwede silang magdagdag ng sariling rule: 2 gulong sa motor, 4 sa kotse).
    - Ang `School Bus` at `Electric Bus` ay galing naman sa `Bus`. Lahat ng `School Bus` ay `Vehicle`, pero hindi lahat ng `Vehicle` ay `School Bus`!

---

# 🟡 Lesson 2: A Glimpse of Java Programming

## 📖 Maikling Kuwento ng Java

- **1991:** Sinimulan nina **James Gosling** at ng team niya sa **Sun Microsystems** ang Java. Una nila itong ginawa para sa mga gamit sa bahay tulad ng **toaster at TV**!
- **1994:** Naisip nilang bagay pala ito sa internet! Gumawa sina Patrick Naughton at Jonathan Payne ng web browser na tinawag na **HotJava**.
- **1995:** Lumabas ang Java sa publiko at sinuportahan ng Netscape browser.
- **2006:** Ni-rename ang mga bersyon ng Java bilang **Java SE**, **Java EE**, at **Java ME**.

---

## ⭐ Bakit Sikat at Espesyal ang Java?

1. **Platform Independent ("Write Once, Run Anywhere"):** Isang beses ka lang magsusulat ng code, puwede na itong tumakbo sa Windows, Mac, o Linux!
2. **Simple:** Madaling isulat at i-debug.
3. **Object-Oriented:** Gumagamit ng Classes, Objects, Inheritance, Encapsulation, at Polymorphism.
4. **Robust:** Matibay at maaasahan.
5. **Distributed:** Kaya nitong makipag-usap sa iba pang computers sa network/internet.
6. **Dynamic:** Kayang mag-adjust sa nagbabagong environment.
7. **Secure:** Gumagamit ng encryption para ligtas ang data sa internet.
8. **Performance:** Gumagamit ng **Just-In-Time (JIT) compiler** para mabilis tumakbo.
9. **Multithreaded:** Kayang gumawa ng maraming gawain nang sabay-sabay sa iisang program!
10. **Interpreted:** Direkta nitong binabasa at pinapatakbo ang code gamit ang interpreter.

---

## ⚙️ Paano Tumatakbo ang Java? (JVM at Byte-Code)

Isipin mong nagsulat ka ng liham sa Java, at kailangan itong basahin ng kahit anong computer:

1. **Java Code (`.java`):** Ito ang code na isinulat mo.
2. **Java Byte-Code (`.class`):** Isinasalin ng compiler ang Java code mo sa **Byte-Code** — isang espesyal na gitnang wika na pare-pareho para sa lahat ng computers.
3. **Java Virtual Machine (JVM):** Ito ay parang **kunwaring computer** sa loob ng totoong computer mo. Ang **Interpreter** sa loob ng JVM ang nagbabasa ng Byte-Code at nagsasalin nito sa `0` at `1` para tumakbo sa screen mo!

---

## 🖥️ Mga Uri at Platforms ng Java

**Dalawang Klase ng Java Program:**
- **Application:** Regular na program na tumatakbo mismo sa computer mo.
- **Applet:** Maliit na program na nakalagay sa loob ng isang web page sa internet.

**Apat na Java Platforms (Saan ginagamit?):**
1. **Java Card:** Para sa maliliit na smart cards tulad ng **SIM cards** at **ATM cards**.
2. **Java ME (Micro Edition):** Para sa maliliit na gadgets na konti ang memory (lumang cellphones, MP4 players, PDAs).
3. **Java SE (Standard Edition):** Para sa mga regular na **desktop PCs, laptops, at servers** (ito ang gagamitin natin!).
4. **Java EE (Enterprise Edition):** Para sa malalaking kumpanya at malalaking internet servers.

---

# 🔵 Lesson 3: Creating and Running Java Programs

May dalawang paraan para gumawa ng Java program: gamit ang **Notepad + Command Prompt**, o gamit ang **Eclipse IDE** (isang all-in-one coding app).

## 🛠️ Paraan 1: Gamit ang Notepad at Command Prompt (Terminal)

1. Gumawa ng folder sa `C:\` at pangalanan itong `workspace`.
2. I-set ang **Environment Variables** sa Windows (parang pagbibigay ng address sa Windows kung saan nakatago ang Java tools mo):
   - `JAVA_HOME` = folder kung saan naka-install ang JDK mo (hal. `C:\Program Files\Java\jdk...`)
   - `PATH` = `;%JAVA_HOME%\bin`
   - `CLASSPATH` = `%JAVA_HOME%\jre\lib\rt.jar;%JAVA_HOME%\lib\tools.jar;c:\workspace;.`
3. Buksan ang **Notepad**, i-type ito, at i-save sa `C:\workspace` bilang **`HelloWorld.java`**:
   ```java
   /*
   A Java Program that prints a string to the screen.
   */
   //defines a class named HelloWorld
   public class HelloWorld
   {
       public static void main(String[] args)
       {
           /*This statement prints
           the string "Hello World!!!" to the screen.*/
           System.out.print("Hello World!!!");
       }
   }
   ```
4. Buksan ang **Command Prompt**, pumunta sa `C:\workspace`, at i-type ang dalawang utos na ito:
   - **I-compile muna** (gagawing Byte-Code `.class` file):
     ```bash
     javac HelloWorld.java
     ```
   - **I-run na!** (ipapakita ang output):
     ```bash
     java HelloWorld
     ```
   - Output: `Hello World!!!` 🎉

---

## 🚀 Paraan 2: Gamit ang Eclipse IDE

Ang **IDE (Integrated Development Environment)** ay parang **all-in-one art kit** para sa mga programmers. May lugar na para mag-type ng code, mag-check ng errors, at mag-run ng program!

**Mga Hakbang sa Eclipse:**
1. Buksan ang **Eclipse** at piliin ang workspace folder (`C:\workspace`).
2. Gumawa ng Project: `File` → `New` → `Java Project` → pangalanan ng `FirstProject` → `Finish`.
3. Gumawa ng Package (folder ng code): `File` → `New` → `Package` → pangalanan ng `displayHello` → `Finish`.
4. Gumawa ng Class: `File` → `New` → `Class` → pangalanan ng `HelloWorld` → `Finish`.
5. I-type ang code sa loob ng class at pindutin ang **`Ctrl + F11`** (o `Run`) para makita ang sagot sa **Console** window!

---

## 🔍 Anatomy of a Java Program (Mga Parte ng Code)

Tingnan natin ang bawat parte ng isang simpleng Java program:

```java
public class HelloWorld {                       // 1. CLASS (Ang Kahon)
    public static void main(String[] args) {    // 2. MAIN METHOD (Ang Start Button)
        System.out.println("Hello World");      // 3. STATEMENT (Ang Utos)
    }
}
```

1. **Class (`public class HelloWorld { ... }`):**
   - Ito ang pinakalabas na kahon ng program. Dapat **kapareho** ng pangalan ng file (`HelloWorld.java`)!
   - Laging may ka-partner na **curly braces `{ }`** para malaman kung saan nagsisimula at nagtatapos ang kahon.
2. **Main Method (`public static void main(String[] args) { ... }`):**
   - Ito ang **"START HERE"** button ng Java! Lahat ng code sa loob ng `{ }` nito ang babasahin at gagawin ng computer.
   - Mapapansin mong naka-**indent** (nakausog pakanan) ito para madaling makita na nasa loob ito ng class.
3. **Statements (`System.out.println("Hello World");`):**
   - Ito ang bawat linya ng utos.
   - Binabasa ng computer mula **taas pababa**.
   - **Laging nagtatapos sa semicolon `;`** (ito ang tuldok ng Java!).

---

# 🟣 Lesson 4: Classes, Interfaces, and Packages

## 📦 Ano ang pinagkaiba nila?

- **Class:** Pinagsasama ang data (impormasyon) at operations (aksyon) sa isang blueprint.
- **Interface:** Parang isang **to-do list** ng mga pangalan ng methods (aksyon) na dapat gawin ng isang class. Hindi pa nakasulat dito kung *paano* gagawin — ang class na gagamit nito ang bahalang magsulat!
- **Package:** Parang **folder** sa computer mo na nag-oorganize ng mga magkakaugnay na classes at interfaces para hindi magkabuhol-buhol o magkapareho ang pangalan.

---

## ⌨️ Paano Magtanong sa User (Keyboard Input) gamit ang `Scanner`

Kung gusto mong makipag-usap ang program mo sa user (halimbawa, itanong ang pangalan at edad niya), gamitin ang **`Scanner`** class!

Una, kailangan mong i-import ito sa pinakataas ng code mo:
```java
import java.util.Scanner; // O kaya: import java.util.*;
```

Tapos, gumawa ng `Scanner` sa loob ng `main`:
```java
Scanner scan = new Scanner(System.in);
```

### Mga Puwedeng Gamiting Methods ng `Scanner`:

| Method | Ano ang binabasa? |
| :--- | :--- |
| `nextInt()` | Buong numero (`int`, hal. `10`, `15`) |
| `nextDouble()` | Numerong may decimal (`double`, hal. `3.14`) |
| `nextFloat()` | Numerong may decimal (`float`) |
| `nextBoolean()` | `true` o `false` |
| `nextByte()`, `nextShort()`, `nextLong()` | Iba pang klase ng buong numero |
| `next()` | Isang salita lang (humihinto kapag may space!) |
| `nextLine()` | Buong linya ng text (**kasama ang spaces!**) |

### Halimbawa:
```java
import java.util.Scanner;

public class MyJavaProgram {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = scan.nextInt();

        System.out.print("Enter your name: ");
        String name = scan.next();

        // Ang + sign ay nagdudugtong ng mga salita at variables!
        System.out.println("My name is " + name + " and I am " + age + " year/s old");
    }
}
```

> ⚠️ **Bantay-Salakay Tip (`nextLine()` Trap!):**
> Kapag gumamit ka ng `nextInt()` tapos sinundan mo agad ng `nextLine()`, minsan **nilalampasan** nito ang `nextLine()`! Bakit? Kasi naiiwan yung pagpindot mo ng `Enter` key!
> **Solusyon:** Unahin ang `nextLine()` bago ang `nextInt()`, o gumawa ng pangalawang `Scanner` (hal. `Scanner sc = new Scanner(System.in);`) para sa `nextLine()`.

---

## 📥 Isa Pang Paraan ng Input: `BufferedReader`

Puwede ring gumamit ng **`BufferedReader`** (galing sa `java.io` package):
- `read()` — nagbabasa ng isang character lang.
- `readLine()` — nagbabasa ng isang buong linya ng text.

Kailangan lang nitong mag-import ng `java.io.BufferedReader`, `java.io.InputStreamReader`, at `java.io.IOException`, at maglagay ng `throws IOException` sa tabi ng `main(...)` (o gumamit ng `try-catch`).

---

## 📝 Comments sa Java (Mga Notes na Hindi Binabasa ng Computer)

Ang **comments** ay notes para sa mga tao lang — **binabalewala ito ng Java** kapag pinapatakbo ang program!

1. **Single-Line Comment:** Gumagamit ng `//` para sa isang linya.
   ```java
   // defines a class named HelloWorld
   ```
2. **Multi-Line (Block) Comment:** Gumagamit ng `/*` sa simula at `*/` sa dulo para sa maraming linya.
   ```java
   /*
      A Java Program that prints
      a string to the screen
   */
   ```

---

## 🔬 Bonus: Hati-hatiin Natin ang `System.out.print(...)`!

Sa dulo ng lesson, ito ang sikreto sa likod ng paborito nating pang-print sa Java:

```java
System.out.print("Java Programming is fun!");
```

- `System` → **Class**
- `out` → **Object**
- `.` → **Dot** (parang tulay na nagkokonekta)
- `print` → **Method** (ang aksyon na mag-print)
- `("Java Programming is fun!")` → **String literal / Argument** (ang ipapaprint)
- `;` → **Terminator** (ang tuldok na nagsasabing tapos na ang utos!)

---

🎉 **Congratulations!** Tapos mo na ang **Unit 01: Intro to Java**! Ngayon alam mo na kung paano mag-isip ang computer, paano gumawa ng unang Java program, at paano makipag-usap sa user gamit ang keyboard input. Keep coding! 💻✨
