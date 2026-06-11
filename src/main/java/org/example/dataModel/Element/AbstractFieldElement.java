package org.example.dataModel.Element;

import org.example.dataModel.Element.ElementDirection.IElementDirection;
import org.example.dataModel.Element.ElementDirection.Switch;

import java.util.HashMap;

public abstract class AbstractFieldElement<T extends IElementDirection> extends AbstractElement {

    private final HashMap<T, AbstractFieldElement> physicalConnections;

    public AbstractFieldElement(Class<IElementDirection> directionType) {
        this.physicalConnections = new HashMap<>();
        for(Integer a : T)
    }


}
