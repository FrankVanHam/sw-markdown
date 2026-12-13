package com.fvh.sw.markdown;

import com.gesmallworld.magik.commons.interop.annotations.ExemplarInstance;
import com.gesmallworld.magik.commons.interop.annotations.MagikExemplar;
import com.gesmallworld.magik.commons.interop.annotations.MagikMethod;
import com.gesmallworld.magik.commons.interop.annotations.Name;
import org.commonmark.node.Document;
import org.commonmark.node.Node;

@MagikExemplar(@Name("md_document"))
public class MDDocument implements MDNode {
    private final Document _document;

    public MDDocument(Document document) {
        _document = document;
    }

    @Override
    public final Document getNode() {
        return _document;
    }

    @ExemplarInstance
    public static MDDocument initialiseExemplar() {
        return new MDDocument(new Document());
    }

    @MagikMethod("new()")
    public static MDDocument _new(Object self) {
        return initialiseExemplar();
    }

    @MagikMethod("append_child()")
    public final void appendChild(Object child) {
        if (!(child instanceof MDNode)) {
            throw new IllegalArgumentException("Child must be a Markdown node");
        }
        Node node = ((MDNode) child).getNode();
        for (Node ancestor = _document; ancestor != null; ancestor = ancestor.getParent()) {
            if (ancestor == node) {
                throw new IllegalArgumentException("Cannot append a node to itself or its descendant");
            }
        }
        _document.appendChild(node);
    }
}
