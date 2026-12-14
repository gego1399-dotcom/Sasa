package s7;

import A0.C0076u;
import aa.C1138d;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final C1138d f54835a;

    /* renamed from: b, reason: collision with root package name */
    public final Y9.d f54836b;

    /* renamed from: c, reason: collision with root package name */
    public final C1138d f54837c;

    /* renamed from: d, reason: collision with root package name */
    public final Y9.d f54838d;

    /* renamed from: e, reason: collision with root package name */
    public final Z9.c f54839e;

    /* renamed from: f, reason: collision with root package name */
    public final long f54840f;

    public g(C1138d titleStyle, Y9.d titleState, C1138d descriptionStyle, Y9.d descriptionState, Z9.c cVar, long j10) {
        Intrinsics.d(titleStyle, "titleStyle");
        Intrinsics.d(titleState, "titleState");
        Intrinsics.d(descriptionStyle, "descriptionStyle");
        Intrinsics.d(descriptionState, "descriptionState");
        this.f54835a = titleStyle;
        this.f54836b = titleState;
        this.f54837c = descriptionStyle;
        this.f54838d = descriptionState;
        this.f54839e = cVar;
        this.f54840f = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.areEqual(this.f54835a, gVar.f54835a) && Intrinsics.areEqual(this.f54836b, gVar.f54836b) && Intrinsics.areEqual(this.f54837c, gVar.f54837c) && Intrinsics.areEqual(this.f54838d, gVar.f54838d) && Intrinsics.areEqual(this.f54839e, gVar.f54839e) && C0076u.c(this.f54840f, gVar.f54840f);
    }

    public final int hashCode() {
        int hashCode = (this.f54839e.hashCode() + ((this.f54838d.hashCode() + ((this.f54837c.hashCode() + ((this.f54836b.hashCode() + (this.f54835a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31;
        int i10 = C0076u.f327i;
        return Long.hashCode(this.f54840f) + hashCode;
    }

    public final String toString() {
        return "InfoBottomSheetViewStyleState(titleStyle=" + this.f54835a + ", titleState=" + this.f54836b + ", descriptionStyle=" + this.f54837c + ", descriptionState=" + this.f54838d + ", closeIconImageStyle=" + this.f54839e + ", containerColor=" + C0076u.i(this.f54840f) + ")";
    }
}
