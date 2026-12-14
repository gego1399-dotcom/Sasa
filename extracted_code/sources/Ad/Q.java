package Ad;

import com.google.crypto.tink.shaded.protobuf.AbstractC2615j;
import com.google.crypto.tink.shaded.protobuf.C2613h;
import com.google.crypto.tink.shaded.protobuf.C2630z;
import g0.AbstractC3328c;

/* loaded from: classes.dex */
public final class Q extends com.google.crypto.tink.shaded.protobuf.A {
    private static final Q DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile com.google.crypto.tink.shaded.protobuf.Y PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private AbstractC2615j keyValue_ = AbstractC2615j.f32940b;
    private V params_;
    private int version_;

    static {
        Q q5 = new Q();
        DEFAULT_INSTANCE = q5;
        com.google.crypto.tink.shaded.protobuf.A.l(Q.class, q5);
    }

    public static void n(Q q5) {
        q5.version_ = 0;
    }

    public static void o(Q q5, V v10) {
        q5.getClass();
        v10.getClass();
        q5.params_ = v10;
    }

    public static void p(Q q5, C2613h c2613h) {
        q5.getClass();
        q5.keyValue_ = c2613h;
    }

    public static Q q() {
        return DEFAULT_INSTANCE;
    }

    public static P u() {
        return (P) DEFAULT_INSTANCE.e();
    }

    public static Q v(AbstractC2615j abstractC2615j, com.google.crypto.tink.shaded.protobuf.r rVar) {
        return (Q) com.google.crypto.tink.shaded.protobuf.A.j(DEFAULT_INSTANCE, abstractC2615j, rVar);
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
                return new com.google.crypto.tink.shaded.protobuf.c0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n", new Object[]{"version_", "params_", "keyValue_"});
            case 3:
                return new Q();
            case 4:
                return new P();
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.crypto.tink.shaded.protobuf.Y y10 = PARSER;
                if (y10 != null) {
                    return y10;
                }
                synchronized (Q.class) {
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

    public final AbstractC2615j r() {
        return this.keyValue_;
    }

    public final V s() {
        V v10 = this.params_;
        return v10 == null ? V.o() : v10;
    }

    public final int t() {
        return this.version_;
    }
}
