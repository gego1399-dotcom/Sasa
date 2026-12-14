package org.mp4parser.boxes.apple;

import com.adjust.sdk.Constants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import de.C2959j;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import mi.AbstractC4307q;
import org.mp4parser.support.e;
import sm.a;

/* loaded from: classes4.dex */
public abstract class Utf8AppleDataBox extends AppleDataBox {
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    String value;

    static {
        ajc$preClinit();
    }

    public Utf8AppleDataBox(String str) {
        super(str, 1);
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("Utf8AppleDataBox.java", Utf8AppleDataBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getValue", "org.mp4parser.boxes.apple.Utf8AppleDataBox", "", "", "", "java.lang.String"));
        ajc$tjp_1 = aVar.e(aVar.d("setValue", "org.mp4parser.boxes.apple.Utf8AppleDataBox", "java.lang.String", AppMeasurementSdk.ConditionalUserProperty.VALUE, "", "void"));
    }

    @Override // org.mp4parser.boxes.apple.AppleDataBox
    public int getDataLength() {
        return this.value.getBytes(Charset.forName(Constants.ENCODING)).length;
    }

    public String getValue() {
        C2959j b7 = tm.a.b(ajc$tjp_0, this, this);
        e.a().getClass();
        e.b(b7);
        if (!isParsed()) {
            parseDetails();
        }
        return this.value;
    }

    @Override // org.mp4parser.boxes.apple.AppleDataBox
    public void parseData(ByteBuffer byteBuffer) {
        this.value = zm.a.s(byteBuffer.remaining(), byteBuffer);
    }

    public void setValue(String str) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, str));
        this.value = str;
    }

    @Override // org.mp4parser.boxes.apple.AppleDataBox
    public byte[] writeData() {
        return zm.a.e(this.value);
    }
}
