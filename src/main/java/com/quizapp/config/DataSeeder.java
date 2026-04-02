package com.quizapp.config;

import com.quizapp.model.Question;
import com.quizapp.model.Role;
import com.quizapp.model.User;
import com.quizapp.repository.QuestionRepository;
import com.quizapp.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class DataSeeder {

    @Bean
    public CommandLineRunner initData(QuestionRepository questionRepository, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            // Seed default admin if missing
            if (userRepository.count() == 0 || !userRepository.existsByEmail("admin@quizapp.com")) {
                User admin = new User();
                admin.setName("Default Admin");
                admin.setEmail("admin@quizapp.com");
                admin.setPassword(passwordEncoder.encode("admin")); // Ensure simple admin password
                admin.setRole(Role.ADMIN);
                userRepository.save(admin);
            }

            if (questionRepository.count() < 40) {
                List<Question> questions = new ArrayList<>();
                // 10 General Questions
                questions.add(createQuestion("General", "EASY", "What is the capital of France?", "Berlin", "Madrid", "Paris", "Rome", "Paris"));
                questions.add(createQuestion("General", "EASY", "How many continents are there?", "5", "6", "7", "8", "7"));
                questions.add(createQuestion("General", "MEDIUM", "What is the longest river in the world?", "Amazon", "Nile", "Yangtze", "Mississippi", "Nile"));
                questions.add(createQuestion("General", "EASY", "Who wrote 'Romeo and Juliet'?", "Charles Dickens", "William Shakespeare", "Jane Austen", "Mark Twain", "William Shakespeare"));
                questions.add(createQuestion("General", "MEDIUM", "What is the largest ocean on Earth?", "Atlantic Ocean", "Indian Ocean", "Arctic Ocean", "Pacific Ocean", "Pacific Ocean"));
                questions.add(createQuestion("General", "HARD", "How many bones are in the adult human body?", "206", "205", "201", "208", "206"));
                questions.add(createQuestion("General", "MEDIUM", "Which element has the chemical symbol 'O'?", "Gold", "Oxygen", "Osmium", "Oganesson", "Oxygen"));
                questions.add(createQuestion("General", "EASY", "What is the hardest natural substance on Earth?", "Gold", "Iron", "Diamond", "Quartz", "Diamond"));
                questions.add(createQuestion("General", "MEDIUM", "What is the tallest mountain in the world?", "K2", "Mount Kilimanjaro", "Mount Everest", "Mount Fuji", "Mount Everest"));
                questions.add(createQuestion("General", "HARD", "Which country has the most islands in the world?", "Indonesia", "Sweden", "Philippines", "Canada", "Sweden"));

                // 10 Science Questions
                questions.add(createQuestion("Science", "EASY", "What planet is known as the Red Planet?", "Earth", "Mars", "Jupiter", "Saturn", "Mars"));
                questions.add(createQuestion("Science", "MEDIUM", "What is the most abundant gas in the Earth's atmosphere?", "Nitrogen", "Oxygen", "Carbon Dioxide", "Hydrogen", "Nitrogen"));
                questions.add(createQuestion("Science", "MEDIUM", "What is the chemical symbol for Gold?", "Au", "Ag", "Gd", "Go", "Au"));
                questions.add(createQuestion("Science", "HARD", "What part of the cell is known as the powerhouse?", "Nucleus", "Ribosome", "Mitochondria", "Chloroplast", "Mitochondria"));
                questions.add(createQuestion("Science", "HARD", "What particles make up an atom?", "Protons and Neutrons", "Protons, Neutrons, Electrons", "Electrons and Neutrons", "Only Protons", "Protons, Neutrons, Electrons"));
                questions.add(createQuestion("Science", "MEDIUM", "Water boils at what temperature in Celsius?", "90", "100", "110", "120", "100"));
                questions.add(createQuestion("Science", "EASY", "What gas do plants absorb from the atmosphere?", "Oxygen", "Nitrogen", "Carbon Dioxide", "Helium", "Carbon Dioxide"));
                questions.add(createQuestion("Science", "MEDIUM", "What force keeps us on the ground?", "Magnetism", "Friction", "Gravity", "Tension", "Gravity"));
                questions.add(createQuestion("Science", "HARD", "Which blood type is the universal donor?", "A+", "B-", "AB+", "O-", "O-"));
                questions.add(createQuestion("Science", "MEDIUM", "What is the speed of light?", "300,000 km/s", "150,000 km/s", "400,000 km/s", "200,000 km/s", "300,000 km/s"));

                // 10 Technology Questions
                questions.add(createQuestion("Technology", "MEDIUM", "Who is known as the father of computers?", "Charles Babbage", "Alan Turing", "Bill Gates", "Steve Jobs", "Charles Babbage"));
                questions.add(createQuestion("Technology", "EASY", "What does 'HTTP' stand for?", "HyperText Transfer Protocol", "HyperText Transmission Protocol", "HyperText Transfer Package", "Hyper Transfer Text Protocol", "HyperText Transfer Protocol"));
                questions.add(createQuestion("Technology", "MEDIUM", "What does 'RAM' stand for?", "Random Access Memory", "Read Access Memory", "Rapid Access Memory", "Read And Memory", "Random Access Memory"));
                questions.add(createQuestion("Technology", "HARD", "Which programming language is known as the 'mother of all languages'?", "Java", "C", "Python", "Assembly", "C"));
                questions.add(createQuestion("Technology", "MEDIUM", "Who founded Microsoft?", "Steve Jobs", "Bill Gates", "Mark Zuckerberg", "Larry Page", "Bill Gates"));
                questions.add(createQuestion("Technology", "EASY", "What does a CPU do?", "Store data", "Process data", "Display images", "Connect to internet", "Process data"));
                questions.add(createQuestion("Technology", "HARD", "Which company created the Android operating system?", "Apple", "Google", "Microsoft", "Samsung", "Google"));
                questions.add(createQuestion("Technology", "MEDIUM", "What does 'URL' stand for?", "Uniform Resource Locator", "Uniform Resource Link", "Universal Resource Locator", "Universal Resource Link", "Uniform Resource Locator"));
                questions.add(createQuestion("Technology", "HARD", "What was the first computer virus commonly called?", "Creeper", "MyDoom", "ILoveYou", "Melissa", "Creeper"));
                questions.add(createQuestion("Technology", "MEDIUM", "What does 'PDF' stand for?", "Printable Document Format", "Portable Document Format", "Portable Data Format", "Printable Data Format", "Portable Document Format"));

                // 10 History Questions
                questions.add(createQuestion("History", "HARD", "In which year did World War II end?", "1941", "1943", "1945", "1950", "1945"));
                questions.add(createQuestion("History", "EASY", "Who was the first President of the United States?", "Abraham Lincoln", "George Washington", "Thomas Jefferson", "John Adams", "George Washington"));
                questions.add(createQuestion("History", "MEDIUM", "In what year did the Titanic sink?", "1905", "1912", "1918", "1923", "1912"));
                questions.add(createQuestion("History", "HARD", "Who was the first female Prime Minister of the UK?", "Theresa May", "Queen Elizabeth II", "Margaret Thatcher", "Angela Merkel", "Margaret Thatcher"));
                questions.add(createQuestion("History", "MEDIUM", "What ancient civilization built the pyramids?", "Romans", "Greeks", "Egyptians", "Mayans", "Egyptians"));
                questions.add(createQuestion("History", "HARD", "In which year did the Berlin Wall fall?", "1987", "1989", "1991", "1993", "1989"));
                questions.add(createQuestion("History", "MEDIUM", "Who discovered America in 1492?", "Vasco da Gama", "Christopher Columbus", "Ferdinand Magellan", "James Cook", "Christopher Columbus"));
                questions.add(createQuestion("History", "HARD", "Who was the first emperor of China?", "Sun Yat-sen", "Qin Shi Huang", "Kublai Khan", "Wu Zetian", "Qin Shi Huang"));
                questions.add(createQuestion("History", "MEDIUM", "What was the name of the ship that brought the Pilgrims to America?", "Mayflower", "Santa Maria", "Nina", "Pinta", "Mayflower"));
                questions.add(createQuestion("History", "HARD", "Which empire was ruled by Julius Caesar?", "Ottoman Empire", "Roman Empire", "British Empire", "Mongol Empire", "Roman Empire"));

                questionRepository.saveAll(questions);
            }
        };
    }

    private Question createQuestion(String category, String difficulty, String reqQuestion, String opt1, String opt2, String opt3, String opt4, String correct) {
        Question q = new Question();
        q.setCategory(category);
        q.setDifficulty(difficulty);
        q.setQuestion(reqQuestion);
        q.setOption1(opt1);
        q.setOption2(opt2);
        q.setOption3(opt3);
        q.setOption4(opt4);
        q.setCorrectAnswer(correct);
        return q;
    }
}
