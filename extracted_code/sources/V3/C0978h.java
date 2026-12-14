package V3;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: V3.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0978h {

    /* renamed from: a, reason: collision with root package name */
    public final W f16659a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f16660b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f16661c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f16662d;

    public C0978h(W w6, boolean z5, boolean z6) {
        if (!w6.f16638a && z5) {
            throw new IllegalArgumentException((w6.b() + " does not allow nullable values").toString());
        }
        this.f16659a = w6;
        this.f16660b = z5;
        this.f16661c = z6;
        this.f16662d = z6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(C0978h.class, obj.getClass())) {
            return false;
        }
        C0978h c0978h = (C0978h) obj;
        return this.f16660b == c0978h.f16660b && this.f16661c == c0978h.f16661c && Intrinsics.areEqual(this.f16659a, c0978h.f16659a);
    }

    public final int hashCode() {
        return ((((this.f16659a.hashCode() * 31) + (this.f16660b ? 1 : 0)) * 31) + (this.f16661c ? 1 : 0)) * 31;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C0978h.class.getSimpleName());
        sb2.append(" Type: " + this.f16659a);
        sb2.append(" Nullable: " + this.f16660b);
        if (this.f16661c) {
            sb2.append(" DefaultValue: null");
        }
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "sb.toString()");
        return sb3;
    }
}
