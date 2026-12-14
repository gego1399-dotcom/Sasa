package Ad;

import com.google.crypto.tink.shaded.protobuf.AbstractC2615j;
import com.google.crypto.tink.shaded.protobuf.C2613h;
import com.google.crypto.tink.shaded.protobuf.C2630z;
import g0.AbstractC3328c;

/* loaded from: classes.dex */
public final class F extends com.google.crypto.tink.shaded.protobuf.A {
    private static final F DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 2;
    private static volatile com.google.crypto.tink.shaded.protobuf.Y PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private AbstractC2615j keyValue_ = AbstractC2615j.f32940b;
    private int version_;

    static {
        F f6 = new F();
        DEFAULT_INSTANCE = f6;
        com.google.crypto.tink.shaded.protobuf.A.l(F.class, f6);
    }

    public static void m(F f6) {
        f6.version_ = 0;
    }

    public static void n(F f6, C2613h c2613h) {
        f6.getClass();
        f6.keyValue_ = c2613h;
    }

    public static E q() {
        return (E) DEFAULT_INSTANCE.e();
    }

    public static F r(AbstractC2615j abstractC2615j, com.google.crypto.tink.shaded.protobuf.r rVar) {
        return (F) com.google.crypto.tink.shaded.protobuf.A.j(DEFAULT_INSTANCE, abstractC2615j, rVar);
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
                return new com.google.crypto.tink.shaded.protobuf.c0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\n", new Object[]{"version_", "keyValue_"});
            case 3:
                return new F();
            case 4:
                return new E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.crypto.tink.shaded.protobuf.Y y10 = PARSER;
                if (y10 != null) {
                    return y10;
                }
                synchronized (F.class) {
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
