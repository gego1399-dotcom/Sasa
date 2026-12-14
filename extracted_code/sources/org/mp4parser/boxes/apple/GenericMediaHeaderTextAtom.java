package org.mp4parser.boxes.apple;

import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import org.mp4parser.support.a;

/* loaded from: classes4.dex */
public class GenericMediaHeaderTextAtom extends a {
    public static final String TYPE = "text";
    private static /* synthetic */ sm.a ajc$tjp_0;
    private static /* synthetic */ sm.a ajc$tjp_1;
    private static /* synthetic */ sm.a ajc$tjp_10;
    private static /* synthetic */ sm.a ajc$tjp_11;
    private static /* synthetic */ sm.a ajc$tjp_12;
    private static /* synthetic */ sm.a ajc$tjp_13;
    private static /* synthetic */ sm.a ajc$tjp_14;
    private static /* synthetic */ sm.a ajc$tjp_15;
    private static /* synthetic */ sm.a ajc$tjp_16;
    private static /* synthetic */ sm.a ajc$tjp_17;
    private static /* synthetic */ sm.a ajc$tjp_2;
    private static /* synthetic */ sm.a ajc$tjp_3;
    private static /* synthetic */ sm.a ajc$tjp_4;
    private static /* synthetic */ sm.a ajc$tjp_5;
    private static /* synthetic */ sm.a ajc$tjp_6;
    private static /* synthetic */ sm.a ajc$tjp_7;
    private static /* synthetic */ sm.a ajc$tjp_8;
    private static /* synthetic */ sm.a ajc$tjp_9;
    int unknown_1;
    int unknown_2;
    int unknown_3;
    int unknown_4;
    int unknown_5;
    int unknown_6;
    int unknown_7;
    int unknown_8;
    int unknown_9;

    static {
        ajc$preClinit();
    }

