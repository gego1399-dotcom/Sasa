package Oj;

import java.io.InvalidObjectException;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class f extends e implements Serializable {

    /* renamed from: c, reason: collision with root package name */
    public int f11474c;

    /* renamed from: d, reason: collision with root package name */
    public int f11475d;

    /* renamed from: e, reason: collision with root package name */
    public int f11476e;

    /* renamed from: f, reason: collision with root package name */
    public int f11477f;

    /* renamed from: g, reason: collision with root package name */
    public int f11478g;

    /* renamed from: h, reason: collision with root package name */
    public int f11479h;

    private final Object readResolve() {
        try {
            g();
            return this;
        } catch (Throwable th2) {
            Throwable initCause = new InvalidObjectException(th2.getMessage()).initCause(th2);
            Intrinsics.c(initCause, "initCause(...)");
            throw initCause;
        }
    }

    @Override // Oj.e
    public final int a(int i10) {
        return ((-i10) >> 31) & (b() >>> (32 - i10));
    }

    @Override // Oj.e
    public final int b() {
        int i10 = this.f11474c;
        int i11 = i10 ^ (i10 >>> 2);
        this.f11474c = this.f11475d;
        this.f11475d = this.f11476e;
        this.f11476e = this.f11477f;
        int i12 = this.f11478g;
        this.f11477f = i12;
        int i13 = ((i11 ^ (i11 << 1)) ^ i12) ^ (i12 << 4);
        this.f11478g = i13;
        int i14 = this.f11479h + 362437;
        this.f11479h = i14;
        return i13 + i14;
    }

    public final void g() {
        if ((this.f11474c | this.f11475d | this.f11476e | this.f11477f | this.f11478g) == 0) {
            throw new IllegalArgumentException("Initial state must have at least one non-zero element.");
        }
    }
}
