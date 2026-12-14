package al;

import R1.Y;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class b implements k, c {

    /* renamed from: a, reason: collision with root package name */
    public final k f20059a;

    /* renamed from: b, reason: collision with root package name */
    public final int f20060b;

    public b(k sequence, int i10) {
        Intrinsics.d(sequence, "sequence");
        this.f20059a = sequence;
        this.f20060b = i10;
        if (i10 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i10 + '.').toString());
    }

    @Override // al.c
    public final k a(int i10) {
        int i11 = this.f20060b + i10;
        return i11 < 0 ? new b(this, i10) : new b(this.f20059a, i11);
    }

    @Override // al.k
    public final Iterator iterator() {
        return new Y(this);
    }
}
