package org.mp4parser.boxes.apple;

import com.adjust.sdk.Constants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import de.C2959j;
import java.nio.ByteBuffer;
import mi.AbstractC4307q;
import org.mp4parser.support.e;
import sm.a;

/* loaded from: classes4.dex */
public abstract class AppleVariableSignedIntegerBox extends AppleDataBox {
    private static /* synthetic */ a ajc$tjp_0;
    private static /* synthetic */ a ajc$tjp_1;
    private static /* synthetic */ a ajc$tjp_2;
    private static /* synthetic */ a ajc$tjp_3;
    int intLength;
    long value;

    static {
        ajc$preClinit();
    }

    public AppleVariableSignedIntegerBox(String str) {
        super(str, 15);
        this.intLength = 1;
    }

    private static /* synthetic */ void ajc$preClinit() {
        tm.a aVar = new tm.a("AppleVariableSignedIntegerBox.java", AppleVariableSignedIntegerBox.class);
        ajc$tjp_0 = aVar.e(aVar.d("getIntLength", "org.mp4parser.boxes.apple.AppleVariableSignedIntegerBox", "", "", "", "int"));
        ajc$tjp_1 = aVar.e(aVar.d("setIntLength", "org.mp4parser.boxes.apple.AppleVariableSignedIntegerBox", "int", "intLength", "", "void"));
        ajc$tjp_2 = aVar.e(aVar.d("getValue", "org.mp4parser.boxes.apple.AppleVariableSignedIntegerBox", "", "", "", Constants.LONG));
        ajc$tjp_3 = aVar.e(aVar.d("setValue", "org.mp4parser.boxes.apple.AppleVariableSignedIntegerBox", Constants.LONG, AppMeasurementSdk.ConditionalUserProperty.VALUE, "", "void"));
    }

    @Override // org.mp4parser.boxes.apple.AppleDataBox
    public int getDataLength() {
        return this.intLength;
    }

    public int getIntLength() {
        AbstractC4307q.k(tm.a.b(ajc$tjp_0, this, this));
        return this.intLength;
    }

    public long getValue() {
        C2959j b7 = tm.a.b(ajc$tjp_2, this, this);
        e.a().getClass();
        e.b(b7);
        if (!isParsed()) {
            parseDetails();
        }
        return this.value;
    }

    @Override // org.mp4parser.boxes.apple.AppleDataBox
    public void parseData(ByteBuffer byteBuffer) {
        int remaining = byteBuffer.remaining();
        this.value = zm.a.m(remaining, byteBuffer);
        this.intLength = remaining;
    }

    public void setIntLength(int i10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_1, this, this, new Integer(i10)));
        this.intLength = i10;
    }

    public void setValue(long j10) {
        AbstractC4307q.k(tm.a.c(ajc$tjp_3, this, this, new Long(j10)));
        if (j10 <= 127 && j10 > -128) {
            this.intLength = 1;
        } else if (j10 <= 32767 && j10 > -32768 && this.intLength < 2) {
            this.intLength = 2;
        } else if (j10 > 8388607 || j10 <= -8388608 || this.intLength >= 3) {
            this.intLength = 4;
        } else {
            this.intLength = 3;
        }
        this.value = j10;
    }

    @Override // org.mp4parser.boxes.apple.AppleDataBox
    public byte[] writeData() {
        int dataLength = getDataLength();
        ByteBuffer wrap = ByteBuffer.wrap(new byte[dataLength]);
        zm.a.B(this.value, wrap, dataLength);
        return wrap.array();
    }
}
