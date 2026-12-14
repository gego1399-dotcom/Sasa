package hi;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class l extends Sh.t {

    /* renamed from: a, reason: collision with root package name */
    public static final l f46412a = new l();

    @Override // Sh.t
    public final Object readValueOfType(byte b7, ByteBuffer byteBuffer) {
        switch (b7) {
            case Byte.MIN_VALUE:
                return C3605e.a((ArrayList) readValue(byteBuffer));
            case -127:
                return C3606f.a((ArrayList) readValue(byteBuffer));
            case -126:
                return C3607g.a((ArrayList) readValue(byteBuffer));
            case -125:
                return C3608h.a((ArrayList) readValue(byteBuffer));
            case -124:
                return i.a((ArrayList) readValue(byteBuffer));
            case -123:
                return j.a((ArrayList) readValue(byteBuffer));
            case -122:
                return m.a((ArrayList) readValue(byteBuffer));
            default:
                return super.readValueOfType(b7, byteBuffer);
        }
    }

    @Override // Sh.t
    public final void writeValue(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
        if (obj instanceof C3605e) {
            byteArrayOutputStream.write(128);
            writeValue(byteArrayOutputStream, ((C3605e) obj).i());
            return;
        }
        if (obj instanceof C3606f) {
            byteArrayOutputStream.write(129);
            writeValue(byteArrayOutputStream, ((C3606f) obj).d());
            return;
        }
        if (obj instanceof C3607g) {
            byteArrayOutputStream.write(130);
            writeValue(byteArrayOutputStream, ((C3607g) obj).c());
            return;
        }
        if (obj instanceof C3608h) {
            byteArrayOutputStream.write(131);
            writeValue(byteArrayOutputStream, ((C3608h) obj).d());
            return;
        }
        if (obj instanceof i) {
            byteArrayOutputStream.write(132);
            writeValue(byteArrayOutputStream, ((i) obj).d());
        } else if (obj instanceof j) {
            byteArrayOutputStream.write(133);
            writeValue(byteArrayOutputStream, ((j) obj).c());
        } else if (!(obj instanceof m)) {
            super.writeValue(byteArrayOutputStream, obj);
        } else {
            byteArrayOutputStream.write(134);
            writeValue(byteArrayOutputStream, ((m) obj).d());
        }
    }
}
