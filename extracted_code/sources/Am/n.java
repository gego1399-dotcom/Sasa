package am;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final i f20144a;

    /* renamed from: b, reason: collision with root package name */
    public final l f20145b;

    /* renamed from: c, reason: collision with root package name */
    public final EnumC1211C f20146c;

    /* renamed from: d, reason: collision with root package name */
    public final EnumC1212a f20147d;

    public n(i iVar, l lVar, EnumC1211C enumC1211C, EnumC1212a enumC1212a) {
        this.f20144a = iVar;
        this.f20145b = lVar;
        this.f20146c = enumC1211C;
        this.f20147d = enumC1212a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n.class != obj.getClass()) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.areEqual(this.f20144a, nVar.f20144a) && Intrinsics.areEqual(this.f20145b, nVar.f20145b) && this.f20146c == nVar.f20146c && this.f20147d == nVar.f20147d;
    }

    public final int hashCode() {
        return this.f20147d.hashCode() + ((this.f20146c.hashCode() + Rh.C.e(this.f20144a.f20140a.hashCode() * 31, 31, this.f20145b.f20141a)) * 31);
    }
}
