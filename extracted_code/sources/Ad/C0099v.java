package Ad;

import com.google.crypto.tink.shaded.protobuf.C2630z;
import g0.AbstractC3328c;

/* renamed from: Ad.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0099v extends com.google.crypto.tink.shaded.protobuf.A {
    private static final C0099v DEFAULT_INSTANCE;
    public static final int IV_SIZE_FIELD_NUMBER = 1;
    private static volatile com.google.crypto.tink.shaded.protobuf.Y PARSER;
    private int ivSize_;

    static {
        C0099v c0099v = new C0099v();
        DEFAULT_INSTANCE = c0099v;
        com.google.crypto.tink.shaded.protobuf.A.l(C0099v.class, c0099v);
    }

    public static void m(C0099v c0099v) {
        c0099v.ivSize_ = 16;
    }

    public static C0099v n() {
        return DEFAULT_INSTANCE;
    }

    public static C0098u p() {
        return (C0098u) DEFAULT_INSTANCE.e();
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
                return new com.google.crypto.tink.shaded.protobuf.c0(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"ivSize_"});
            case 3:
                return new C0099v();
            case 4:
                return new C0098u(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.crypto.tink.shaded.protobuf.Y y10 = PARSER;
                if (y10 != null) {
                    return y10;
                }
                synchronized (C0099v.class) {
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

    public final int o() {
        return this.ivSize_;
    }
}
