package Ad;

import com.google.crypto.tink.shaded.protobuf.AbstractC2615j;
import com.google.crypto.tink.shaded.protobuf.C2630z;
import g0.AbstractC3328c;

/* renamed from: Ad.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0086h extends com.google.crypto.tink.shaded.protobuf.A {
    public static final int AES_CTR_KEY_FIELD_NUMBER = 2;
    private static final C0086h DEFAULT_INSTANCE;
    public static final int HMAC_KEY_FIELD_NUMBER = 3;
    private static volatile com.google.crypto.tink.shaded.protobuf.Y PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private C0090l aesCtrKey_;
    private Q hmacKey_;
    private int version_;

    static {
        C0086h c0086h = new C0086h();
        DEFAULT_INSTANCE = c0086h;
        com.google.crypto.tink.shaded.protobuf.A.l(C0086h.class, c0086h);
    }

    public static void n(C0086h c0086h) {
        c0086h.version_ = 0;
    }

    public static void o(C0086h c0086h, C0090l c0090l) {
        c0086h.getClass();
        c0090l.getClass();
        c0086h.aesCtrKey_ = c0090l;
    }

    public static void p(C0086h c0086h, Q q5) {
        c0086h.getClass();
        q5.getClass();
        c0086h.hmacKey_ = q5;
    }

    public static C0085g t() {
        return (C0085g) DEFAULT_INSTANCE.e();
    }

    public static C0086h u(AbstractC2615j abstractC2615j, com.google.crypto.tink.shaded.protobuf.r rVar) {
        return (C0086h) com.google.crypto.tink.shaded.protobuf.A.j(DEFAULT_INSTANCE, abstractC2615j, rVar);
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
                return new com.google.crypto.tink.shaded.protobuf.c0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\t", new Object[]{"version_", "aesCtrKey_", "hmacKey_"});
            case 3:
                return new C0086h();
            case 4:
                return new C0085g();
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.crypto.tink.shaded.protobuf.Y y10 = PARSER;
                if (y10 != null) {
                    return y10;
                }
                synchronized (C0086h.class) {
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

    public final C0090l q() {
        C0090l c0090l = this.aesCtrKey_;
        return c0090l == null ? C0090l.p() : c0090l;
    }

    public final Q r() {
        Q q5 = this.hmacKey_;
        return q5 == null ? Q.q() : q5;
    }

    public final int s() {
        return this.version_;
    }
}
