package l4;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: l4.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4137f implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final int f51257a;

    /* renamed from: b, reason: collision with root package name */
    public final int f51258b;

    /* renamed from: c, reason: collision with root package name */
    public final String f51259c;

    /* renamed from: d, reason: collision with root package name */
    public final String f51260d;

    public C4137f(int i10, String from, int i11, String to) {
        Intrinsics.d(from, "from");
        Intrinsics.d(to, "to");
        this.f51257a = i10;
        this.f51258b = i11;
        this.f51259c = from;
        this.f51260d = to;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C4137f other = (C4137f) obj;
        Intrinsics.d(other, "other");
        int i10 = this.f51257a - other.f51257a;
        return i10 == 0 ? this.f51258b - other.f51258b : i10;
    }
}
