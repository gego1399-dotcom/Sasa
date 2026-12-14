package org.mp4parser.boxes.apple;

import j0.f;
import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import org.mp4parser.support.c;
import sm.a;

/* loaded from: classes4.dex */
public class BaseMediaInfoAtom extends c {
    public static final String TYPE = "gmin";
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    private static /* synthetic */ a ajc$tjp_10;
    private static /* synthetic */ a ajc$tjp_11;
    private static /* synthetic */ a ajc$tjp_12;
    private static /* synthetic */ a ajc$tjp_2;
    private static /* synthetic */ a ajc$tjp_3;
    private static /* synthetic */ a ajc$tjp_4;
    private static /* synthetic */ a ajc$tjp_5;
    private static /* synthetic */ a ajc$tjp_6;
    private static /* synthetic */ a ajc$tjp_7;
    private static /* synthetic */ a ajc$tjp_8;
    private static /* synthetic */ a ajc$tjp_9;
    short balance;
    short graphicsMode;
    int opColorB;
    int opColorG;
    int opColorR;
    short reserved;

    static {
        ajc$preClinit();
    }

    public BaseMediaInfoAtom() {
        super(TYPE);
        this.graphicsMode = (short) 64;
        this.opColorR = 32768;
        this.opColorG = 32768;
        this.opColorB = 32768;
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("BaseMediaInfoAtom.java", BaseMediaInfoAtom.class);
        ajc$tjp_0 = aVar.e(aVar.d("getGraphicsMode", "org.mp4parser.boxes.apple.BaseMediaInfoAtom", "", "", "", "short"));
        ajc$tjp_1 = aVar.e(aVar.d("setGraphicsMode", "org.mp4parser.boxes.apple.BaseMediaInfoAtom", "short", "graphicsMode", "", "void"));
        ajc$tjp_10 = aVar.e(aVar.d("getReserved", "org.mp4parser.boxes.apple.BaseMediaInfoAtom", "", "", "", "short"));
        ajc$tjp_11 = aVar.e(aVar.d("setReserved", "org.mp4parser.boxes.apple.BaseMediaInfoAtom", "short", "reserved", "", "void"));
        ajc$tjp_12 = aVar.e(aVar.d("toString", "org.mp4parser.boxes.apple.BaseMediaInfoAtom", "", "", "", "java.lang.String"));
        ajc$tjp_2 = aVar.e(aVar.d("getOpColorR", "org.mp4parser.boxes.apple.BaseMediaInfoAtom", "", "", "", "int"));
        ajc$tjp_3 = aVar.e(aVar.d("setOpColorR", "org.mp4parser.boxes.apple.BaseMediaInfoAtom", "int", "opColorR", "", "void"));
        ajc$tjp_4 = aVar.e(aVar.d("getOpColorG", "org.mp4parser.boxes.apple.BaseMediaInfoAtom", "", "", "", "int"));
        ajc$tjp_5 = aVar.e(aVar.d("setOpColorG", "org.mp4parser.boxes.apple.BaseMediaInfoAtom", "int", "opColorG", "", "void"));
        ajc$tjp_6 = aVar.e(aVar.d("getOpColorB", "org.mp4parser.boxes.apple.BaseMediaInfoAtom", "", "", "", "int"));
        ajc$tjp_7 = aVar.e(aVar.d("setOpColorB", "org.mp4parser.boxes.apple.BaseMediaInfoAtom", "int", "opColorB", "", "void"));
        ajc$tjp_8 = aVar.e(aVar.d("getBalance", "org.mp4parser.boxes.apple.BaseMediaInfoAtom", "", "", "", "short"));
        ajc$tjp_9 = aVar.e(aVar.d("setBalance", "org.mp4parser.boxes.apple.BaseMediaInfoAtom", "short", "balance", "", "void"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        this.graphicsMode = byteBuffer.getShort();
        this.opColorR = zm.a.u(byteBuffer);
        this.opColorG = zm.a.u(byteBuffer);
        this.opColorB = zm.a.u(byteBuffer);
        this.balance = byteBuffer.getShort();
        this.reserved = byteBuffer.getShort();
    }

    public short getBalance() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_8, this, this));
        return this.balance;
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        byteBuffer.putShort(this.graphicsMode);
        zm.a.G(this.opColorR, byteBuffer);
        zm.a.G(this.opColorG, byteBuffer);
        zm.a.G(this.opColorB, byteBuffer);
        byteBuffer.putShort(this.balance);
        byteBuffer.putShort(this.reserved);
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return 16L;
    }

    public short getGraphicsMode() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.graphicsMode;
    }

    public int getOpColorB() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_6, this, this));
        return this.opColorB;
    }

    public int getOpColorG() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_4, this, this));
        return this.opColorG;
    }

    public int getOpColorR() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_2, this, this));
        return this.opColorR;
    }

    public short getReserved() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_10, this, this));
        return this.reserved;
    }

    public void setBalance(short s6) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_9, this, this, new Short(s6)));
        this.balance = s6;
    }

    public void setGraphicsMode(short s6) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, new Short(s6)));
        this.graphicsMode = s6;
    }

    public void setOpColorB(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_7, this, this, new Integer(i10)));
        this.opColorB = i10;
    }

    public void setOpColorG(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_5, this, this, new Integer(i10)));
        this.opColorG = i10;
    }

    public void setOpColorR(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_3, this, this, new Integer(i10)));
        this.opColorR = i10;
    }

    public void setReserved(short s6) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_11, this, this, new Short(s6)));
        this.reserved = s6;
    }

    public String toString() {
        StringBuilder h6 = AbstractC4307q.h(tm.a.b(ajc$tjp_12, this, this), "BaseMediaInfoAtom{graphicsMode=");
        h6.append((int) this.graphicsMode);
        h6.append(", opColorR=");
        h6.append(this.opColorR);
        h6.append(", opColorG=");
        h6.append(this.opColorG);
        h6.append(", opColorB=");
        h6.append(this.opColorB);
        h6.append(", balance=");
        h6.append((int) this.balance);
        h6.append(", reserved=");
        return f.j(h6, this.reserved, '}');
    }
}
