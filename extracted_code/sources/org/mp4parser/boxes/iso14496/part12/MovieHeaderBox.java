package org.mp4parser.boxes.iso14496.part12;

import Am.b;
import com.adjust.sdk.Constants;
import com.huawei.hms.flutter.map.constants.Param;
import java.nio.ByteBuffer;
import java.util.Date;
import mi.AbstractC4307q;
import org.mp4parser.support.c;
import org.mp4parser.support.d;
import sm.a;

/* loaded from: classes4.dex */
public class MovieHeaderBox extends c {
    private static b LOG = null;
    public static final String TYPE = "mvhd";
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
    private static /* synthetic */ a ajc$tjp_3;
    private static /* synthetic */ a ajc$tjp_4;
    private static /* synthetic */ a ajc$tjp_5;
    private static /* synthetic */ a ajc$tjp_6;
    private static /* synthetic */ a ajc$tjp_7;
    private static /* synthetic */ a ajc$tjp_8;
    private static /* synthetic */ a ajc$tjp_9;
    private Date creationTime;
    private int currentTime;
    private long duration;
    private d matrix;
    private Date modificationTime;
    private long nextTrackId;
    private int posterTime;
    private int previewDuration;
    private int previewTime;
    private double rate;
    private int selectionDuration;
    private int selectionTime;
    private long timescale;
    private float volume;

    static {
        ajc$preClinit();
        LOG = Am.d.b(MovieHeaderBox.class);
    }

