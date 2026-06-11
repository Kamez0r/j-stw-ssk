package org.example.dataModel.Element;

import org.example.dataModel.Element.ElementDirection.IElementDirection;
import org.example.dataModel.Element.ElementDirection.LineEnding;
import org.example.dataModel.Element.ElementDirection.Switch;
import org.example.dataModel.Element.ElementDirection.Track;

public enum ElementTopology {
    SWITCH(Switch.class),
    TRACK(Track.class),
    LINE_ENDING(LineEnding.class),
    SIGNAL(LineEnding.class),

    ;

    public Class<? extends IElementDirection> topo;

    ElementTopology(Class<? extends IElementDirection> topo) {
        this.topo = topo;
    }
}
