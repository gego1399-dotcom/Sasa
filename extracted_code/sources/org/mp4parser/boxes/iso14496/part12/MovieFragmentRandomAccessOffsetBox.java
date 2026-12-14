package org.mp4parser.boxes.iso14496.part12;

import com.adjust.sdk.Constants;
import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import org.mp4parser.support.c;
import sm.a;

/* loaded from: classes4.dex */
public class MovieFragmentRandomAccessOffsetBox extends c {
    public static final String TYPE = "mfro";
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    private long mfraSize;

    static {
        ajc$preClinit();
    }

    public MovieFragmentRandomAccessOffsetBox() {
        super(TYPE);
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("MovieFragmentRandomAccessOffsetBox.java", MovieFragmentRandomAccessOffsetBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getMfraSize", "org.mp4parser.boxes.iso14496.part12.MovieFragmentRandomAccessOffsetBox", "", "", "", Constants.LONG));
        ajc$tjp_1 = aVar.e(aVar.d("setMfraSize", "org.mp4parser.boxes.iso14496.part12.MovieFragmentRandomAccessOffsetBox", Constants.LONG, "mfraSize", "", "void"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        this.mfraSize = zm.a.x(byteBuffer);
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        byteBuffer.putInt((int) this.mfraSize);
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return 8L;
    }

    public long getMfraSize() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.mfraSize;
    }

    public void setMfraSize(long j10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, new Long(j10)));
        this.mfraSize = j10;
    }
}
