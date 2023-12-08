package club.apequest.utils;

import club.apequest.data.Question;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DummyData {

    public List<Question> getDummyQuestions() {

        List<Question> questions = new ArrayList<>();

        // Question 1
        Question _1 = new Question();
        _1.setQuestionNumber(1);
        _1.setText("What is a blockchain?");
        _1.setOptions(Arrays.asList("A decentralized digital ledger", "A centralized database", "A type of cryptocurrency", "A social media platform"));
        _1.setCorrectAnswers(Arrays.asList("A decentralized digital ledger"));
        _1.setCategory("Blockchain");
        _1.setExplanation("A blockchain is a decentralized, distributed ledger that records transactions across multiple computers.");
        _1.setTimeLimitInSeconds(15);
        _1.setImageUrl("https://media.istockphoto.com/id/935705246/photo/diagonal-chain-a-blockchain-concept-gray-closeup.jpg?s=1024x1024&w=is&k=20&c=nyD0ZfibYx3paEbCV_DGGWd6TM82QExsB8wmocVOaJM=");
        _1.setLastQuestion(false);
        questions.add(_1);

        // Question 2
        Question _2 = new Question();
        _2.setQuestionNumber(2);
        _2.setText("What is a block in blockchain? ");
        _2.setOptions(Arrays.asList("A single computer in the network", "A collection of data containing transactions", "A type of cryptocurrency", "A social media platform"));
        _2.setCorrectAnswers(Arrays.asList("A collection of data containing transactions"));
        _2.setCategory("Blockchain");
        _2.setExplanation("A block in a blockchain is a container holding a set of verified transactions, forming a chain with other blocks, ensuring secure and unchangeable data storage.");
        _2.setTimeLimitInSeconds(15);
        _2.setImageUrl("https://www.stockvault.net/data/2019/02/12/260102/preview16.jpg");
        _2.setLastQuestion(false);

        questions.add(_2);

        // Question 3
        Question _3 = new Question();
        _3.setQuestionNumber(3);
        _3.setText("How does blockchain achieve security?");
        _3.setOptions(Arrays.asList("Through physical security measures", "Through cryptographic hash functions and consensus mechanisms", "Through centralized control", "Through data encryption"));
        _3.setCorrectAnswers(Arrays.asList("Through cryptographic hash functions and consensus mechanisms"));
        _3.setCategory("Blockchain");
        _3.setExplanation("Blockchain achieves security through cryptographic methods, including hash functions and consensus protocols, ensuring the integrity and immutability of data.");
        _3.setTimeLimitInSeconds(15);
        _3.setImageUrl("https://images.pexels.com/photos/60504/security-protection-anti-virus-software-60504.jpeg?auto=compress&cs=tinysrgb&w=1260&h=750&dpr=2");
        _3.setLastQuestion(false);

        questions.add(_3);

        // Question 4
        Question _4 = new Question();
        _4.setQuestionNumber(4);
        _4.setText("What is the role of miners in blockchain?");
        _4.setOptions(Arrays.asList("Verifying transactions and adding them to the blockchain", "Recording transactions on a central server", "Creating new cryptocurrencies", "Approving government regulations"));
        _4.setCorrectAnswers(Arrays.asList("Verifying transactions and adding them to the blockchain"));
        _4.setCategory("Blockchain");
        _4.setExplanation("Miners verify and add transactions to the blockchain by solving complex mathematical puzzles, ensuring the network's security and integrity.");
        _4.setTimeLimitInSeconds(15);
        _4.setImageUrl("https://sectigostore.com/blog/wp-content/uploads/2020/10/what-is-crypto-mining-cryptomining-farm.jpg");
        _4.setLastQuestion(false);
        questions.add(_4);

        // Question 5
        Question _5 = new Question();
        _5.setQuestionNumber(5);
        _5.setText("What are smart contracts?");
        _5.setOptions(Arrays.asList("Paper-based contracts", "Self-executing contracts with terms written into code", "Contracts that require multiple signatures", "Contracts managed by a central authority"));
        _5.setCorrectAnswers(Arrays.asList("Self-executing contracts with terms written into code"));
        _5.setCategory("Blockchain");
        _5.setExplanation("Smart contracts are automated contracts that execute and enforce themselves based on predefined conditions coded into the blockchain.");
        _5.setTimeLimitInSeconds(15);
        _5.setImageUrl("https://images.ctfassets.net/0idwgenf7ije/N3UJY3zO8yqZHdjSdBjli/16cda018d3492ae1c00d2631db7bd0d8/Gemini-What_Are_Smart_Contracts_.png?fm=webp&w=1024&q=100");
        _5.setLastQuestion(false);
        questions.add(_5);

        // Question 6
        Question _6 = new Question();
        _6.setQuestionNumber(6);
        _6.setText("How does blockchain ensure transparency?");
        _6.setOptions(Arrays.asList("By limiting access to certain participants", "By providing all participants access to the same information", "By encrypting data", "By using centralized control"));
        _6.setCorrectAnswers(Arrays.asList("By providing all participants access to the same information"));
        _6.setCategory("Blockchain");
        _6.setExplanation("Blockchain ensures transparency by allowing all participants to access and verify the same information, maintaining a shared and immutable record.");
        _6.setTimeLimitInSeconds(15);
        _6.setImageUrl("https://media.licdn.com/dms/image/D4E12AQEpFtHs9mwrPQ/article-cover_image-shrink_720_1280/0/1686514927974?e=2147483647&v=beta&t=_Q6PzfqTpEX4_tHkadgVRrezGU9xmYA8gghbpL8ndxE");
        _6.setLastQuestion(false);
        questions.add(_6);

        // Question 7
        Question _7 = new Question();
        _7.setQuestionNumber(7);
        _7.setText("What is a public blockchain?");
        _7.setOptions(Arrays.asList("A network with restricted access", "A decentralized network where anyone can participate", "A blockchain controlled by a single entity", "A private blockchain"));
        _7.setCorrectAnswers(Arrays.asList("A decentralized network where anyone can participate"));
        _7.setCategory("Blockchain");
        _7.setExplanation("A public blockchain is open to anyone, allowing participation, transparency, and verification by all network nodes.");
        _7.setTimeLimitInSeconds(15);
        _7.setImageUrl("https://www.blockchains-expert.com/wp-content/uploads/2017/12/Untitled-design-4-1.jpg");
        _7.setLastQuestion(false);
        questions.add(_7);

        // Question 8
        Question _8 = new Question();
        _8.setQuestionNumber(8);
        _8.setText("What distinguishes blockchain from a traditional database?");
        _8.setOptions(Arrays.asList("Centralized, modifiable, and distributed", "Decentralized, immutable, and distributed", "Decentralized, modifiable, and centralized", "Immutable, centralized, and modifiable"));
        _8.setCorrectAnswers(Arrays.asList("Decentralized, immutable, and distributed"));
        _8.setCategory("Blockchain");
        _8.setExplanation("Blockchain is decentralized, immutable, and distributed, ensuring data integrity, transparency, and security, unlike traditional databases.");
        _8.setTimeLimitInSeconds(15);
        _8.setImageUrl("https://imgs.search.brave.com/eHU-0n_z15-OUYROwOp6xA8CrIuSiCQ-ndiNobmKddY/rs:fit:860:0:0/g:ce/aHR0cHM6Ly9ibG9j/a2NoYWluZ3VydWpp/LmNvbS93cC1jb250/ZW50L3VwbG9hZHMv/MjAyMi8wMy9kaWZm/ZXJlbmNlcy1iZXR3/ZWVuLWJsb2NrY2hh/aW4tYW5kLXRyYWRp/dGlvbmFsLWRhdGFi/YXNlcy5qcGc");
        _8.setLastQuestion(false);
        questions.add(_8);

        // Question 9
        Question _9 = new Question();
        _9.setQuestionNumber(9);
        _9.setText("What is a fork in blockchain?");
        _9.setOptions(Arrays.asList("A tool for mining", "A divergence in the blockchain protocol", "A method of encryption", "A type of consensus mechanism"));
        _9.setCorrectAnswers(Arrays.asList("A divergence in the blockchain protocol"));
        _9.setCategory("Blockchain");
        _9.setExplanation("A fork in blockchain occurs when there is a split or divergence in the protocol, resulting in two separate paths due to a change in the rules.");
        _9.setTimeLimitInSeconds(15);
        _9.setImageUrl("https://images.ctfassets.net/q5ulk4bp65r7/7p2bRaTZ4zasc2Y0fDuzKR/4b8a2d04fb65f3521037123d7bb4fa07/Learn_Illustration_What_is_a_Fork.jpg?w=768&fm=png");
        _9.setLastQuestion(false);
        questions.add(_9);

        // Question 10
        Question _10 = new Question();
        _10.setQuestionNumber(10);
        _10.setText("What are the potential applications of blockchain technology beyond cryptocurrencies?");
        _10.setOptions(Arrays.asList("Limited to financial services", "Supply chain management, healthcare, voting systems, intellectual property protection, and more", "Only useful for secure payments", "Primarily for gaming platforms"));
        _10.setCorrectAnswers(Arrays.asList("Supply chain management, healthcare, voting systems, intellectual property protection, and more"));
        _10.setCategory("Blockchain");
        _10.setExplanation("Blockchain has diverse applications, including supply chain management, healthcare data security, voting integrity, and protecting intellectual property, beyond just financial uses.");
        _10.setTimeLimitInSeconds(15);
        _10.setImageUrl("https://builtin.com/cdn-cgi/image/f=auto,quality=80,width=752,height=435/https://builtin.com/sites/www.builtin.com/files/styles/byline_image/public/2023-03/blockchain-applications.jpg");
        _10.setLastQuestion(true);
        questions.add(_10);

        return questions;
    }
}
