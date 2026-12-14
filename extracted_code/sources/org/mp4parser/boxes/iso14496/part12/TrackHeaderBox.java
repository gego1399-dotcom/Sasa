package org.mp4parser.boxes.iso14496.part12;

import Am.b;
import com.adjust.sdk.Constants;
import com.huawei.hms.flutter.map.constants.Param;
import de.C2959j;
import java.nio.ByteBuffer;
import java.util.Date;
import mi.AbstractC4307q;
import org.mp4parser.support.c;
import org.mp4parser.support.d;
import org.mp4parser.support.e;
import sm.a;

/* loaded from: classes4.dex */
public class TrackHeaderBox extends c {
    private static b LOG = null;
    public static final String TYPE = "tkhd";
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    private static /* synthetic */ a ajc$tjp_10;
    private static /* synthetic */ a ajc$tjp_11;
    private static /* synthetic */ a ajc$tjp_12;
    private static /* synthetic */ a ajc$tjp_13;
    private static /* synthetic */ a ajc$tjp_14;
    private static /* synthetic */ a ajc$tjp_15;
    private static /* synthetic */ a ajc$tjp_16;
    private static /* synthetic */ a ajc$tjp_17;
    private static /* synthetic */ a ajc$tjp_18;
    private static /* synthetic */ a ajc$tjp_19;
    private static /* synthetic */ a ajc$tjp_2;
    private static /* synthetic */ a ajc$tjp_20;
    private static /* synthetic */ a ajc$tjp_21;
    private static /* synthetic */ a ajc$tjp_22;
    private static /* synthetic */ a ajc$tjp_23;
    private static /* synthetic */ a ajc$tjp_24;
    private static /* synthetic */ a ajc$tjp_25;
    private static /* synthetic */ a ajc$tjp_26;
    private static /* synthetic */ a ajc$tjp_27;
    private static /* synthetic */ a ajc$tjp_28;
    private static /* synthetic */ a ajc$tjp_29;
    private static /* synthetic */ a ajc$tjp_3;
    private static /* synthetic */ a ajc$tjp_4;
    private static /* synthetic */ a ajc$tjp_5;
    private static /* synthetic */ a ajc$tjp_6;
    private static /* synthetic */ a ajc$tjp_7;
    private static /* synthetic */ a ajc$tjp_8;
    private static /* synthetic */ a ajc$tjp_9;
    private int alternateGroup;
    private Date creationTime;
    private long duration;
    private double height;
    private int layer;
    private d matrix;
    private Date modificationTime;
    private long trackId;
    private float volume;
    private double width;

    static {
        ajc$preClinit();
        LOG = Am.d.b(TrackHeaderBox.class);
    }

