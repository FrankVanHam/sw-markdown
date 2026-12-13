package com.fvh.sw.markdown;

import com.gesmallworld.magik.commons.interop.annotations.ExemplarInstance;
import com.gesmallworld.magik.commons.interop.annotations.MagikExemplar;
import com.gesmallworld.magik.commons.interop.annotations.MagikMethod;
import com.gesmallworld.magik.commons.interop.annotations.Name;
import com.gesmallworld.magik.interop.MagikInteropUtils;

import org.commonmark.node.Text;

@MagikExemplar(@Name("md_text"))
public class MDText implements MDNode
{
    private final org.commonmark.node.Text _text;
	
	public MDText(org.commonmark.node.Text text) {
		_text = text;
	}

	@Override
	public final org.commonmark.node.Text getNode() {
		return _text;
	}

    @ExemplarInstance
	public static MDText initialiseExemplar() {
		return new MDText(new org.commonmark.node.Text(""));
	}

	@MagikMethod("new()")
	public static MDText _new(Object self, Object oText) {
		String text = MagikInteropUtils.fromMagikString(oText);
		return new MDText(new org.commonmark.node.Text(text));
	}
}
