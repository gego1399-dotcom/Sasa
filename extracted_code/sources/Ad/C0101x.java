package Ad;

import com.google.crypto.tink.shaded.protobuf.AbstractC2615j;
import com.google.crypto.tink.shaded.protobuf.C2613h;
import com.google.crypto.tink.shaded.protobuf.C2630z;
import g0.AbstractC3328c;

/* renamed from: Ad.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0101x extends com.google.crypto.tink.shaded.protobuf.A {
    private static final C0101x DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    private static volatile com.google.crypto.tink.shaded.protobuf.Y PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private AbstractC2615j keyValue_ = AbstractC2615j.f32940b;
    private int version_;

    static {
        C0101x c0101x = new C0101x();
        DEFAULT_INSTANCE = c0101x;
        com.google.crypto.tink.shaded.protobuf.A.l(C0101x.class, c0101x);
    }

    public static void m(C0101x c0101x) {
        c0101x.version_ = 0;
    }

    public static void n(C0101x c0101x, C2613h c2613h) {
        c0101x.getClass();
        c0101x.keyValue_ = c2613h;
    }

    public static C0100w q() {
        return (C0100w) DEFAULT_INSTANCE.e();
    }

    public static C0101x r(AbstractC2615j abstractC2615j, com.google.crypto.tink.shaded.protobuf.r rVar) {
        return (C0101x) com.google.crypto.tink.shaded.protobuf.A.j(DEFAULT_INSTANCE, abstractC2615j, rVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.A
    public final Object f(int i10) {
        com.google.crypto.tink.shaded.protobuf.Y y6;
        switch (AbstractC3328c.d(i10)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new com.google.crypto.tink.shaded.protobuf.c0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"version_", "keyValue_"});
            case 3:
                return new C0101x();
            case 4:
                return new C0100w(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.crypto.tink.shaded.protobuf.Y y10 = PARSER;
                if (y10 != null) {
                    return y10;
                }
                synchronized (C0101x.class) {
                    try {
                        y6 = PARSER;
                        if (y6 == null) {
                            y6 = new C2630z();
                            PARSER = y6;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return y6;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final AbstractC2615j o() {
        return this.keyValue_;
    }

    public final int p() {
        return this.version_;
    }
}
