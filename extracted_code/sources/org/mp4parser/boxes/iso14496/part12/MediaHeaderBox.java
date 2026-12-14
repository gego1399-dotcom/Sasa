package org.mp4parser.boxes.iso14496.part12;

import Am.b;
import Am.d;
import com.adjust.sdk.Constants;
import com.huawei.hms.flutter.map.constants.Param;
import java.nio.ByteBuffer;
import java.util.Date;
import mi.AbstractC4307q;
import org.mp4parser.support.c;
import sm.a;

/* loaded from: classes4.dex */
public class MediaHeaderBox extends c {
    private static b LOG = null;
    public static final String TYPE = "mdhd";
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    private static /* synthetic */ a ajc$tjp_10;
    private static /* synthetic */ a ajc$tjp_2;
    private static /* synthetic */ a ajc$tjp_3;
    private static /* synthetic */ a ajc$tjp_4;
    private static /* synthetic */ a ajc$tjp_5;
    private static /* synthetic */ a ajc$tjp_6;
    private static /* synthetic */ a ajc$tjp_7;
    private static /* synthetic */ a ajc$tjp_8;
    private static /* synthetic */ a ajc$tjp_9;
    private Date creationTime;
    private long duration;
    private String language;
    private Date modificationTime;
    private long timescale;

    static {
        ajc$preClinit();
        LOG = d.b(MediaHeaderBox.class);
    }

    public MediaHeaderBox() {
        super(TYPE);
        this.creationTime = new Date();
        this.modificationTime = new Date();
        this.language = "eng";
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("MediaHeaderBox.java", MediaHeaderBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getCreationTime", "org.mp4parser.boxes.iso14496.part12.MediaHeaderBox", "", "", "", "java.util.Date"));
        ajc$tjp_1 = aVar.e(aVar.d("setCreationTime", "org.mp4parser.boxes.iso14496.part12.MediaHeaderBox", "java.util.Date", "creationTime", "", "void"));
        ajc$tjp_10 = aVar.e(aVar.d("toString", "org.mp4parser.boxes.iso14496.part12.MediaHeaderBox", "", "", "", "java.lang.String"));
        ajc$tjp_2 = aVar.e(aVar.d("getModificationTime", "org.mp4parser.boxes.iso14496.part12.MediaHeaderBox", "", "", "", "java.util.Date"));
        ajc$tjp_3 = aVar.e(aVar.d("setModificationTime", "org.mp4parser.boxes.iso14496.part12.MediaHeaderBox", "java.util.Date", "modificationTime", "", "void"));
        ajc$tjp_4 = aVar.e(aVar.d("getTimescale", "org.mp4parser.boxes.iso14496.part12.MediaHeaderBox", "", "", "", Constants.LONG));
        ajc$tjp_5 = aVar.e(aVar.d("setTimescale", "org.mp4parser.boxes.iso14496.part12.MediaHeaderBox", Constants.LONG, "timescale", "", "void"));
        ajc$tjp_6 = aVar.e(aVar.d("getDuration", "org.mp4parser.boxes.iso14496.part12.MediaHeaderBox", "", "", "", Constants.LONG));
        ajc$tjp_7 = aVar.e(aVar.d("setDuration", "org.mp4parser.boxes.iso14496.part12.MediaHeaderBox", Constants.LONG, Param.DURATION, "", "void"));
        ajc$tjp_8 = aVar.e(aVar.d("getLanguage", "org.mp4parser.boxes.iso14496.part12.MediaHeaderBox", "", "", "", "java.lang.String"));
        ajc$tjp_9 = aVar.e(aVar.d("setLanguage", "org.mp4parser.boxes.iso14496.part12.MediaHeaderBox", "java.lang.String", "language", "", "void"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        if (getVersion() == 1) {
            this.creationTime = zm.a.d(zm.a.y(byteBuffer));
            this.modificationTime = zm.a.d(zm.a.y(byteBuffer));
            this.timescale = zm.a.x(byteBuffer);
            this.duration = byteBuffer.getLong();
        } else {
            this.creationTime = zm.a.d(zm.a.x(byteBuffer));
            this.modificationTime = zm.a.d(zm.a.x(byteBuffer));
            this.timescale = zm.a.x(byteBuffer);
            this.duration = byteBuffer.getInt();
        }
        if (this.duration < -1) {
            LOG.q("mdhd duration is not in expected range");
        }
        this.language = zm.a.r(byteBuffer);
        zm.a.u(byteBuffer);
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        if (getVersion() == 1) {
            byteBuffer.putLong(zm.a.b(this.creationTime));
            byteBuffer.putLong(zm.a.b(this.modificationTime));
            byteBuffer.putInt((int) this.timescale);
            byteBuffer.putLong(this.duration);
        } else {
            byteBuffer.putInt((int) zm.a.b(this.creationTime));
            byteBuffer.putInt((int) zm.a.b(this.modificationTime));
            byteBuffer.putInt((int) this.timescale);
            byteBuffer.putInt((int) this.duration);
        }
        zm.a.F(byteBuffer, this.language);
        zm.a.G(0, byteBuffer);
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return (getVersion() == 1 ? 32L : 20L) + 4;
    }

    public Date getCreationTime() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.creationTime;
    }

    public long getDuration() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_6, this, this));
        return this.duration;
    }

    public String getLanguage() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_8, this, this));
        return this.language;
    }

    public Date getModificationTime() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_2, this, this));
        return this.modificationTime;
    }

    public long getTimescale() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_4, this, this));
        return this.timescale;
    }

    public void setCreationTime(Date date) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, date));
        this.creationTime = date;
    }

    public void setDuration(long j10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_7, this, this, new Long(j10)));
        this.duration = j10;
    }

    public void setLanguage(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_9, this, this, str));
        this.language = str;
    }

    public void setModificationTime(Date date) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_3, this, this, date));
        this.modificationTime = date;
    }

    public void setTimescale(long j10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_5, this, this, new Long(j10)));
        this.timescale = j10;
    }

    public String toString() {
        StringBuilder h6 = AbstractC4307q.h(tm.a.b(ajc$tjp_10, this, this), "MediaHeaderBox[creationTime=");
        h6.append(getCreationTime());
        h6.append(";modificationTime=");
        h6.append(getModificationTime());
        h6.append(";timescale=");
        h6.append(getTimescale());
        h6.append(";duration=");
        h6.append(getDuration());
        h6.append(";language=");
        h6.append(getLanguage());
        h6.append("]");
        return h6.toString();
    }
}
