package org.mp4parser.boxes.apple;

import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import sm.a;

/* loaded from: classes4.dex */
public class AppleTrackNumberBox extends AppleDataBox {
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    private static /* synthetic */ a ajc$tjp_2;
    private static /* synthetic */ a ajc$tjp_3;

    /* renamed from: a, reason: collision with root package name */
    int f53665a;

    /* renamed from: b, reason: collision with root package name */
    int f53666b;

    static {
        ajc$preClinit();
    }

    public AppleTrackNumberBox() {
        super("trkn", 0);
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("AppleTrackNumberBox.java", AppleTrackNumberBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getA", "org.mp4parser.boxes.apple.AppleTrackNumberBox", "", "", "", "int"));
        ajc$tjp_1 = aVar.e(aVar.d("setA", "org.mp4parser.boxes.apple.AppleTrackNumberBox", "int", "a", "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("getB", "org.mp4parser.boxes.apple.AppleTrackNumberBox", "", "", "", "int"));
        ajc$tjp_3 = aVar.e(aVar.d("setB", "org.mp4parser.boxes.apple.AppleTrackNumberBox", "int", "b", "", "void"));
    }

    public int getA() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.f53665a;
    }

    public int getB() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_2, this, this));
        return this.f53666b;
    }

    @Override // org.mp4parser.boxes.apple.AppleDataBox
    public int getDataLength() {
        return 8;
    }

    @Override // org.mp4parser.boxes.apple.AppleDataBox
    public void parseData(ByteBuffer byteBuffer) {
        this.f53665a = byteBuffer.getInt();
        this.f53666b = byteBuffer.getInt();
    }

    public void setA(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, new Integer(i10)));
        this.f53665a = i10;
    }

    public void setB(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_3, this, this, new Integer(i10)));
        this.f53666b = i10;
    }

    @Override // org.mp4parser.boxes.apple.AppleDataBox
    public byte[] writeData() {
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putInt(this.f53665a);
        allocate.putInt(this.f53666b);
        return allocate.array();
    }
}
