package Ad;

import com.google.crypto.tink.shaded.protobuf.AbstractC2615j;
import com.google.crypto.tink.shaded.protobuf.C2630z;
import g0.AbstractC3328c;

/* renamed from: Ad.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0088j extends com.google.crypto.tink.shaded.protobuf.A {
    public static final int AES_CTR_KEY_FORMAT_FIELD_NUMBER = 1;
    private static final C0088j DEFAULT_INSTANCE;
    public static final int HMAC_KEY_FORMAT_FIELD_NUMBER = 2;
    private static volatile com.google.crypto.tink.shaded.protobuf.Y PARSER;
    private C0092n aesCtrKeyFormat_;
    private T hmacKeyFormat_;

    static {
        C0088j c0088j = new C0088j();
        DEFAULT_INSTANCE = c0088j;
        com.google.crypto.tink.shaded.protobuf.A.l(C0088j.class, c0088j);
    }

    public static void m(C0088j c0088j, C0092n c0092n) {
        c0088j.getClass();
        c0088j.aesCtrKeyFormat_ = c0092n;
    }

    public static void n(C0088j c0088j, T t9) {
        c0088j.getClass();
        c0088j.hmacKeyFormat_ = t9;
    }

    public static C0087i q() {
        return (C0087i) DEFAULT_INSTANCE.e();
    }

    public static C0088j r(AbstractC2615j abstractC2615j, com.google.crypto.tink.shaded.protobuf.r rVar) {
        return (C0088j) com.google.crypto.tink.shaded.protobuf.A.j(DEFAULT_INSTANCE, abstractC2615j, rVar);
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
                return new com.google.crypto.tink.shaded.protobuf.c0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\t", new Object[]{"aesCtrKeyFormat_", "hmacKeyFormat_"});
            case 3:
                return new C0088j();
            case 4:
                return new C0087i(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.crypto.tink.shaded.protobuf.Y y10 = PARSER;
                if (y10 != null) {
                    return y10;
                }
                synchronized (C0088j.class) {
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

    public final C0092n o() {
        C0092n c0092n = this.aesCtrKeyFormat_;
        return c0092n == null ? C0092n.o() : c0092n;
    }

    public final T p() {
        T t9 = this.hmacKeyFormat_;
        return t9 == null ? T.o() : t9;
    }
}
