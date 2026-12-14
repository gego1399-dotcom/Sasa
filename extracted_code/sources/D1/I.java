package d1;

import h1.InterfaceC3529h;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import q1.C4631c;
import q1.InterfaceC4633e;

/* loaded from: classes3.dex */
public final class I {

    /* renamed from: a, reason: collision with root package name */
    public final C2836g f41625a;

    /* renamed from: b, reason: collision with root package name */
    public final M f41626b;

    /* renamed from: c, reason: collision with root package name */
    public final List f41627c;

    /* renamed from: d, reason: collision with root package name */
    public final int f41628d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f41629e;

    /* renamed from: f, reason: collision with root package name */
    public final int f41630f;

    /* renamed from: g, reason: collision with root package name */
    public final InterfaceC4633e f41631g;

    /* renamed from: h, reason: collision with root package name */
    public final q1.t f41632h;

    /* renamed from: i, reason: collision with root package name */
    public final InterfaceC3529h f41633i;

    /* renamed from: j, reason: collision with root package name */
    public final long f41634j;

    public I(C2836g c2836g, M m, List list, int i10, boolean z5, int i11, InterfaceC4633e interfaceC4633e, q1.t tVar, InterfaceC3529h interfaceC3529h, long j10) {
        this.f41625a = c2836g;
        this.f41626b = m;
        this.f41627c = list;
        this.f41628d = i10;
        this.f41629e = z5;
        this.f41630f = i11;
        this.f41631g = interfaceC4633e;
        this.f41632h = tVar;
        this.f41633i = interfaceC3529h;
        this.f41634j = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I)) {
            return false;
        }
        I i10 = (I) obj;
        return Intrinsics.areEqual(this.f41625a, i10.f41625a) && Intrinsics.areEqual(this.f41626b, i10.f41626b) && Intrinsics.areEqual(this.f41627c, i10.f41627c) && this.f41628d == i10.f41628d && this.f41629e == i10.f41629e && this.f41630f == i10.f41630f && Intrinsics.areEqual(this.f41631g, i10.f41631g) && this.f41632h == i10.f41632h && Intrinsics.areEqual(this.f41633i, i10.f41633i) && C4631c.b(this.f41634j, i10.f41634j);
    }

    public final int hashCode() {
        return Long.hashCode(this.f41634j) + ((this.f41633i.hashCode() + ((this.f41632h.hashCode() + ((this.f41631g.hashCode() + A.B.e(this.f41630f, A.B.h((A.B.g(Re.j.l(this.f41625a.hashCode() * 31, 31, this.f41626b), 31, this.f41627c) + this.f41628d) * 31, 31, this.f41629e), 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TextLayoutInput(text=" + ((Object) this.f41625a) + ", style=" + this.f41626b + ", placeholders=" + this.f41627c + ", maxLines=" + this.f41628d + ", softWrap=" + this.f41629e + ", overflow=" + ((Object) K0.c.R(this.f41630f)) + ", density=" + this.f41631g + ", layoutDirection=" + this.f41632h + ", fontFamilyResolver=" + this.f41633i + ", constraints=" + ((Object) C4631c.k(this.f41634j)) + ')';
    }
}
