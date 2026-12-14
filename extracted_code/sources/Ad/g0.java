package Ad;

import com.google.crypto.tink.shaded.protobuf.AbstractC2607b;
import com.google.crypto.tink.shaded.protobuf.C2630z;
import g0.AbstractC3328c;
import java.util.List;

/* loaded from: classes.dex */
public final class g0 extends com.google.crypto.tink.shaded.protobuf.A {
    private static final g0 DEFAULT_INSTANCE;
    public static final int KEY_FIELD_NUMBER = 2;
    private static volatile com.google.crypto.tink.shaded.protobuf.Y PARSER = null;
    public static final int PRIMARY_KEY_ID_FIELD_NUMBER = 1;
    private com.google.crypto.tink.shaded.protobuf.D key_ = com.google.crypto.tink.shaded.protobuf.b0.f32915d;
    private int primaryKeyId_;

    static {
        g0 g0Var = new g0();
        DEFAULT_INSTANCE = g0Var;
        com.google.crypto.tink.shaded.protobuf.A.l(g0.class, g0Var);
    }

    public static void m(g0 g0Var, int i10) {
        g0Var.primaryKeyId_ = i10;
    }

    public static void n(g0 g0Var, f0 f0Var) {
        g0Var.getClass();
        com.google.crypto.tink.shaded.protobuf.D d7 = g0Var.key_;
        if (!((AbstractC2607b) d7).f32914a) {
            int size = d7.size();
            g0Var.key_ = d7.i(size == 0 ? 10 : size * 2);
        }
        g0Var.key_.add(f0Var);
    }

    public static d0 s() {
        return (d0) DEFAULT_INSTANCE.e();
    }

    public static g0 t(byte[] bArr, com.google.crypto.tink.shaded.protobuf.r rVar) {
        return (g0) com.google.crypto.tink.shaded.protobuf.A.k(DEFAULT_INSTANCE, bArr, rVar);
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
                return new com.google.crypto.tink.shaded.protobuf.c0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"primaryKeyId_", "key_", f0.class});
            case 3:
                return new g0();
            case 4:
                return new d0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.crypto.tink.shaded.protobuf.Y y10 = PARSER;
                if (y10 != null) {
                    return y10;
                }
                synchronized (g0.class) {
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

    public final f0 o(int i10) {
        return (f0) this.key_.get(i10);
    }

    public final int p() {
        return this.key_.size();
    }

    public final List q() {
        return this.key_;
    }

    public final int r() {
        return this.primaryKeyId_;
    }
}
