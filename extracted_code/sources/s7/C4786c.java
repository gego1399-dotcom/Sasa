package s7;

import A.B;
import A0.C0076u;
import aa.C1138d;
import kotlin.jvm.internal.Intrinsics;
import t0.InterfaceC4837r;

/* renamed from: s7.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4786c {

    /* renamed from: a, reason: collision with root package name */
    public final C1138d f54818a;

    /* renamed from: b, reason: collision with root package name */
    public final Y9.d f54819b;

    /* renamed from: c, reason: collision with root package name */
    public final Z9.c f54820c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC4837r f54821d;

    /* renamed from: e, reason: collision with root package name */
    public final long f54822e;

    /* renamed from: f, reason: collision with root package name */
    public final g f54823f;

    public C4786c(C1138d textLabelStyle, Y9.d textLabelState, Z9.c cVar, InterfaceC4837r containerModifier, long j10, g gVar) {
        Intrinsics.d(textLabelStyle, "textLabelStyle");
        Intrinsics.d(textLabelState, "textLabelState");
        Intrinsics.d(containerModifier, "containerModifier");
        this.f54818a = textLabelStyle;
        this.f54819b = textLabelState;
        this.f54820c = cVar;
        this.f54821d = containerModifier;
        this.f54822e = j10;
        this.f54823f = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4786c)) {
            return false;
        }
        C4786c c4786c = (C4786c) obj;
        return Intrinsics.areEqual(this.f54818a, c4786c.f54818a) && Intrinsics.areEqual(this.f54819b, c4786c.f54819b) && Intrinsics.areEqual(this.f54820c, c4786c.f54820c) && Intrinsics.areEqual(this.f54821d, c4786c.f54821d) && C0076u.c(this.f54822e, c4786c.f54822e) && Intrinsics.areEqual(this.f54823f, c4786c.f54823f);
    }

    public final int hashCode() {
        int hashCode = (this.f54821d.hashCode() + ((this.f54820c.hashCode() + ((this.f54819b.hashCode() + (this.f54818a.hashCode() * 31)) * 31)) * 31)) * 31;
        int i10 = C0076u.f327i;
        return this.f54823f.hashCode() + B.f(hashCode, 31, this.f54822e);
    }

    public final String toString() {
        return "CardNumberComponentViewStyleState(textLabelStyle=" + this.f54818a + ", textLabelState=" + this.f54819b + ", infoImageStyle=" + this.f54820c + ", containerModifier=" + this.f54821d + ", selectedBorderColor=" + C0076u.i(this.f54822e) + ", infoBottomSheetViewStyleState=" + this.f54823f + ")";
    }
}
