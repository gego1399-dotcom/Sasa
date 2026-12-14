package org.mp4parser.boxes.iso14496.part12;

import Rh.C;
import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import sm.a;

/* loaded from: classes4.dex */
public class VideoMediaHeaderBox extends AbstractMediaHeaderBox {
    public static final String TYPE = "vmhd";
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    private static /* synthetic */ a ajc$tjp_2;
    private static /* synthetic */ a ajc$tjp_3;
    private static /* synthetic */ a ajc$tjp_4;
    private int graphicsmode;
    private int[] opcolor;

    static {
        ajc$preClinit();
    }

    public VideoMediaHeaderBox() {
        super(TYPE);
        this.graphicsmode = 0;
        this.opcolor = new int[3];
        setFlags(1);
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("VideoMediaHeaderBox.java", VideoMediaHeaderBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getGraphicsmode", "org.mp4parser.boxes.iso14496.part12.VideoMediaHeaderBox", "", "", "", "int"));
        ajc$tjp_1 = aVar.e(aVar.d("setGraphicsmode", "org.mp4parser.boxes.iso14496.part12.VideoMediaHeaderBox", "int", "graphicsmode", "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("getOpcolor", "org.mp4parser.boxes.iso14496.part12.VideoMediaHeaderBox", "", "", "", "[I"));
        ajc$tjp_3 = aVar.e(aVar.d("setOpcolor", "org.mp4parser.boxes.iso14496.part12.VideoMediaHeaderBox", "[I", "opcolor", "", "void"));
        ajc$tjp_4 = aVar.e(aVar.d("toString", "org.mp4parser.boxes.iso14496.part12.VideoMediaHeaderBox", "", "", "", "java.lang.String"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        this.graphicsmode = zm.a.u(byteBuffer);
        this.opcolor = new int[3];
        for (int i10 = 0; i10 < 3; i10++) {
            this.opcolor[i10] = zm.a.u(byteBuffer);
        }
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        zm.a.G(this.graphicsmode, byteBuffer);
        for (int i10 : this.opcolor) {
            zm.a.G(i10, byteBuffer);
        }
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return 12L;
    }

    public int getGraphicsmode() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.graphicsmode;
    }

    public int[] getOpcolor() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_2, this, this));
        return this.opcolor;
    }

    public void setGraphicsmode(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, new Integer(i10)));
        this.graphicsmode = i10;
    }

    public void setOpcolor(int[] iArr) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_3, this, this, iArr));
        this.opcolor = iArr;
    }

    public String toString() {
        StringBuilder h6 = AbstractC4307q.h(tm.a.b(ajc$tjp_4, this, this), "VideoMediaHeaderBox[graphicsmode=");
        h6.append(getGraphicsmode());
        h6.append(";opcolor0=");
        h6.append(getOpcolor()[0]);
        h6.append(";opcolor1=");
        h6.append(getOpcolor()[1]);
        h6.append(";opcolor2=");
        return C.k(getOpcolor()[2], "]", h6);
    }
}
