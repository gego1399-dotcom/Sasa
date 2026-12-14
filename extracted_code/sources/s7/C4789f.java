package s7;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: s7.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4789f {

    /* renamed from: a, reason: collision with root package name */
    public final Z9.g f54831a;

    /* renamed from: b, reason: collision with root package name */
    public final Z9.g f54832b;

    /* renamed from: c, reason: collision with root package name */
    public final Z9.c f54833c;

    /* renamed from: d, reason: collision with root package name */
    public final long f54834d;

    static {
        int i10 = Z9.g.f19217e;
    }

    public C4789f(Z9.g gVar, Z9.g gVar2, Z9.c cVar, long j10) {
        this.f54831a = gVar;
        this.f54832b = gVar2;
        this.f54833c = cVar;
        this.f54834d = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4789f)) {
            return false;
        }
        C4789f c4789f = (C4789f) obj;
        return Intrinsics.areEqual(this.f54831a, c4789f.f54831a) && Intrinsics.areEqual(this.f54832b, c4789f.f54832b) && Intrinsics.areEqual(this.f54833c, c4789f.f54833c) && this.f54834d == c4789f.f54834d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f54834d) + ((this.f54833c.hashCode() + ((this.f54832b.hashCode() + (this.f54831a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "InfoBottomSheetStyle(titleStyle=" + this.f54831a + ", descriptionStyle=" + this.f54832b + ", closeIconImageStyle=" + this.f54833c + ", containerColor=" + this.f54834d + ")";
    }
}
