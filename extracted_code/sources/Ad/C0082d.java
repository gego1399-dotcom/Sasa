package Ad;

import com.google.crypto.tink.shaded.protobuf.AbstractC2615j;
import com.google.crypto.tink.shaded.protobuf.C2630z;
import g0.AbstractC3328c;

/* renamed from: Ad.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0082d extends com.google.crypto.tink.shaded.protobuf.A {
    private static final C0082d DEFAULT_INSTANCE;
    public static final int KEY_SIZE_FIELD_NUMBER = 1;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile com.google.crypto.tink.shaded.protobuf.Y PARSER;
    private int keySize_;
    private C0084f params_;

    static {
        C0082d c0082d = new C0082d();
        DEFAULT_INSTANCE = c0082d;
        com.google.crypto.tink.shaded.protobuf.A.l(C0082d.class, c0082d);
    }

    public static void m(C0082d c0082d) {
        c0082d.keySize_ = 32;
    }

    public static void n(C0082d c0082d, C0084f c0084f) {
        c0082d.getClass();
        c0082d.params_ = c0084f;
    }

    public static C0081c q() {
        return (C0081c) DEFAULT_INSTANCE.e();
    }

    public static C0082d r(AbstractC2615j abstractC2615j, com.google.crypto.tink.shaded.protobuf.r rVar) {
        return (C0082d) com.google.crypto.tink.shaded.protobuf.A.j(DEFAULT_INSTANCE, abstractC2615j, rVar);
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
                return new com.google.crypto.tink.shaded.protobuf.c0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\t", new Object[]{"keySize_", "params_"});
            case 3:
                return new C0082d();
            case 4:
                return new C0081c(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.crypto.tink.shaded.protobuf.Y y10 = PARSER;
                if (y10 != null) {
                    return y10;
                }
                synchronized (C0082d.class) {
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
        return this.keySize_;
    }

    public final C0084f p() {
        C0084f c0084f = this.params_;
        return c0084f == null ? C0084f.n() : c0084f;
    }
}
