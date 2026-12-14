package kotlin;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class i implements Comparable {

    /* renamed from: e, reason: collision with root package name */
    public static final i f50862e = new i(2, 3, 10);

    /* renamed from: a, reason: collision with root package name */
    public final int f50863a;

    /* renamed from: b, reason: collision with root package name */
    public final int f50864b;

    /* renamed from: c, reason: collision with root package name */
    public final int f50865c;

    /* renamed from: d, reason: collision with root package name */
    public final int f50866d;

    public i(int i10, int i11, int i12) {
        this.f50863a = i10;
        this.f50864b = i11;
        this.f50865c = i12;
        if (i10 >= 0 && i10 < 256 && i11 >= 0 && i11 < 256 && i12 >= 0 && i12 < 256) {
            this.f50866d = (i10 << 16) + (i11 << 8) + i12;
            return;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + i10 + '.' + i11 + '.' + i12).toString());
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        i other = (i) obj;
        Intrinsics.d(other, "other");
        return this.f50866d - other.f50866d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        i iVar = obj instanceof i ? (i) obj : null;
        return iVar != null && this.f50866d == iVar.f50866d;
    }

    public final int hashCode() {
        return this.f50866d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f50863a);
        sb2.append('.');
        sb2.append(this.f50864b);
        sb2.append('.');
        sb2.append(this.f50865c);
        return sb2.toString();
    }
}
