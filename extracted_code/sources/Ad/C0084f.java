package Ad;

import com.google.crypto.tink.shaded.protobuf.C2630z;
import g0.AbstractC3328c;

/* renamed from: Ad.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0084f extends com.google.crypto.tink.shaded.protobuf.A {
    private static final C0084f DEFAULT_INSTANCE;
    private static volatile com.google.crypto.tink.shaded.protobuf.Y PARSER = null;
    public static final int TAG_SIZE_FIELD_NUMBER = 1;
    private int tagSize_;

    static {
        C0084f c0084f = new C0084f();
        DEFAULT_INSTANCE = c0084f;
        com.google.crypto.tink.shaded.protobuf.A.l(C0084f.class, c0084f);
    }

    public static void m(C0084f c0084f) {
        c0084f.tagSize_ = 16;
    }

    public static C0084f n() {
        return DEFAULT_INSTANCE;
    }

    public static C0083e p() {
        return (C0083e) DEFAULT_INSTANCE.e();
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
                return new com.google.crypto.tink.shaded.protobuf.c0(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"tagSize_"});
            case 3:
                return new C0084f();
            case 4:
                return new C0083e(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.crypto.tink.shaded.protobuf.Y y10 = PARSER;
                if (y10 != null) {
                    return y10;
                }
                synchronized (C0084f.class) {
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

    public final int o() {
        return this.tagSize_;
    }
}
