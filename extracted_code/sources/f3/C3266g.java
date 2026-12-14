package f3;

import I2.AbstractC0483a;
import z2.S;

/* renamed from: f3.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3266g extends o implements Comparable {

    /* renamed from: e, reason: collision with root package name */
    public final int f44460e;

    /* renamed from: f, reason: collision with root package name */
    public final int f44461f;

    public C3266g(int i10, S s6, int i11, C3269j c3269j, int i12) {
        super(i10, s6, i11);
        int i13;
        this.f44460e = AbstractC0483a.n(i12, c3269j.f44476C) ? 1 : 0;
        androidx.media3.common.b bVar = this.f44499d;
        int i14 = bVar.u;
        int i15 = -1;
        if (i14 != -1 && (i13 = bVar.f21815v) != -1) {
            i15 = i14 * i13;
        }
        this.f44461f = i15;
    }

    @Override // f3.o
    public final int a() {
        return this.f44460e;
    }

    @Override // f3.o
    public final /* bridge */ /* synthetic */ boolean b(o oVar) {
        return false;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.f44461f, ((C3266g) obj).f44461f);
    }
}
