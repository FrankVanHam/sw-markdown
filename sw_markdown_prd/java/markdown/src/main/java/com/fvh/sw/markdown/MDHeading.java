package com.fvh.sw.markdown;

import com.gesmallworld.magik.commons.interop.annotations.ExemplarInstance;
import com.gesmallworld.magik.commons.interop.annotations.MagikExemplar;
import com.gesmallworld.magik.commons.interop.annotations.MagikMethod;
import com.gesmallworld.magik.commons.interop.annotations.Name;
import com.gesmallworld.magik.interop.MagikInteropUtils;

@MagikExemplar(@Name("md_heading"))
public class MDHeading implements MDNode
{
    private final org.commonmark.node.Heading _heading;

    public MDHeading(org.commonmark.node.Heading heading) {
        _heading = heading;
    }

    @Override
    public final org.commonmark.node.Heading getNode() {
        return _heading;
    }

    @ExemplarInstance
    public static MDHeading initialiseExemplar() {
        return new MDHeading(new org.commonmark.node.Heading());
    }

    @MagikMethod("new()")
    public static MDHeading _new(Object self) {
        var heading = new org.commonmark.node.Heading();
        return new MDHeading(heading);
    }

    @MagikMethod("set_level()")
    public final void setLevel(Object oLevel) {
        _heading.setLevel(MagikInteropUtils.fromMagikInteger(oLevel));
    }
}