    public MovieHeaderBox() {
        super(TYPE);
        this.rate = 1.0d;
        this.volume = 1.0f;
        this.matrix = d.f53704j;
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("MovieHeaderBox.java", MovieHeaderBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getCreationTime", "org.mp4parser.boxes.iso14496.part12.MovieHeaderBox", "", "", "", "java.util.Date"));
        ajc$tjp_1 = aVar.e(aVar.d("setCreationTime", "org.mp4parser.boxes.iso14496.part12.MovieHeaderBox", "java.util.Date", "creationTime", "", "void"));
        ajc$tjp_10 = aVar.e(aVar.d("getVolume", "org.mp4parser.boxes.iso14496.part12.MovieHeaderBox", "", "", "", "float"));
        ajc$tjp_11 = aVar.e(aVar.d("setVolume", "org.mp4parser.boxes.iso14496.part12.MovieHeaderBox", "float", "volume", "", "void"));
        ajc$tjp_12 = aVar.e(aVar.d("getMatrix", "org.mp4parser.boxes.iso14496.part12.MovieHeaderBox", "", "", "", "org.mp4parser.support.Matrix"));
        ajc$tjp_13 = aVar.e(aVar.d("setMatrix", "org.mp4parser.boxes.iso14496.part12.MovieHeaderBox", "org.mp4parser.support.Matrix", "matrix", "", "void"));
        ajc$tjp_14 = aVar.e(aVar.d("getNextTrackId", "org.mp4parser.boxes.iso14496.part12.MovieHeaderBox", "", "", "", Constants.LONG));
        ajc$tjp_15 = aVar.e(aVar.d("setNextTrackId", "org.mp4parser.boxes.iso14496.part12.MovieHeaderBox", Constants.LONG, "nextTrackId", "", "void"));
        ajc$tjp_16 = aVar.e(aVar.d("toString", "org.mp4parser.boxes.iso14496.part12.MovieHeaderBox", "", "", "", "java.lang.String"));
        ajc$tjp_17 = aVar.e(aVar.d("getPreviewTime", "org.mp4parser.boxes.iso14496.part12.MovieHeaderBox", "", "", "", "int"));
        ajc$tjp_18 = aVar.e(aVar.d("setPreviewTime", "org.mp4parser.boxes.iso14496.part12.MovieHeaderBox", "int", "previewTime", "", "void"));
        ajc$tjp_19 = aVar.e(aVar.d("getPreviewDuration", "org.mp4parser.boxes.iso14496.part12.MovieHeaderBox", "", "", "", "int"));
        ajc$tjp_2 = aVar.e(aVar.d("getModificationTime", "org.mp4parser.boxes.iso14496.part12.MovieHeaderBox", "", "", "", "java.util.Date"));
        ajc$tjp_20 = aVar.e(aVar.d("setPreviewDuration", "org.mp4parser.boxes.iso14496.part12.MovieHeaderBox", "int", "previewDuration", "", "void"));
        ajc$tjp_21 = aVar.e(aVar.d("getPosterTime", "org.mp4parser.boxes.iso14496.part12.MovieHeaderBox", "", "", "", "int"));
        ajc$tjp_22 = aVar.e(aVar.d("setPosterTime", "org.mp4parser.boxes.iso14496.part12.MovieHeaderBox", "int", "posterTime", "", "void"));
        ajc$tjp_23 = aVar.e(aVar.d("getSelectionTime", "org.mp4parser.boxes.iso14496.part12.MovieHeaderBox", "", "", "", "int"));
        ajc$tjp_24 = aVar.e(aVar.d("setSelectionTime", "org.mp4parser.boxes.iso14496.part12.MovieHeaderBox", "int", "selectionTime", "", "void"));
        ajc$tjp_25 = aVar.e(aVar.d("getSelectionDuration", "org.mp4parser.boxes.iso14496.part12.MovieHeaderBox", "", "", "", "int"));
        ajc$tjp_26 = aVar.e(aVar.d("setSelectionDuration", "org.mp4parser.boxes.iso14496.part12.MovieHeaderBox", "int", "selectionDuration", "", "void"));
        ajc$tjp_27 = aVar.e(aVar.d("getCurrentTime", "org.mp4parser.boxes.iso14496.part12.MovieHeaderBox", "", "", "", "int"));
        ajc$tjp_28 = aVar.e(aVar.d("setCurrentTime", "org.mp4parser.boxes.iso14496.part12.MovieHeaderBox", "int", "currentTime", "", "void"));
        ajc$tjp_3 = aVar.e(aVar.d("setModificationTime", "org.mp4parser.boxes.iso14496.part12.MovieHeaderBox", "java.util.Date", "modificationTime", "", "void"));
        ajc$tjp_4 = aVar.e(aVar.d("getTimescale", "org.mp4parser.boxes.iso14496.part12.MovieHeaderBox", "", "", "", Constants.LONG));
        ajc$tjp_5 = aVar.e(aVar.d("setTimescale", "org.mp4parser.boxes.iso14496.part12.MovieHeaderBox", Constants.LONG, "timescale", "", "void"));
        ajc$tjp_6 = aVar.e(aVar.d("getDuration", "org.mp4parser.boxes.iso14496.part12.MovieHeaderBox", "", "", "", Constants.LONG));
        ajc$tjp_7 = aVar.e(aVar.d("setDuration", "org.mp4parser.boxes.iso14496.part12.MovieHeaderBox", Constants.LONG, Param.DURATION, "", "void"));
        ajc$tjp_8 = aVar.e(aVar.d("getRate", "org.mp4parser.boxes.iso14496.part12.MovieHeaderBox", "", "", "", "double"));
        ajc$tjp_9 = aVar.e(aVar.d("setRate", "org.mp4parser.boxes.iso14496.part12.MovieHeaderBox", "double", "rate", "", "void"));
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
            LOG.q("mvhd duration is not in expected range");
        }
        this.rate = zm.a.p(byteBuffer);
        this.volume = zm.a.q(byteBuffer);
        zm.a.u(byteBuffer);
        zm.a.x(byteBuffer);
        zm.a.x(byteBuffer);
        this.matrix = d.a(byteBuffer);
        this.previewTime = byteBuffer.getInt();
        this.previewDuration = byteBuffer.getInt();
        this.posterTime = byteBuffer.getInt();
        this.selectionTime = byteBuffer.getInt();
        this.selectionDuration = byteBuffer.getInt();
        this.currentTime = byteBuffer.getInt();
        this.nextTrackId = zm.a.x(byteBuffer);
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
        zm.a.D(byteBuffer, this.rate);
        zm.a.E(byteBuffer, this.volume);
        zm.a.G(0, byteBuffer);
        int i10 = (int) 0;
        byteBuffer.putInt(i10);
        byteBuffer.putInt(i10);
        this.matrix.b(byteBuffer);
        byteBuffer.putInt(this.previewTime);
        byteBuffer.putInt(this.previewDuration);
        byteBuffer.putInt(this.posterTime);
        byteBuffer.putInt(this.selectionTime);
        byteBuffer.putInt(this.selectionDuration);
        byteBuffer.putInt(this.currentTime);
        byteBuffer.putInt((int) this.nextTrackId);
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return (getVersion() == 1 ? 32L : 20L) + 80;
    }

