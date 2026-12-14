package Ad;

import com.google.crypto.tink.shaded.protobuf.C2630z;
import g0.AbstractC3328c;

/* loaded from: classes.dex */
public final class V extends com.google.crypto.tink.shaded.protobuf.A {
    private static final V DEFAULT_INSTANCE;
    public static final int HASH_FIELD_NUMBER = 1;
    private static volatile com.google.crypto.tink.shaded.protobuf.Y PARSER = null;
    public static final int TAG_SIZE_FIELD_NUMBER = 2;
    private int hash_;
    private int tagSize_;

    static {
        V v10 = new V();
        DEFAULT_INSTANCE = v10;
        com.google.crypto.tink.shaded.protobuf.A.l(V.class, v10);
    }

    public static void m(V v10, O o3) {
        v10.getClass();
        if (o3 == O.UNRECOGNIZED) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        v10.hash_ = o3.f759a;
    }

    public static void n(V v10, int i10) {
        v10.tagSize_ = i10;
    }

    public static V o() {
        return DEFAULT_INSTANCE;
    }

    public static U r() {
        return (U) DEFAULT_INSTANCE.e();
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
                return new com.google.crypto.tink.shaded.protobuf.c0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u000b", new Object[]{"hash_", "tagSize_"});
            case 3:
                return new V();
            case 4:
                return new U(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.crypto.tink.shaded.protobuf.Y y10 = PARSER;
                if (y10 != null) {
                    return y10;
                }
                synchronized (V.class) {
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

    public final O p() {
        int i10 = this.hash_;
        O o3 = i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? null : O.SHA224 : O.SHA512 : O.SHA256 : O.SHA384 : O.SHA1 : O.UNKNOWN_HASH;
        return o3 == null ? O.UNRECOGNIZED : o3;
    }

    public final int q() {
        return this.tagSize_;
    }
}
