package Probl1;

import Exceptions.InvalidEntryException;
import Exceptions.NotDefinedException;
import Problemes.Probl1.DictionaryImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class NonValidParameters {
    private DictionaryImpl dictionary;
    @BeforeEach
    public void setUp() {
         dictionary = new DictionaryImpl();
    }
    
    @Test
    public void nonValidWordsInAddDefinition(){
        assertAll(
                () -> assertThrows(InvalidEntryException.class, () -> dictionary.addDefinition(null, "Null word")),
                () -> assertThrows(InvalidEntryException.class, () -> dictionary.addDefinition("", "Empty word")),
                () -> assertThrows(InvalidEntryException.class, () -> dictionary.addDefinition("  ", "Blank word"))
        );
    }

    @Test
    public void nonValidDefinitionInAddDefinition(){
        assertAll(
                () -> assertThrows(InvalidEntryException.class, () -> dictionary.addDefinition("Null definiton", null)),
                () -> assertThrows(InvalidEntryException.class, () -> dictionary.addDefinition("Empty definition", "")),
                () -> assertThrows(InvalidEntryException.class, () -> dictionary.addDefinition("Blank definition", "    "))
        );
    }

    @Test
    public void nonValidDefinitionInGetDefinition(){
        assertAll(
                () -> assertThrows(InvalidEntryException.class, () -> dictionary.getDefinitions(null)),
                () -> assertThrows(InvalidEntryException.class, () -> dictionary.getDefinitions("")),
                () -> assertThrows(InvalidEntryException.class, () -> dictionary.getDefinitions("     "))
        );
    }
    @Test
    public void nonExistingDefinition(){
        assertThrows(NotDefinedException.class, () -> dictionary.getDefinitions("Not existing definition"));
    }
}