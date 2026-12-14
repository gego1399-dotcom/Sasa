package org.mp4parser.boxes.microsoft;

import Rh.C;
import com.adjust.sdk.Constants;
import h1.AbstractC3533l;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import mi.AbstractC4307q;
import org.mp4parser.boxes.UserBox;
import org.mp4parser.support.c;

/* loaded from: classes4.dex */
public class TfrfBox extends c {
    private static /* synthetic */ sm.a ajc$tjp_0;
    private static /* synthetic */ sm.a ajc$tjp_1;
    private static /* synthetic */ sm.a ajc$tjp_2;
    public List<Entry> entries;

    public class Entry {
        long fragmentAbsoluteDuration;
        long fragmentAbsoluteTime;

        public Entry() {
        }

        public long getFragmentAbsoluteDuration() {
            return this.fragmentAbsoluteDuration;
        }

        public long getFragmentAbsoluteTime() {
            return this.fragmentAbsoluteTime;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("Entry{fragmentAbsoluteTime=");
            sb2.append(this.fragmentAbsoluteTime);
            sb2.append(", fragmentAbsoluteDuration=");
            return C.r(sb2, this.fragmentAbsoluteDuration, '}');
        }
    }

    static {
        ajc$preClinit();
    }

    public TfrfBox() {
        super(UserBox.TYPE);
        this.entries = new ArrayList();
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("TfrfBox.java", TfrfBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getFragmentCount", "org.mp4parser.boxes.microsoft.TfrfBox", "", "", "", Constants.LONG));
        ajc$tjp_1 = aVar.e(aVar.d("getEntries", "org.mp4parser.boxes.microsoft.TfrfBox", "", "", "", "java.util.List"));
        ajc$tjp_2 = aVar.e(aVar.d("toString", "org.mp4parser.boxes.microsoft.TfrfBox", "", "", "", "java.lang.String"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        int z5 = zm.a.z(byteBuffer);
        for (int i10 = 0; i10 < z5; i10++) {
            Entry entry = new Entry();
            if (getVersion() == 1) {
                entry.fragmentAbsoluteTime = zm.a.y(byteBuffer);
                entry.fragmentAbsoluteDuration = zm.a.y(byteBuffer);
            } else {
                entry.fragmentAbsoluteTime = zm.a.x(byteBuffer);
                entry.fragmentAbsoluteDuration = zm.a.x(byteBuffer);
            }
            this.entries.add(entry);
        }
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        zm.a.J(this.entries.size(), byteBuffer);
        for (Entry entry : this.entries) {
            if (getVersion() == 1) {
                byteBuffer.putLong(entry.fragmentAbsoluteTime);
                byteBuffer.putLong(entry.fragmentAbsoluteDuration);
            } else {
                byteBuffer.putInt((int) entry.fragmentAbsoluteTime);
                byteBuffer.putInt((int) entry.fragmentAbsoluteDuration);
            }
        }
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return (this.entries.size() * (getVersion() == 1 ? 16 : 8)) + 5;
    }

    public List<Entry> getEntries() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_1, this, this));
        return this.entries;
    }

    public long getFragmentCount() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.entries.size();
    }

    @Override // org.mp4parser.support.a
    public byte[] getUserType() {
        return new byte[]{-44, Byte.MIN_VALUE, 126, -14, -54, 57, 70, -107, -114, 84, 38, -53, -98, 70, -89, -97};
    }

    public String toString() {
        return AbstractC3533l.k(AbstractC4307q.h(tm.a.b(ajc$tjp_2, this, this), "TfrfBox{entries="), this.entries, '}');
    }
}
