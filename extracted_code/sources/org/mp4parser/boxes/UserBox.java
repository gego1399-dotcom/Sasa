package org.mp4parser.boxes;

import Rh.C;
import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import org.mp4parser.support.a;

/* loaded from: classes4.dex */
public class UserBox extends a {
    public static final String TYPE = "uuid";
    private static /* synthetic */ sm.a ajc$tjp_0;
    private static /* synthetic */ sm.a ajc$tjp_1;
    private static /* synthetic */ sm.a ajc$tjp_2;
    byte[] data;

    static {
        ajc$preClinit();
    }

    public UserBox(byte[] bArr) {
        super(bArr);
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("UserBox.java", UserBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("toString", "org.mp4parser.boxes.UserBox", "", "", "", "java.lang.String"));
        ajc$tjp_1 = aVar.e(aVar.d("getData", "org.mp4parser.boxes.UserBox", "", "", "", "[B"));
        ajc$tjp_2 = aVar.e(aVar.d("setData", "org.mp4parser.boxes.UserBox", "[B", "data", "", "void"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[byteBuffer.remaining()];
        this.data = bArr;
        byteBuffer.get(bArr);
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        byteBuffer.put(this.data);
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return this.data.length;
    }

    public byte[] getData() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_1, this, this));
        return this.data;
    }

    public void setData(byte[] bArr) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_2, this, this, bArr));
        this.data = bArr;
    }

    public String toString() {
        StringBuilder h6 = AbstractC4307q.h(tm.a.b(ajc$tjp_0, this, this), "UserBox[type=");
        h6.append(getType());
        h6.append(";userType=");
        h6.append(new String(getUserType()));
        h6.append(";contentLength=");
        return C.k(this.data.length, "]", h6);
    }
}