    public GenericMediaHeaderTextAtom() {
        super("text");
        this.unknown_1 = 65536;
        this.unknown_5 = 65536;
        this.unknown_9 = 1073741824;
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("GenericMediaHeaderTextAtom.java", GenericMediaHeaderTextAtom.class);
        ajc$tjp_0 = aVar.e(aVar.d("getUnknown_1", "org.mp4parser.boxes.apple.GenericMediaHeaderTextAtom", "", "", "", "int"));
        ajc$tjp_1 = aVar.e(aVar.d("setUnknown_1", "org.mp4parser.boxes.apple.GenericMediaHeaderTextAtom", "int", "unknown_1", "", "void"));
        ajc$tjp_10 = aVar.e(aVar.d("getUnknown_6", "org.mp4parser.boxes.apple.GenericMediaHeaderTextAtom", "", "", "", "int"));
        ajc$tjp_11 = aVar.e(aVar.d("setUnknown_6", "org.mp4parser.boxes.apple.GenericMediaHeaderTextAtom", "int", "unknown_6", "", "void"));
        ajc$tjp_12 = aVar.e(aVar.d("getUnknown_7", "org.mp4parser.boxes.apple.GenericMediaHeaderTextAtom", "", "", "", "int"));
        ajc$tjp_13 = aVar.e(aVar.d("setUnknown_7", "org.mp4parser.boxes.apple.GenericMediaHeaderTextAtom", "int", "unknown_7", "", "void"));
        ajc$tjp_14 = aVar.e(aVar.d("getUnknown_8", "org.mp4parser.boxes.apple.GenericMediaHeaderTextAtom", "", "", "", "int"));
        ajc$tjp_15 = aVar.e(aVar.d("setUnknown_8", "org.mp4parser.boxes.apple.GenericMediaHeaderTextAtom", "int", "unknown_8", "", "void"));
        ajc$tjp_16 = aVar.e(aVar.d("getUnknown_9", "org.mp4parser.boxes.apple.GenericMediaHeaderTextAtom", "", "", "", "int"));
        ajc$tjp_17 = aVar.e(aVar.d("setUnknown_9", "org.mp4parser.boxes.apple.GenericMediaHeaderTextAtom", "int", "unknown_9", "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("getUnknown_2", "org.mp4parser.boxes.apple.GenericMediaHeaderTextAtom", "", "", "", "int"));
        ajc$tjp_3 = aVar.e(aVar.d("setUnknown_2", "org.mp4parser.boxes.apple.GenericMediaHeaderTextAtom", "int", "unknown_2", "", "void"));
        ajc$tjp_4 = aVar.e(aVar.d("getUnknown_3", "org.mp4parser.boxes.apple.GenericMediaHeaderTextAtom", "", "", "", "int"));
        ajc$tjp_5 = aVar.e(aVar.d("setUnknown_3", "org.mp4parser.boxes.apple.GenericMediaHeaderTextAtom", "int", "unknown_3", "", "void"));
        ajc$tjp_6 = aVar.e(aVar.d("getUnknown_4", "org.mp4parser.boxes.apple.GenericMediaHeaderTextAtom", "", "", "", "int"));
        ajc$tjp_7 = aVar.e(aVar.d("setUnknown_4", "org.mp4parser.boxes.apple.GenericMediaHeaderTextAtom", "int", "unknown_4", "", "void"));
        ajc$tjp_8 = aVar.e(aVar.d("getUnknown_5", "org.mp4parser.boxes.apple.GenericMediaHeaderTextAtom", "", "", "", "int"));
        ajc$tjp_9 = aVar.e(aVar.d("setUnknown_5", "org.mp4parser.boxes.apple.GenericMediaHeaderTextAtom", "int", "unknown_5", "", "void"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        this.unknown_1 = byteBuffer.getInt();
        this.unknown_2 = byteBuffer.getInt();
        this.unknown_3 = byteBuffer.getInt();
        this.unknown_4 = byteBuffer.getInt();
        this.unknown_5 = byteBuffer.getInt();
        this.unknown_6 = byteBuffer.getInt();
        this.unknown_7 = byteBuffer.getInt();
        this.unknown_8 = byteBuffer.getInt();
        this.unknown_9 = byteBuffer.getInt();
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        byteBuffer.putInt(this.unknown_1);
        byteBuffer.putInt(this.unknown_2);
        byteBuffer.putInt(this.unknown_3);
        byteBuffer.putInt(this.unknown_4);
        byteBuffer.putInt(this.unknown_5);
        byteBuffer.putInt(this.unknown_6);
        byteBuffer.putInt(this.unknown_7);
        byteBuffer.putInt(this.unknown_8);
        byteBuffer.putInt(this.unknown_9);
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return 36L;
    }

    public int getUnknown_1() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.unknown_1;
    }

    public int getUnknown_2() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_2, this, this));
        return this.unknown_2;
    }

    public int getUnknown_3() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_4, this, this));
        return this.unknown_3;
    }

    public int getUnknown_4() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_6, this, this));
        return this.unknown_4;
    }

    public int getUnknown_5() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_8, this, this));
        return this.unknown_5;
    }

    public int getUnknown_6() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_10, this, this));
        return this.unknown_6;
    }

    public int getUnknown_7() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_12, this, this));
        return this.unknown_7;
    }

    public int getUnknown_8() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_14, this, this));
        return this.unknown_8;
    }

    public int getUnknown_9() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_16, this, this));
        return this.unknown_9;
    }

    public void setUnknown_1(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, new Integer(i10)));
        this.unknown_1 = i10;
    }

    public void setUnknown_2(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_3, this, this, new Integer(i10)));
        this.unknown_2 = i10;
    }

    public void setUnknown_3(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_5, this, this, new Integer(i10)));
        this.unknown_3 = i10;
    }

    public void setUnknown_4(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_7, this, this, new Integer(i10)));
        this.unknown_4 = i10;
    }

    public void setUnknown_5(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_9, this, this, new Integer(i10)));
        this.unknown_5 = i10;
    }

    public void setUnknown_6(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_11, this, this, new Integer(i10)));
        this.unknown_6 = i10;
    }

    public void setUnknown_7(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_13, this, this, new Integer(i10)));
        this.unknown_7 = i10;
    }

    public void setUnknown_8(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_15, this, this, new Integer(i10)));
        this.unknown_8 = i10;
    }

    public void setUnknown_9(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_17, this, this, new Integer(i10)));
        this.unknown_9 = i10;
    }
}
