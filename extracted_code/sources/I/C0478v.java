package I;

import kotlin.jvm.internal.Intrinsics;
import t0.C4827h;
import t0.InterfaceC4823d;

/* renamed from: I.v, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0478v extends AbstractC0461d {

    /* renamed from: i, reason: collision with root package name */
    public final InterfaceC4823d f6904i;

    public C0478v(C4827h c4827h) {
        this.f6904i = c4827h;
    }

    @Override // I.AbstractC0461d
    public final int b(int i10, q1.t tVar) {
        return this.f6904i.a(0, i10, tVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0478v) && Intrinsics.areEqual(this.f6904i, ((C0478v) obj).f6904i);
    }

    public final int hashCode() {
        return this.f6904i.hashCode();
    }

    public final String toString() {
        return "HorizontalCrossAxisAlignment(horizontal=" + this.f6904i + ')';
    }
}
