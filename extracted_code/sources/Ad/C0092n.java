package Ad;

import com.google.crypto.tink.shaded.protobuf.AbstractC2615j;
import com.google.crypto.tink.shaded.protobuf.C2630z;
import g0.AbstractC3328c;

/* renamed from: Ad.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0092n extends com.google.crypto.tink.shaded.protobuf.A {
    private static final C0092n DEFAULT_INSTANCE;
    public static final int KEY_SIZE_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 1;
    private static volatile com.google.crypto.tink.shaded.protobuf.Y PARSER;
    private int keySize_;
    private C0094p params_;

    static {
        C0092n c0092n = new C0092n();
        DEFAULT_INSTANCE = c0092n;
        com.google.crypto.tink.shaded.protobuf.A.l(C0092n.class, c0092n);
    }

    public static void m(C0092n c0092n, C0094p c0094p) {
        c0092n.getClass();
        c0092n.params_ = c0094p;
    }

    public static void n(C0092n c0092n, int i10) {
        c0092n.keySize_ = i10;
    }

    public static C0092n o() {
        return DEFAULT_INSTANCE;
    }

    public static C0091m r() {
        return (C0091m) DEFAULT_INSTANCE.e();
    }

    public static C0092n s(AbstractC2615j abstractC2615j, com.google.crypto.tink.shaded.protobuf.r rVar) {
        return (C0092n) com.google.crypto.tink.shaded.protobuf.A.j(DEFAULT_INSTANCE, abstractC2615j, rVar);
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
                return new C0092n();
            case 4:
                return new C0091m(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.crypto.tink.shaded.protobuf.Y y10 = PARSER;
                if (y10 != null) {
                    return y10;
                }
                synchronized (C0092n.class) {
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

    public final int p() {
        return this.keySize_;
    }

    public final C0094p q() {
        C0094p c0094p = this.params_;
        return c0094p == null ? C0094p.n() : c0094p;
    }
}