    public TrackHeaderBox() {
        super(TYPE);
        this.creationTime = new Date(0L);
        this.modificationTime = new Date(0L);
        this.matrix = d.f53704j;
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("TrackHeaderBox.java", TrackHeaderBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getCreationTime", "org.mp4parser.boxes.iso14496.part12.TrackHeaderBox", "", "", "", "java.util.Date"));
        ajc$tjp_1 = aVar.e(aVar.d("setCreationTime", "org.mp4parser.boxes.iso14496.part12.TrackHeaderBox", "java.util.Date", "creationTime", "", "void"));
        ajc$tjp_10 = aVar.e(aVar.d("getAlternateGroup", "org.mp4parser.boxes.iso14496.part12.TrackHeaderBox", "", "", "", "int"));
        ajc$tjp_11 = aVar.e(aVar.d("setAlternateGroup", "org.mp4parser.boxes.iso14496.part12.TrackHeaderBox", "int", "alternateGroup", "", "void"));
        ajc$tjp_12 = aVar.e(aVar.d("getVolume", "org.mp4parser.boxes.iso14496.part12.TrackHeaderBox", "", "", "", "float"));
        ajc$tjp_13 = aVar.e(aVar.d("setVolume", "org.mp4parser.boxes.iso14496.part12.TrackHeaderBox", "float", "volume", "", "void"));
        ajc$tjp_14 = aVar.e(aVar.d("getMatrix", "org.mp4parser.boxes.iso14496.part12.TrackHeaderBox", "", "", "", "org.mp4parser.support.Matrix"));
        ajc$tjp_15 = aVar.e(aVar.d("setMatrix", "org.mp4parser.boxes.iso14496.part12.TrackHeaderBox", "org.mp4parser.support.Matrix", "matrix", "", "void"));
        ajc$tjp_16 = aVar.e(aVar.d("getWidth", "org.mp4parser.boxes.iso14496.part12.TrackHeaderBox", "", "", "", "double"));
        ajc$tjp_17 = aVar.e(aVar.d("setWidth", "org.mp4parser.boxes.iso14496.part12.TrackHeaderBox", "double", Param.WIDTH, "", "void"));
        ajc$tjp_18 = aVar.e(aVar.d("getHeight", "org.mp4parser.boxes.iso14496.part12.TrackHeaderBox", "", "", "", "double"));
        ajc$tjp_19 = aVar.e(aVar.d("setHeight", "org.mp4parser.boxes.iso14496.part12.TrackHeaderBox", "double", Param.HEIGHT, "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("getModificationTime", "org.mp4parser.boxes.iso14496.part12.TrackHeaderBox", "", "", "", "java.util.Date"));
        ajc$tjp_20 = aVar.e(aVar.d("getContent", "org.mp4parser.boxes.iso14496.part12.TrackHeaderBox", "java.nio.ByteBuffer", "byteBuffer", "", "void"));
        ajc$tjp_21 = aVar.e(aVar.d("toString", "org.mp4parser.boxes.iso14496.part12.TrackHeaderBox", "", "", "", "java.lang.String"));
        ajc$tjp_22 = aVar.e(aVar.d("isEnabled", "org.mp4parser.boxes.iso14496.part12.TrackHeaderBox", "", "", "", "boolean"));
        ajc$tjp_23 = aVar.e(aVar.d("setEnabled", "org.mp4parser.boxes.iso14496.part12.TrackHeaderBox", "boolean", "enabled", "", "void"));
        ajc$tjp_24 = aVar.e(aVar.d("isInMovie", "org.mp4parser.boxes.iso14496.part12.TrackHeaderBox", "", "", "", "boolean"));
        ajc$tjp_25 = aVar.e(aVar.d("setInMovie", "org.mp4parser.boxes.iso14496.part12.TrackHeaderBox", "boolean", "inMovie", "", "void"));
        ajc$tjp_26 = aVar.e(aVar.d("isInPreview", "org.mp4parser.boxes.iso14496.part12.TrackHeaderBox", "", "", "", "boolean"));
        ajc$tjp_27 = aVar.e(aVar.d("setInPreview", "org.mp4parser.boxes.iso14496.part12.TrackHeaderBox", "boolean", "inPreview", "", "void"));
        ajc$tjp_28 = aVar.e(aVar.d("isInPoster", "org.mp4parser.boxes.iso14496.part12.TrackHeaderBox", "", "", "", "boolean"));
        ajc$tjp_29 = aVar.e(aVar.d("setInPoster", "org.mp4parser.boxes.iso14496.part12.TrackHeaderBox", "boolean", "inPoster", "", "void"));
        ajc$tjp_3 = aVar.e(aVar.d("setModificationTime", "org.mp4parser.boxes.iso14496.part12.TrackHeaderBox", "java.util.Date", "modificationTime", "", "void"));
        ajc$tjp_4 = aVar.e(aVar.d("getTrackId", "org.mp4parser.boxes.iso14496.part12.TrackHeaderBox", "", "", "", Constants.LONG));
        ajc$tjp_5 = aVar.e(aVar.d("setTrackId", "org.mp4parser.boxes.iso14496.part12.TrackHeaderBox", Constants.LONG, "trackId", "", "void"));
        ajc$tjp_6 = aVar.e(aVar.d("getDuration", "org.mp4parser.boxes.iso14496.part12.TrackHeaderBox", "", "", "", Constants.LONG));
        ajc$tjp_7 = aVar.e(aVar.d("setDuration", "org.mp4parser.boxes.iso14496.part12.TrackHeaderBox", Constants.LONG, Param.DURATION, "", "void"));
        ajc$tjp_8 = aVar.e(aVar.d("getLayer", "org.mp4parser.boxes.iso14496.part12.TrackHeaderBox", "", "", "", "int"));
        ajc$tjp_9 = aVar.e(aVar.d("setLayer", "org.mp4parser.boxes.iso14496.part12.TrackHeaderBox", "int", "layer", "", "void"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        if (getVersion() == 1) {
            this.creationTime = zm.a.d(zm.a.y(byteBuffer));
            this.modificationTime = zm.a.d(zm.a.y(byteBuffer));
            this.trackId = zm.a.x(byteBuffer);
            zm.a.x(byteBuffer);
            this.duration = byteBuffer.getLong();
        } else {
            this.creationTime = zm.a.d(zm.a.x(byteBuffer));
            this.modificationTime = zm.a.d(zm.a.x(byteBuffer));
            this.trackId = zm.a.x(byteBuffer);
            zm.a.x(byteBuffer);
            this.duration = byteBuffer.getInt();
        }
        if (this.duration < -1) {
            LOG.q("tkhd duration is not in expected range");
        }
        zm.a.x(byteBuffer);
        zm.a.x(byteBuffer);
        this.layer = zm.a.u(byteBuffer);
        this.alternateGroup = zm.a.u(byteBuffer);
        this.volume = zm.a.q(byteBuffer);
        zm.a.u(byteBuffer);
        this.matrix = d.a(byteBuffer);
        this.width = zm.a.p(byteBuffer);
        this.height = zm.a.p(byteBuffer);
    }

    public int getAlternateGroup() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_10, this, this));
        return this.alternateGroup;
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        C2959j c2 = tm.a.c(ajc$tjp_20, this, this, byteBuffer);
        e.a().getClass();
        e.b(c2);
        writeVersionAndFlags(byteBuffer);
        if (getVersion() == 1) {
            byteBuffer.putLong(zm.a.b(this.creationTime));
            byteBuffer.putLong(zm.a.b(this.modificationTime));
            byteBuffer.putInt((int) this.trackId);
            byteBuffer.putInt((int) 0);
            byteBuffer.putLong(this.duration);
        } else {
            byteBuffer.putInt((int) zm.a.b(this.creationTime));
            byteBuffer.putInt((int) zm.a.b(this.modificationTime));
            byteBuffer.putInt((int) this.trackId);
            byteBuffer.putInt((int) 0);
            byteBuffer.putInt((int) this.duration);
        }
        int i10 = (int) 0;
        byteBuffer.putInt(i10);
        byteBuffer.putInt(i10);
        zm.a.G(this.layer, byteBuffer);
        zm.a.G(this.alternateGroup, byteBuffer);
        zm.a.E(byteBuffer, this.volume);
        zm.a.G(0, byteBuffer);
        this.matrix.b(byteBuffer);
        zm.a.D(byteBuffer, this.width);
        zm.a.D(byteBuffer, this.height);
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return (getVersion() == 1 ? 36L : 24L) + 60;
    }

    public Date getCreationTime() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.creationTime;
    }

    public long getDuration() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_6, this, this));
        return this.duration;
    }

    public double getHeight() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_18, this, this));
        return this.height;
    }

    public int getLayer() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_8, this, this));
        return this.layer;
    }

    public d getMatrix() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_14, this, this));
        return this.matrix;
    }

    public Date getModificationTime() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_2, this, this));
        return this.modificationTime;
    }

    public long getTrackId() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_4, this, this));
        return this.trackId;
    }

    public float getVolume() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_12, this, this));
        return this.volume;
    }

    public double getWidth() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_16, this, this));
        return this.width;
    }

    public boolean isEnabled() {
        C2959j b7 = tm.a.b(ajc$tjp_22, this, this);
        e.a().getClass();
        e.b(b7);
        return (getFlags() & 1) > 0;
    }

    public boolean isInMovie() {
        C2959j b7 = tm.a.b(ajc$tjp_24, this, this);
        e.a().getClass();
        e.b(b7);
        return (getFlags() & 2) > 0;
    }

    public boolean isInPoster() {
        C2959j b7 = tm.a.b(ajc$tjp_28, this, this);
        e.a().getClass();
        e.b(b7);
        return (getFlags() & 8) > 0;
    }

    public boolean isInPreview() {
        C2959j b7 = tm.a.b(ajc$tjp_26, this, this);
        e.a().getClass();
        e.b(b7);
        return (getFlags() & 4) > 0;
    }

    public void setAlternateGroup(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_11, this, this, new Integer(i10)));
        this.alternateGroup = i10;
    }

    public void setCreationTime(Date date) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, date));
        this.creationTime = date;
        if (zm.a.b(date) >= 4294967296L) {
            setVersion(1);
        }
    }

    public void setDuration(long j10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_7, this, this, new Long(j10)));
        this.duration = j10;
        if (j10 >= 4294967296L) {
            setFlags(1);
        }
    }

    public void setEnabled(boolean z5) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_23, this, this, new Boolean(z5)));
        if (z5) {
            setFlags(getFlags() | 1);
        } else {
            setFlags(getFlags() & (-2));
        }
    }

    public void setHeight(double d7) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_19, this, this, new Double(d7)));
        this.height = d7;
    }

    public void setInMovie(boolean z5) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_25, this, this, new Boolean(z5)));
        if (z5) {
            setFlags(getFlags() | 2);
        } else {
            setFlags(getFlags() & (-3));
        }
    }

    public void setInPoster(boolean z5) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_29, this, this, new Boolean(z5)));
        if (z5) {
            setFlags(getFlags() | 8);
        } else {
            setFlags(getFlags() & (-9));
        }
    }

    public void setInPreview(boolean z5) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_27, this, this, new Boolean(z5)));
        if (z5) {
            setFlags(getFlags() | 4);
        } else {
            setFlags(getFlags() & (-5));
        }
    }

    public void setLayer(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_9, this, this, new Integer(i10)));
        this.layer = i10;
    }

    public void setMatrix(d dVar) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_15, this, this, dVar));
        this.matrix = dVar;
    }

    public void setModificationTime(Date date) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_3, this, this, date));
        this.modificationTime = date;
        if (zm.a.b(date) >= 4294967296L) {
            setVersion(1);
        }
    }

    public void setTrackId(long j10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_5, this, this, new Long(j10)));
        this.trackId = j10;
    }

    public void setVolume(float f6) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_13, this, this, new Float(f6)));
        this.volume = f6;
    }

    public void setWidth(double d7) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_17, this, this, new Double(d7)));
        this.width = d7;
    }

    public String toString() {
        StringBuilder h6 = AbstractC4307q.h(tm.a.b(ajc$tjp_21, this, this), "TrackHeaderBox[creationTime=");
        h6.append(getCreationTime());
        h6.append(";modificationTime=");
        h6.append(getModificationTime());
        h6.append(";trackId=");
        h6.append(getTrackId());
        h6.append(";duration=");
        h6.append(getDuration());
        h6.append(";layer=");
        h6.append(getLayer());
        h6.append(";alternateGroup=");
        h6.append(getAlternateGroup());
        h6.append(";volume=");
        h6.append(getVolume());
        h6.append(";matrix=");
        h6.append(this.matrix);
        h6.append(";width=");
        h6.append(getWidth());
        h6.append(";height=");
        h6.append(getHeight());
        h6.append("]");
        return h6.toString();
    }
}
