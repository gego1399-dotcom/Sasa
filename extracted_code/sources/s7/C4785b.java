package s7;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: s7.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4785b {

    /* renamed from: a, reason: collision with root package name */
    public final Z9.d f54813a;

    /* renamed from: b, reason: collision with root package name */
    public final Z9.g f54814b;

    /* renamed from: c, reason: collision with root package name */
    public final Z9.c f54815c;

    /* renamed from: d, reason: collision with root package name */
    public final Z9.b f54816d;

    /* renamed from: e, reason: collision with root package name */
    public final C4789f f54817e;

    static {
        int i10 = Z9.g.f19217e;
        int i11 = Z9.d.f19192g;
    }

    public C4785b(Z9.d dVar, Z9.g gVar, Z9.c cVar, Z9.b bVar, C4789f c4789f) {
        this.f54813a = dVar;
        this.f54814b = gVar;
        this.f54815c = cVar;
        this.f54816d = bVar;
        this.f54817e = c4789f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4785b)) {
            return false;
        }
        C4785b c4785b = (C4785b) obj;
        return Intrinsics.areEqual(this.f54813a, c4785b.f54813a) && Intrinsics.areEqual(this.f54814b, c4785b.f54814b) && Intrinsics.areEqual(this.f54815c, c4785b.f54815c) && Intrinsics.areEqual(this.f54816d, c4785b.f54816d) && Intrinsics.areEqual(this.f54817e, c4785b.f54817e);
    }

    public final int hashCode() {
        return this.f54817e.hashCode() + ((this.f54816d.hashCode() + ((this.f54815c.hashCode() + ((this.f54814b.hashCode() + (this.f54813a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CardNumberComponentStyle(inputStyle=" + this.f54813a + ", infoTextStyle=" + this.f54814b + ", infoImageStyle=" + this.f54815c + ", containerStyle=" + this.f54816d + ", infoBottomSheetStyle=" + this.f54817e + ")";
    }
}
