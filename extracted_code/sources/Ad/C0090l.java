package Ad;

import com.google.crypto.tink.shaded.protobuf.AbstractC2615j;
import com.google.crypto.tink.shaded.protobuf.C2613h;
import com.google.crypto.tink.shaded.protobuf.C2630z;
import g0.AbstractC3328c;

/* renamed from: Ad.l, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0090l extends com.google.crypto.tink.shaded.protobuf.A {
    private static final C0090l DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile com.google.crypto.tink.shaded.protobuf.Y PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private AbstractC2615j keyValue_ = AbstractC2615j.f32940b;
    private C0094p params_;
    private int version_;

    static {
        C0090l c0090l = new C0090l();
        DEFAULT_INSTANCE = c0090l;
        com.google.crypto.tink.shaded.protobuf.A.l(C0090l.class, c0090l);
    }

    public static void m(C0090l c0090l) {
        c0090l.version_ = 0;
    }

    public static void n(C0090l c0090l, C0094p c0094p) {
        c0090l.getClass();
        c0094p.getClass();
        c0090l.params_ = c0094p;
    }

    public static void o(C0090l c0090l, C2613h c2613h) {
        c0090l.getClass();
        c0090l.keyValue_ = c2613h;
    }

    public static C0090l p() {
        return DEFAULT_INSTANCE;
    }

    public static C0089k t() {
        return (C0089k) DEFAULT_INSTANCE.e();
    }

    public static C0090l u(AbstractC2615j abstractC2615j, com.google.crypto.tink.shaded.protobuf.r rVar) {
        return (C0090l) com.google.crypto.tink.shaded.protobuf.A.j(DEFAULT_INSTANCE, abstractC2615j, rVar);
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
                return new C0090l();
            case 4:
                return new C0089k(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.crypto.tink.shaded.protobuf.Y y10 = PARSER;
                if (y10 != null) {
                    return y10;
                }
                synchronized (C0090l.class) {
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

    public final C0094p r() {
        C0094p c0094p = this.params_;
        return c0094p == null ? C0094p.n() : c0094p;
    }

    public final int s() {
        return this.version_;
    }
}