    public Date getCreationTime() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.creationTime;
    }

    public int getCurrentTime() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_27, this, this));
        return this.currentTime;
    }

    public long getDuration() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_6, this, this));
        return this.duration;
    }

    public d getMatrix() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_12, this, this));
        return this.matrix;
    }

    public Date getModificationTime() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_2, this, this));
        return this.modificationTime;
    }

    public long getNextTrackId() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_14, this, this));
        return this.nextTrackId;
    }

    public int getPosterTime() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_21, this, this));
        return this.posterTime;
    }

    public int getPreviewDuration() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_19, this, this));
        return this.previewDuration;
    }

    public int getPreviewTime() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_17, this, this));
        return this.previewTime;
    }

    public double getRate() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_8, this, this));
        return this.rate;
    }

    public int getSelectionDuration() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_25, this, this));
        return this.selectionDuration;
    }

    public int getSelectionTime() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_23, this, this));
        return this.selectionTime;
    }

    public long getTimescale() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_4, this, this));
        return this.timescale;
    }

    public float getVolume() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_10, this, this));
        return this.volume;
    }

    public void setCreationTime(Date date) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, date));
        this.creationTime = date;
        if (zm.a.b(date) >= 4294967296L) {
            setVersion(1);
        }
    }

    public void setCurrentTime(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_28, this, this, new Integer(i10)));
        this.currentTime = i10;
    }

    public void setDuration(long j10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_7, this, this, new Long(j10)));
        this.duration = j10;
        if (j10 >= 4294967296L) {
            setVersion(1);
        }
    }

    public void setMatrix(d dVar) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_13, this, this, dVar));
        this.matrix = dVar;
    }

    public void setModificationTime(Date date) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_3, this, this, date));
        this.modificationTime = date;
        if (zm.a.b(date) >= 4294967296L) {
            setVersion(1);
        }
    }

    public void setNextTrackId(long j10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_15, this, this, new Long(j10)));
        this.nextTrackId = j10;
    }

    public void setPosterTime(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_22, this, this, new Integer(i10)));
        this.posterTime = i10;
    }

    public void setPreviewDuration(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_20, this, this, new Integer(i10)));
        this.previewDuration = i10;
    }

    public void setPreviewTime(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_18, this, this, new Integer(i10)));
        this.previewTime = i10;
    }

    public void setRate(double d7) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_9, this, this, new Double(d7)));
        this.rate = d7;
    }

    public void setSelectionDuration(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_26, this, this, new Integer(i10)));
        this.selectionDuration = i10;
    }

    public void setSelectionTime(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_24, this, this, new Integer(i10)));
        this.selectionTime = i10;
    }

    public void setTimescale(long j10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_5, this, this, new Long(j10)));
        this.timescale = j10;
    }

    public void setVolume(float f6) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_11, this, this, new Float(f6)));
        this.volume = f6;
    }

    public String toString() {
        StringBuilder h6 = AbstractC4307q.h(tm.a.b(ajc$tjp_16, this, this), "MovieHeaderBox[creationTime=");
        h6.append(getCreationTime());
        h6.append(";modificationTime=");
        h6.append(getModificationTime());
        h6.append(";timescale=");
        h6.append(getTimescale());
        h6.append(";duration=");
        h6.append(getDuration());
        h6.append(";rate=");
        h6.append(getRate());
        h6.append(";volume=");
        h6.append(getVolume());
        h6.append(";matrix=");
        h6.append(this.matrix);
        h6.append(";nextTrackId=");
        h6.append(getNextTrackId());
        h6.append("]");
        return h6.toString();
    }
}
