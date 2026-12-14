package P;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class Y {

    /* renamed from: d, reason: collision with root package name */
    public static final Y f11744d;

    /* renamed from: a, reason: collision with root package name */
    public final int f11745a;

    /* renamed from: b, reason: collision with root package name */
    public final int f11746b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11747c;

    static {
        int i10 = 0;
        f11744d = new Y(i10, i10, 127);
    }

    public /* synthetic */ Y(int i10, int i11, int i12) {
        this(-1, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? -1 : i11, 0);
    }

    public static Y a(Y y6, int i10, int i11, int i12) {
        int i13 = y6.f11745a;
        y6.getClass();
        if ((i12 & 4) != 0) {
            i10 = y6.f11746b;
        }
        if ((i12 & 8) != 0) {
            i11 = y6.f11747c;
        }
        y6.getClass();
        y6.getClass();
        return new Y(i13, i10, i11, 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y)) {
            return false;
        }
        Y y6 = (Y) obj;
        return this.f11745a == y6.f11745a && Intrinsics.areEqual(null, null) && this.f11746b == y6.f11746b && this.f11747c == y6.f11747c && Intrinsics.areEqual(null, null) && Intrinsics.areEqual(null, null) && Intrinsics.areEqual(null, null);
    }

    public final int hashCode() {
        return A.B.e(this.f11747c, A.B.e(this.f11746b, Integer.hashCode(this.f11745a) * 961, 31), 29791);
    }

    public final String toString() {
        return "KeyboardOptions(capitalization=" + ((Object) i1.l.a(this.f11745a)) + ", autoCorrectEnabled=null, keyboardType=" + ((Object) i1.m.a(this.f11746b)) + ", imeAction=" + ((Object) i1.j.a(this.f11747c)) + ", platformImeOptions=nullshowKeyboardOnFocus=null, hintLocales=null)";
    }

    public Y(int i10, int i11, int i12, int i13) {
        this.f11745a = i10;
        this.f11746b = i11;
        this.f11747c = i12;
    }
}
