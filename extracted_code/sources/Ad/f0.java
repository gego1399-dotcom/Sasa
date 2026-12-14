package Ad;

import com.google.crypto.tink.shaded.protobuf.C2630z;
import g0.AbstractC3328c;

/* loaded from: classes.dex */
public final class f0 extends com.google.crypto.tink.shaded.protobuf.A {
    private static final f0 DEFAULT_INSTANCE;
    public static final int KEY_DATA_FIELD_NUMBER = 1;
    public static final int KEY_ID_FIELD_NUMBER = 3;
    public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 4;
    private static volatile com.google.crypto.tink.shaded.protobuf.Y PARSER = null;
    public static final int STATUS_FIELD_NUMBER = 2;
    private Y keyData_;
    private int keyId_;
    private int outputPrefixType_;
    private int status_;

    static {
        f0 f0Var = new f0();
        DEFAULT_INSTANCE = f0Var;
        com.google.crypto.tink.shaded.protobuf.A.l(f0.class, f0Var);
    }

    public static void m(f0 f0Var, Y y6) {
        f0Var.getClass();
        f0Var.keyData_ = y6;
    }

    public static void n(f0 f0Var, r0 r0Var) {
        f0Var.getClass();
        f0Var.outputPrefixType_ = r0Var.b();
    }

    public static void o(f0 f0Var) {
        f0Var.getClass();
        f0Var.status_ = Z.ENABLED.a();
    }

    public static void p(f0 f0Var, int i10) {
        f0Var.keyId_ = i10;
    }

    public static e0 v() {
        return (e0) DEFAULT_INSTANCE.e();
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
                return new com.google.crypto.tink.shaded.protobuf.c0(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0002\f\u0003\u000b\u0004\f", new Object[]{"keyData_", "status_", "keyId_", "outputPrefixType_"});
            case 3:
                return new f0();
            case 4:
                return new e0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.crypto.tink.shaded.protobuf.Y y10 = PARSER;
                if (y10 != null) {
                    return y10;
                }
                synchronized (f0.class) {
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

    public final Y q() {
        Y y6 = this.keyData_;
        return y6 == null ? Y.p() : y6;
    }

    public final int r() {
        return this.keyId_;
    }

    public final r0 s() {
        r0 a2 = r0.a(this.outputPrefixType_);
        return a2 == null ? r0.UNRECOGNIZED : a2;
    }

    public final Z t() {
        int i10 = this.status_;
        Z z5 = i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? null : Z.DESTROYED : Z.DISABLED : Z.ENABLED : Z.UNKNOWN_STATUS;
        return z5 == null ? Z.UNRECOGNIZED : z5;
    }

    public final boolean u() {
        return this.keyData_ != null;
    }
}
