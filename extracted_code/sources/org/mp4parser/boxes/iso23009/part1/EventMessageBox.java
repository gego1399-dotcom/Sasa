package org.mp4parser.boxes.iso23009.part1;

import com.adjust.sdk.Constants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import io.sentry.protocol.User;
import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import org.mp4parser.support.c;
import sm.a;

/* loaded from: classes4.dex */
public class EventMessageBox extends c {
    public static final String TYPE = "emsg";
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    private static /* synthetic */ a ajc$tjp_10;
    private static /* synthetic */ a ajc$tjp_11;
    private static /* synthetic */ a ajc$tjp_12;
    private static /* synthetic */ a ajc$tjp_13;
    private static /* synthetic */ a ajc$tjp_2;
    private static /* synthetic */ a ajc$tjp_3;
    private static /* synthetic */ a ajc$tjp_4;
    private static /* synthetic */ a ajc$tjp_5;
    private static /* synthetic */ a ajc$tjp_6;
    private static /* synthetic */ a ajc$tjp_7;
    private static /* synthetic */ a ajc$tjp_8;
    private static /* synthetic */ a ajc$tjp_9;
    long eventDuration;

    /* renamed from: id, reason: collision with root package name */
    long f53692id;
    byte[] messageData;
    long presentationTimeDelta;
    String schemeIdUri;
    long timescale;
    String value;

    static {
        ajc$preClinit();
    }

    public EventMessageBox() {
        super(TYPE);
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("EventMessageBox.java", EventMessageBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getSchemeIdUri", "org.mp4parser.boxes.iso23009.part1.EventMessageBox", "", "", "", "java.lang.String"));
        ajc$tjp_1 = aVar.e(aVar.d("setSchemeIdUri", "org.mp4parser.boxes.iso23009.part1.EventMessageBox", "java.lang.String", "schemeIdUri", "", "void"));
        ajc$tjp_10 = aVar.e(aVar.d("getId", "org.mp4parser.boxes.iso23009.part1.EventMessageBox", "", "", "", Constants.LONG));
        ajc$tjp_11 = aVar.e(aVar.d("setId", "org.mp4parser.boxes.iso23009.part1.EventMessageBox", Constants.LONG, User.JsonKeys.ID, "", "void"));
        ajc$tjp_12 = aVar.e(aVar.d("getMessageData", "org.mp4parser.boxes.iso23009.part1.EventMessageBox", "", "", "", "[B"));
        ajc$tjp_13 = aVar.e(aVar.d("setMessageData", "org.mp4parser.boxes.iso23009.part1.EventMessageBox", "[B", "messageData", "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("getValue", "org.mp4parser.boxes.iso23009.part1.EventMessageBox", "", "", "", "java.lang.String"));
        ajc$tjp_3 = aVar.e(aVar.d("setValue", "org.mp4parser.boxes.iso23009.part1.EventMessageBox", "java.lang.String", AppMeasurementSdk.ConditionalUserProperty.VALUE, "", "void"));
        ajc$tjp_4 = aVar.e(aVar.d("getTimescale", "org.mp4parser.boxes.iso23009.part1.EventMessageBox", "", "", "", Constants.LONG));
        ajc$tjp_5 = aVar.e(aVar.d("setTimescale", "org.mp4parser.boxes.iso23009.part1.EventMessageBox", Constants.LONG, "timescale", "", "void"));
        ajc$tjp_6 = aVar.e(aVar.d("getPresentationTimeDelta", "org.mp4parser.boxes.iso23009.part1.EventMessageBox", "", "", "", Constants.LONG));
        ajc$tjp_7 = aVar.e(aVar.d("setPresentationTimeDelta", "org.mp4parser.boxes.iso23009.part1.EventMessageBox", Constants.LONG, "presentationTimeDelta", "", "void"));
        ajc$tjp_8 = aVar.e(aVar.d("getEventDuration", "org.mp4parser.boxes.iso23009.part1.EventMessageBox", "", "", "", Constants.LONG));
        ajc$tjp_9 = aVar.e(aVar.d("setEventDuration", "org.mp4parser.boxes.iso23009.part1.EventMessageBox", Constants.LONG, "eventDuration", "", "void"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        this.schemeIdUri = zm.a.t(byteBuffer);
        this.value = zm.a.t(byteBuffer);
        this.timescale = zm.a.x(byteBuffer);
        this.presentationTimeDelta = zm.a.x(byteBuffer);
        this.eventDuration = zm.a.x(byteBuffer);
        this.f53692id = zm.a.x(byteBuffer);
        byte[] bArr = new byte[byteBuffer.remaining()];
        this.messageData = bArr;
        byteBuffer.get(bArr);
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        byteBuffer.put(zm.a.e(this.schemeIdUri));
        byte b7 = (byte) 0;
        byteBuffer.put(b7);
        byteBuffer.put(zm.a.e(this.value));
        byteBuffer.put(b7);
        byteBuffer.putInt((int) this.timescale);
        byteBuffer.putInt((int) this.presentationTimeDelta);
        byteBuffer.putInt((int) this.eventDuration);
        byteBuffer.putInt((int) this.f53692id);
        byteBuffer.put(this.messageData);
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return zm.a.A(this.value) + zm.a.A(this.schemeIdUri) + 22 + this.messageData.length;
    }

    public long getEventDuration() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_8, this, this));
        return this.eventDuration;
    }

    public long getId() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_10, this, this));
        return this.f53692id;
    }

    public byte[] getMessageData() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_12, this, this));
        return this.messageData;
    }

    public long getPresentationTimeDelta() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_6, this, this));
        return this.presentationTimeDelta;
    }

    public String getSchemeIdUri() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.schemeIdUri;
    }

    public long getTimescale() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_4, this, this));
        return this.timescale;
    }

    public String getValue() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_2, this, this));
        return this.value;
    }

    public void setEventDuration(long j10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_9, this, this, new Long(j10)));
        this.eventDuration = j10;
    }

    public void setId(long j10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_11, this, this, new Long(j10)));
        this.f53692id = j10;
    }

    public void setMessageData(byte[] bArr) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_13, this, this, bArr));
        this.messageData = bArr;
    }

    public void setPresentationTimeDelta(long j10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_7, this, this, new Long(j10)));
        this.presentationTimeDelta = j10;
    }

    public void setSchemeIdUri(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, str));
        this.schemeIdUri = str;
    }

    public void setTimescale(long j10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_5, this, this, new Long(j10)));
        this.timescale = j10;
    }

    public void setValue(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_3, this, this, str));
        this.value = str;
    }
}
