package org.mp4parser.boxes.threegpp.ts26244;

import com.huawei.hms.flutter.map.constants.Param;
import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import org.mp4parser.support.c;
import sm.a;

/* loaded from: classes4.dex */
public class LocationInformationBox extends c {
    public static final String TYPE = "loci";
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    private static /* synthetic */ a ajc$tjp_10;
    private static /* synthetic */ a ajc$tjp_11;
    private static /* synthetic */ a ajc$tjp_12;
    private static /* synthetic */ a ajc$tjp_13;
    private static /* synthetic */ a ajc$tjp_14;
    private static /* synthetic */ a ajc$tjp_15;
    private static /* synthetic */ a ajc$tjp_2;
    private static /* synthetic */ a ajc$tjp_3;
    private static /* synthetic */ a ajc$tjp_4;
    private static /* synthetic */ a ajc$tjp_5;
    private static /* synthetic */ a ajc$tjp_6;
    private static /* synthetic */ a ajc$tjp_7;
    private static /* synthetic */ a ajc$tjp_8;
    private static /* synthetic */ a ajc$tjp_9;
    private String additionalNotes;
    private double altitude;
    private String astronomicalBody;
    private String language;
    private double latitude;
    private double longitude;
    private String name;
    private int role;

    static {
        ajc$preClinit();
    }

    public LocationInformationBox() {
        super(TYPE);
        this.name = "";
        this.astronomicalBody = "";
        this.additionalNotes = "";
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("LocationInformationBox.java", LocationInformationBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getLanguage", "org.mp4parser.boxes.threegpp.ts26244.LocationInformationBox", "", "", "", "java.lang.String"));
        ajc$tjp_1 = aVar.e(aVar.d("setLanguage", "org.mp4parser.boxes.threegpp.ts26244.LocationInformationBox", "java.lang.String", "language", "", "void"));
        ajc$tjp_10 = aVar.e(aVar.d("getAltitude", "org.mp4parser.boxes.threegpp.ts26244.LocationInformationBox", "", "", "", "double"));
        ajc$tjp_11 = aVar.e(aVar.d("setAltitude", "org.mp4parser.boxes.threegpp.ts26244.LocationInformationBox", "double", Param.ALTITUDE, "", "void"));
        ajc$tjp_12 = aVar.e(aVar.d("getAstronomicalBody", "org.mp4parser.boxes.threegpp.ts26244.LocationInformationBox", "", "", "", "java.lang.String"));
        ajc$tjp_13 = aVar.e(aVar.d("setAstronomicalBody", "org.mp4parser.boxes.threegpp.ts26244.LocationInformationBox", "java.lang.String", "astronomicalBody", "", "void"));
        ajc$tjp_14 = aVar.e(aVar.d("getAdditionalNotes", "org.mp4parser.boxes.threegpp.ts26244.LocationInformationBox", "", "", "", "java.lang.String"));
        ajc$tjp_15 = aVar.e(aVar.d("setAdditionalNotes", "org.mp4parser.boxes.threegpp.ts26244.LocationInformationBox", "java.lang.String", "additionalNotes", "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("getName", "org.mp4parser.boxes.threegpp.ts26244.LocationInformationBox", "", "", "", "java.lang.String"));
        ajc$tjp_3 = aVar.e(aVar.d("setName", "org.mp4parser.boxes.threegpp.ts26244.LocationInformationBox", "java.lang.String", "name", "", "void"));
        ajc$tjp_4 = aVar.e(aVar.d("getRole", "org.mp4parser.boxes.threegpp.ts26244.LocationInformationBox", "", "", "", "int"));
        ajc$tjp_5 = aVar.e(aVar.d("setRole", "org.mp4parser.boxes.threegpp.ts26244.LocationInformationBox", "int", "role", "", "void"));
        ajc$tjp_6 = aVar.e(aVar.d("getLongitude", "org.mp4parser.boxes.threegpp.ts26244.LocationInformationBox", "", "", "", "double"));
        ajc$tjp_7 = aVar.e(aVar.d("setLongitude", "org.mp4parser.boxes.threegpp.ts26244.LocationInformationBox", "double", Param.LONGITUDE, "", "void"));
        ajc$tjp_8 = aVar.e(aVar.d("getLatitude", "org.mp4parser.boxes.threegpp.ts26244.LocationInformationBox", "", "", "", "double"));
        ajc$tjp_9 = aVar.e(aVar.d("setLatitude", "org.mp4parser.boxes.threegpp.ts26244.LocationInformationBox", "double", Param.LATITUDE, "", "void"));
    }

    @Override // org.mp4parser.support.a
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        this.language = zm.a.r(byteBuffer);
        this.name = zm.a.t(byteBuffer);
        this.role = zm.a.a(byteBuffer.get());
        this.longitude = zm.a.p(byteBuffer);
        this.latitude = zm.a.p(byteBuffer);
        this.altitude = zm.a.p(byteBuffer);
        this.astronomicalBody = zm.a.t(byteBuffer);
        this.additionalNotes = zm.a.t(byteBuffer);
    }

    public String getAdditionalNotes() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_14, this, this));
        return this.additionalNotes;
    }

    public double getAltitude() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_10, this, this));
        return this.altitude;
    }

    public String getAstronomicalBody() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_12, this, this));
        return this.astronomicalBody;
    }

    @Override // org.mp4parser.support.a
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        zm.a.F(byteBuffer, this.language);
        byteBuffer.put(zm.a.e(this.name));
        byteBuffer.put((byte) 0);
        byteBuffer.put((byte) (this.role & 255));
        zm.a.D(byteBuffer, this.longitude);
        zm.a.D(byteBuffer, this.latitude);
        zm.a.D(byteBuffer, this.altitude);
        byteBuffer.put(zm.a.e(this.astronomicalBody));
        byteBuffer.put((byte) 0);
        byteBuffer.put(zm.a.e(this.additionalNotes));
        byteBuffer.put((byte) 0);
    }

    @Override // org.mp4parser.support.a
    public long getContentSize() {
        return zm.a.e(this.name).length + 22 + zm.a.e(this.astronomicalBody).length + zm.a.e(this.additionalNotes).length;
    }

    public String getLanguage() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.language;
    }

    public double getLatitude() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_8, this, this));
        return this.latitude;
    }

    public double getLongitude() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_6, this, this));
        return this.longitude;
    }

    public String getName() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_2, this, this));
        return this.name;
    }

    public int getRole() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_4, this, this));
        return this.role;
    }

    public void setAdditionalNotes(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_15, this, this, str));
        this.additionalNotes = str;
    }

    public void setAltitude(double d7) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_11, this, this, new Double(d7)));
        this.altitude = d7;
    }

    public void setAstronomicalBody(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_13, this, this, str));
        this.astronomicalBody = str;
    }

    public void setLanguage(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, str));
        this.language = str;
    }

    public void setLatitude(double d7) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_9, this, this, new Double(d7)));
        this.latitude = d7;
    }

    public void setLongitude(double d7) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_7, this, this, new Double(d7)));
        this.longitude = d7;
    }

    public void setName(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_3, this, this, str));
        this.name = str;
    }

    public void setRole(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_5, this, this, new Integer(i10)));
        this.role = i10;
    }
}
