package Ad;

import com.google.crypto.tink.shaded.protobuf.AbstractC2615j;
import com.google.crypto.tink.shaded.protobuf.C2613h;
import com.google.crypto.tink.shaded.protobuf.C2630z;
import g0.AbstractC3328c;

/* loaded from: classes.dex */
public final class Y extends com.google.crypto.tink.shaded.protobuf.A {
    private static final Y DEFAULT_INSTANCE;
    public static final int KEY_MATERIAL_TYPE_FIELD_NUMBER = 3;
    private static volatile com.google.crypto.tink.shaded.protobuf.Y PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int keyMaterialType_;
    private String typeUrl_ = "";
    private AbstractC2615j value_ = AbstractC2615j.f32940b;

    static {
        Y y6 = new Y();
        DEFAULT_INSTANCE = y6;
        com.google.crypto.tink.shaded.protobuf.A.l(Y.class, y6);
    }

    public static void m(Y y6, String str) {
        y6.getClass();
        str.getClass();
        y6.typeUrl_ = str;
    }

    public static void n(Y y6, C2613h c2613h) {
        y6.getClass();
        y6.value_ = c2613h;
    }

    public static void o(Y y6, X x10) {
        y6.getClass();
        if (x10 != X.UNRECOGNIZED) {
            y6.keyMaterialType_ = x10.f767a;
        } else {
            x10.getClass();
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
    }

    public static Y p() {
        return DEFAULT_INSTANCE;
    }

    public static W t() {
        return (W) DEFAULT_INSTANCE.e();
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
                return new com.google.crypto.tink.shaded.protobuf.c0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"typeUrl_", "value_", "keyMaterialType_"});
            case 3:
                return new Y();
            case 4:
                return new W(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.crypto.tink.shaded.protobuf.Y y10 = PARSER;
                if (y10 != null) {
                    return y10;
                }
                synchronized (Y.class) {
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

    public final X q() {
        int i10 = this.keyMaterialType_;
        X x10 = i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? null : X.REMOTE : X.ASYMMETRIC_PUBLIC : X.ASYMMETRIC_PRIVATE : X.SYMMETRIC : X.UNKNOWN_KEYMATERIAL;
        return x10 == null ? X.UNRECOGNIZED : x10;
    }

    public final String r() {
        return this.typeUrl_;
    }

    public final AbstractC2615j s() {
        return this.value_;
    }
}
