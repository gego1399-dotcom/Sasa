package org.mp4parser.boxes.apple;

import java.nio.ByteBuffer;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
import mi.AbstractC4307q;
import sm.a;

/* loaded from: classes4.dex */
public class AppleRecordingYearBox extends AppleDataBox {
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    Date date;

    /* renamed from: df, reason: collision with root package name */
    DateFormat f53664df;

    static {
        ajc$preClinit();
    }

    public AppleRecordingYearBox() {
        super("©day", 1);
        this.date = new Date();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'kk:mm:ssZ");
        this.f53664df = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("AppleRecordingYearBox.java", AppleRecordingYearBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getDate", "org.mp4parser.boxes.apple.AppleRecordingYearBox", "", "", "", "java.util.Date"));
        ajc$tjp_1 = aVar.e(aVar.d("setDate", "org.mp4parser.boxes.apple.AppleRecordingYearBox", "java.util.Date", "date", "", "void"));
    }

    public static String iso8601toRfc822Date(String str) {
        return str.replaceAll("Z$", "+0000").replaceAll("([0-9][0-9]):([0-9][0-9])$", "$1$2");
    }

    public static String rfc822toIso8601Date(String str) {
        return str.replaceAll("\\+0000$", "Z");
    }

    @Override // org.mp4parser.boxes.apple.AppleDataBox
    public int getDataLength() {
        return zm.a.e(rfc822toIso8601Date(this.f53664df.format(this.date))).length;
    }

    public Date getDate() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.date;
    }

    @Override // org.mp4parser.boxes.apple.AppleDataBox
    public void parseData(ByteBuffer byteBuffer) {
        try {
            this.date = this.f53664df.parse(iso8601toRfc822Date(zm.a.s(byteBuffer.remaining(), byteBuffer)));
        } catch (ParseException e10) {
            throw new RuntimeException(e10);
        }
    }

    public void setDate(Date date) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, date));
        this.date = date;
    }

    @Override // org.mp4parser.boxes.apple.AppleDataBox
    public byte[] writeData() {
        return zm.a.e(rfc822toIso8601Date(this.f53664df.format(this.date)));
    }
}
