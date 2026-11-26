package Probl1;

import Problemes.Probl1.DictionaryImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ValidParameters {
    private DictionaryImpl dictionary;
    private List<String> definitions;

    @BeforeEach
    public void setUp(){
        dictionary = new DictionaryImpl();
    }

    @Test
    public void addingOneWordWithOneDefinition(){
        String def1 = "Definition 1", word = "1";
        dictionary.addDefinition(word,def1 );
        definitions = dictionary.getDefinitions(word);
        assertEquals(1, definitions.size());
        assertEquals(def1, definitions.getFirst());
    }

    @Test
    public void addingOneWordWithSeveralDefinitions(){
        String def1 = "Definition 1", def2 = "Definition 2", def3 = "Definition 3", word = "Word1";
        dictionary.addDefinition(word,def1);
        dictionary.addDefinition(word, def2);
        dictionary.addDefinition(word, def3);

        
    }
}
