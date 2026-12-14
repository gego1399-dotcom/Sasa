package B;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: B.o0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0153o0 implements R0 {

    /* renamed from: a, reason: collision with root package name */
    public final R0 f1243a;

    /* renamed from: b, reason: collision with root package name */
    public final long f1244b;

    public C0153o0(R0 r02, long j10) {
        this.f1243a = r02;
        this.f1244b = j10;
    }

    @Override // B.R0
    public final boolean a() {
        return this.f1243a.a();
    }

    @Override // B.R0
    public final long b(AbstractC0159s abstractC0159s, AbstractC0159s abstractC0159s2, AbstractC0159s abstractC0159s3) {
        return this.f1243a.b(abstractC0159s, abstractC0159s2, abstractC0159s3) + this.f1244b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0153o0)) {
            return false;
        }
        C0153o0 c0153o0 = (C0153o0) obj;
        return c0153o0.f1244b == this.f1244b && Intrinsics.areEqual(c0153o0.f1243a, this.f1243a);
    }

    public final int hashCode() {
        return Long.hashCode(this.f1244b) + (this.f1243a.hashCode() * 31);
    }

    @Override // B.R0
    public final AbstractC0159s p(long j10, AbstractC0159s abstractC0159s, AbstractC0159s abstractC0159s2, AbstractC0159s abstractC0159s3) {
        long j11 = this.f1244b;
        return j10 < j11 ? abstractC0159s3 : this.f1243a.p(j10 - j11, abstractC0159s, abstractC0159s2, abstractC0159s3);
    }

    @Override // B.R0
    public final AbstractC0159s s(long j10, AbstractC0159s abstractC0159s, AbstractC0159s abstractC0159s2, AbstractC0159s abstractC0159s3) {
        long j11 = this.f1244b;
        return j10 < j11 ? abstractC0159s : this.f1243a.s(j10 - j11, abstractC0159s, abstractC0159s2, abstractC0159s3);
    }
}
