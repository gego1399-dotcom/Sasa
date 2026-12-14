package androidx.compose.material3;

import A.AbstractC0032a;
import A0.C0076u;
import D.b0;
import G.j;
import S0.InterfaceC0879n;
import e0.C3112h1;
import kotlin.jvm.internal.Intrinsics;
import q1.i;

/* loaded from: classes3.dex */
public final class c implements b0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f20848a;

    /* renamed from: b, reason: collision with root package name */
    public final float f20849b;

    /* renamed from: c, reason: collision with root package name */
    public final long f20850c;

    public c(boolean z5, float f6, long j10) {
        this.f20848a = z5;
        this.f20849b = f6;
        this.f20850c = j10;
    }

    @Override // D.b0
    public final InterfaceC0879n b(j jVar) {
        return new DelegatingThemeAwareRippleNode(jVar, this.f20848a, this.f20849b, new C3112h1(this));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f20848a == cVar.f20848a && i.a(this.f20849b, cVar.f20849b) && Intrinsics.areEqual(null, null)) {
            return C0076u.c(this.f20850c, cVar.f20850c);
        }
        return false;
    }

    @Override // D.b0
    public final int hashCode() {
        int c2 = AbstractC0032a.c(this.f20849b, Boolean.hashCode(this.f20848a) * 31, 961);
        int i10 = C0076u.f327i;
        return Long.hashCode(this.f20850c) + c2;
    }
}
