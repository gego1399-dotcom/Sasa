package org.mp4parser.boxes.iso14496.part12;

import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import org.mp4parser.support.c;
import sm.a;

/* loaded from: classes4.dex */
public class DataEntryUrnBox extends c {
    public static final String TYPE = "urn ";
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    private static /* synthetic */ a ajc$tjp_2;
    private String location;
    private String name;

    static {
        ajc$preClinit();
    }

    public DataEntryUrnBox() {
        super(TYPE);
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("DataEntryUrnBox.java", DataEntryUrnBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getName", "org.mp4parser.boxes.iso14496.part12.DataEntryUrnBox", "", "", "", "java.lang.String"));
        ajc$tjp_1 = aVar.e(aVar.d("getLocation", "org.mp4parser.boxes.iso14496.part12.DataEntryUrnBox", "", "", "", "java.lang.String"));
        ajc$tjp_2 = aVar.e(aVar.d("toString", "org.mp4parser.boxes.iso14496.part12.DataEntryUrnBox", "", "", "", "java.lang.String"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        this.name = zm.a.t(byteBuffer);
        this.location = zm.a.t(byteBuffer);
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        byteBuffer.put(zm.a.e(this.name));
        byteBuffer.put((byte) 0);
        byteBuffer.put(zm.a.e(this.location));
        byteBuffer.put((byte) 0);
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return zm.a.A(this.location) + zm.a.A(this.name) + 1 + 1;
    }

    public String getLocation() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_1, this, this));
        return this.location;
    }

    public String getName() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.name;
    }

    public String toString() {
        StringBuilder h6 = AbstractC4307q.h(tm.a.b(ajc$tjp_2, this, this), "DataEntryUrlBox[name=");
        h6.append(getName());
        h6.append(";location=");
        h6.append(getLocation());
        h6.append("]");
        return h6.toString();
    }
}
