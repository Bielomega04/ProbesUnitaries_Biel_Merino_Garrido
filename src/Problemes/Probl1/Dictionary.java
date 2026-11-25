package Problemes.Probl1;
import Exceptions.InvalidEntryException;
import Exceptions.NotDefinedException;

import java.util.List;

public interface Dictionary {
    void addDefinition(String word, String definition) throws InvalidEntryException;
    List<String> getDefinitions(String word) throws NotDefinedException, InvalidEntryException;
}
