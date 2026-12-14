package Ad;

import com.google.crypto.tink.shaded.protobuf.AbstractC2615j;
import com.google.crypto.tink.shaded.protobuf.C2630z;
import g0.AbstractC3328c;

/* renamed from: Ad.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0097t extends com.google.crypto.tink.shaded.protobuf.A {
    private static final C0097t DEFAULT_INSTANCE;
    public static final int KEY_SIZE_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 1;
    private static volatile com.google.crypto.tink.shaded.protobuf.Y PARSER;
    private int keySize_;
    private C0099v params_;

    static {
        C0097t c0097t = new C0097t();
        DEFAULT_INSTANCE = c0097t;
        com.google.crypto.tink.shaded.protobuf.A.l(C0097t.class, c0097t);
    }

    public static void m(C0097t c0097t, C0099v c0099v) {
        c0097t.getClass();
        c0097t.params_ = c0099v;
    }

    public static void n(C0097t c0097t, int i10) {
        c0097t.keySize_ = i10;
    }

    public static C0096s q() {
        return (C0096s) DEFAULT_INSTANCE.e();
    }

    public static C0097t r(AbstractC2615j abstractC2615j, com.google.crypto.tink.shaded.protobuf.r rVar) {
        return (C0097t) com.google.crypto.tink.shaded.protobuf.A.j(DEFAULT_INSTANCE, abstractC2615j, rVar);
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
                return new com.google.crypto.tink.shaded.protobuf.c0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\u000b", new Object[]{"params_", "keySize_"});
            case 3:
                return new C0097t();
            case 4:
                return new C0096s(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.crypto.tink.shaded.protobuf.Y y10 = PARSER;
                if (y10 != null) {
                    return y10;
                }
                synchronized (C0097t.class) {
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

    public final C0099v p() {
        C0099v c0099v = this.params_;
        return c0099v == null ? C0099v.n() : c0099v;
    }
}
