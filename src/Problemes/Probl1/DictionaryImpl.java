package Problemes.Probl1;

import Exceptions.InvalidEntryException;
import Exceptions.NotDefinedException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DictionaryImpl implements Dictionary {
    private Map<String, List<String>> myDictionary;

    public DictionaryImpl(){
        this.myDictionary = new HashMap<>();
    }

    @Override
    public void addDefinition(String word, String definition) throws InvalidEntryException {
        if(word == null || word.trim().isEmpty() || definition == null || definition.trim().isEmpty()){
            throw new InvalidEntryException("Word or definitions is null or empty");
        }
        List<String> definitions = this.myDictionary.get(word);
        if(definition == null){
            this.myDictionary.put(word, definitions);
        }
        definitions.add(definition);
    }

    @Override
    public List<String> getDefinitions(String word) throws NotDefinedException, InvalidEntryException {
        if(word == null || word.trim().isEmpty()){
            throw new InvalidEntryException("That word is not valid");
        }
        if(!this.myDictionary.containsKey(word)){
            throw new NotDefinedException("That word is not in the dictionary");
        }
        return this.myDictionary.get(word);
    }
}
