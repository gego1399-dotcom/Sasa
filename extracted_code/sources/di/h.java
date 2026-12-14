package di;

import Sh.t;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class h extends t {

    /* renamed from: a, reason: collision with root package name */
    public static final h f42680a = new h();

    @Override // Sh.t
    public final Object readValueOfType(byte b7, ByteBuffer byteBuffer) {
        switch (b7) {
            case -127:
                Object readValue = readValue(byteBuffer);
                if (readValue == null) {
                    return null;
                }
                return j.values()[((Long) readValue).intValue()];
            case -126:
                return g.a((ArrayList) readValue(byteBuffer));
            case -125:
                return k.a((ArrayList) readValue(byteBuffer));
            default:
                return super.readValueOfType(b7, byteBuffer);
        }
    }

    @Override // Sh.t
    public final void writeValue(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
        if (obj instanceof j) {
            byteArrayOutputStream.write(129);
            writeValue(byteArrayOutputStream, Integer.valueOf(((j) obj).f42682a));
        } else if (obj instanceof g) {
            byteArrayOutputStream.write(130);
            writeValue(byteArrayOutputStream, ((g) obj).i());
        } else if (!(obj instanceof k)) {
            super.writeValue(byteArrayOutputStream, obj);
        } else {
            byteArrayOutputStream.write(131);
            writeValue(byteArrayOutputStream, ((k) obj).b());
        }
    }
}
