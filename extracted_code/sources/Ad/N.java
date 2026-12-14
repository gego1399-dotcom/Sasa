package Ad;

import com.google.crypto.tink.shaded.protobuf.AbstractC2615j;
import com.google.crypto.tink.shaded.protobuf.C2613h;
import com.google.crypto.tink.shaded.protobuf.C2630z;
import g0.AbstractC3328c;

/* loaded from: classes.dex */
public final class N extends com.google.crypto.tink.shaded.protobuf.A {
    private static final N DEFAULT_INSTANCE;
    public static final int ENCRYPTED_KEYSET_FIELD_NUMBER = 2;
    public static final int KEYSET_INFO_FIELD_NUMBER = 3;
    private static volatile com.google.crypto.tink.shaded.protobuf.Y PARSER;
    private AbstractC2615j encryptedKeyset_ = AbstractC2615j.f32940b;
    private k0 keysetInfo_;

    static {
        N n = new N();
        DEFAULT_INSTANCE = n;
        com.google.crypto.tink.shaded.protobuf.A.l(N.class, n);
    }

    public static void m(N n, C2613h c2613h) {
        n.getClass();
        n.encryptedKeyset_ = c2613h;
    }

    public static void n(N n, k0 k0Var) {
        n.getClass();
        n.keysetInfo_ = k0Var;
    }

    public static M p() {
        return (M) DEFAULT_INSTANCE.e();
    }

    public static N q(byte[] bArr, com.google.crypto.tink.shaded.protobuf.r rVar) {
        return (N) com.google.crypto.tink.shaded.protobuf.A.k(DEFAULT_INSTANCE, bArr, rVar);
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
                return new com.google.crypto.tink.shaded.protobuf.c0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002\n\u0003\t", new Object[]{"encryptedKeyset_", "keysetInfo_"});
            case 3:
                return new N();
            case 4:
                return new M(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.crypto.tink.shaded.protobuf.Y y10 = PARSER;
                if (y10 != null) {
                    return y10;
                }
                synchronized (N.class) {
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
        return this.encryptedKeyset_;
    }
}
