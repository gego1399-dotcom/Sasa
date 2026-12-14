package org.mp4parser.support;

import java.nio.ByteBuffer;
import mi.AbstractC4307q;

/* loaded from: classes4.dex */
public abstract class c extends a {
    private static /* synthetic */ sm.a ajc$tjp_0;
    private static /* synthetic */ sm.a ajc$tjp_1;
    private int flags;
    private int version;

    static {
        tm.a aVar = new tm.a("AbstractFullBox.java", c.class);
        ajc$tjp_0 = aVar.e(aVar.d("setVersion", "org.mp4parser.support.AbstractFullBox", "int", "version", "", "void"));
        ajc$tjp_1 = aVar.e(aVar.d("setFlags", "org.mp4parser.support.AbstractFullBox", "int", "flags", "", "void"));
    }

    public int getFlags() {
        if (!this.isParsed) {
            parseDetails();
        }
        return this.flags;
    }

    public int getVersion() {
        if (!this.isParsed) {
            parseDetails();
        }
        return this.version;
    }

    public final long parseVersionAndFlags(ByteBuffer byteBuffer) {
        this.version = zm.a.z(byteBuffer);
        this.flags = zm.a.w(byteBuffer);
        return 4L;
    }

    public void setFlags(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, new Integer(i10)));
        this.flags = i10;
    }

    public void setVersion(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_0, this, this, new Integer(i10)));
        this.version = i10;
    }

    public final void writeVersionAndFlags(ByteBuffer byteBuffer) {
        zm.a.J(this.version, byteBuffer);
        zm.a.I(this.flags, byteBuffer);
    }
}
