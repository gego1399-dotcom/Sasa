package a0;

import B.C0149m0;
import B.C0154p;
import B.Q0;
import z0.C5364b;

/* renamed from: a0.F, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC1052F {

    /* renamed from: a, reason: collision with root package name */
    public static final C0154p f19434a = new C0154p(Float.NaN, Float.NaN);

    /* renamed from: b, reason: collision with root package name */
    public static final Q0 f19435b = new Q0(new W4.p(9), new W4.p(10));

    /* renamed from: c, reason: collision with root package name */
    public static final long f19436c;

    /* renamed from: d, reason: collision with root package name */
    public static final C0149m0 f19437d;

    static {
        long floatToRawIntBits = (Float.floatToRawIntBits(0.01f) << 32) | (Float.floatToRawIntBits(0.01f) & 4294967295L);
        f19436c = floatToRawIntBits;
        f19437d = new C0149m0(new C5364b(floatToRawIntBits));
    }
}
