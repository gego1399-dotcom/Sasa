package Ad;

import com.google.crypto.tink.shaded.protobuf.AbstractC2615j;
import com.google.crypto.tink.shaded.protobuf.C2613h;
import com.google.crypto.tink.shaded.protobuf.C2630z;
import g0.AbstractC3328c;

/* renamed from: Ad.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0080b extends com.google.crypto.tink.shaded.protobuf.A {
    private static final C0080b DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 3;
    private static volatile com.google.crypto.tink.shaded.protobuf.Y PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private AbstractC2615j keyValue_ = AbstractC2615j.f32940b;
    private C0084f params_;
    private int version_;

    static {
        C0080b c0080b = new C0080b();
        DEFAULT_INSTANCE = c0080b;
        com.google.crypto.tink.shaded.protobuf.A.l(C0080b.class, c0080b);
    }

    public static void n(C0080b c0080b) {
        c0080b.version_ = 0;
    }

    public static void o(C0080b c0080b, C2613h c2613h) {
        c0080b.getClass();
        c0080b.keyValue_ = c2613h;
    }

    public static void p(C0080b c0080b, C0084f c0084f) {
        c0080b.getClass();
        c0084f.getClass();
        c0080b.params_ = c0084f;
    }

    public static C0079a t() {
        return (C0079a) DEFAULT_INSTANCE.e();
    }

    public static C0080b u(AbstractC2615j abstractC2615j, com.google.crypto.tink.shaded.protobuf.r rVar) {
        return (C0080b) com.google.crypto.tink.shaded.protobuf.A.j(DEFAULT_INSTANCE, abstractC2615j, rVar);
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
                return new com.google.crypto.tink.shaded.protobuf.c0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003\t", new Object[]{"version_", "keyValue_", "params_"});
            case 3:
                return new C0080b();
            case 4:
                return new C0079a();
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.crypto.tink.shaded.protobuf.Y y10 = PARSER;
                if (y10 != null) {
                    return y10;
                }
                synchronized (C0080b.class) {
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

    public final AbstractC2615j q() {
        return this.keyValue_;
    }

    public final C0084f r() {
        C0084f c0084f = this.params_;
        return c0084f == null ? C0084f.n() : c0084f;
    }

    public final int s() {
        return this.version_;
    }
}
