package fi;

import Sh.t;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;

/* renamed from: fi.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3313b extends t {

    /* renamed from: a, reason: collision with root package name */
    public static final C3313b f44769a = new C3313b();

    @Override // Sh.t
    public final Object readValueOfType(byte b7, ByteBuffer byteBuffer) {
        if (b7 != -127) {
            return super.readValueOfType(b7, byteBuffer);
        }
        Object readValue = readValue(byteBuffer);
        if (readValue == null) {
            return null;
        }
        return EnumC3314c.values()[((Long) readValue).intValue()];
    }

    @Override // Sh.t
    public final void writeValue(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
        if (!(obj instanceof EnumC3314c)) {
            super.writeValue(byteArrayOutputStream, obj);
        } else {
            byteArrayOutputStream.write(129);
            writeValue(byteArrayOutputStream, Integer.valueOf(((EnumC3314c) obj).f44771a));
        }
    }
}
