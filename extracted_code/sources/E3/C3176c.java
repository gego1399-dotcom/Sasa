package e3;

import P4.y;
import hd.C3584p;
import hd.C3593z;
import hd.E;
import hd.F;
import hd.J;
import hd.j0;
import hd.l0;
import hd.u0;
import java.util.ArrayList;

/* renamed from: e3.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3176c implements InterfaceC3174a {

    /* renamed from: b, reason: collision with root package name */
    public static final C3593z f43915b = new C3593z(new C3584p(new H3.a(8), j0.f46294a), new C3584p(new H3.a(9), u0.f46349a));

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f43916a = new ArrayList();

    @Override // e3.InterfaceC3174a
    public final J a(long j10) {
        ArrayList arrayList = this.f43916a;
        if (!arrayList.isEmpty()) {
            if (j10 >= ((H3.b) arrayList.get(0)).f6126b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    H3.b bVar = (H3.b) arrayList.get(i10);
                    if (j10 >= bVar.f6126b && j10 < bVar.f6128d) {
                        arrayList2.add(bVar);
                    }
                    if (j10 < bVar.f6126b) {
                        break;
                    }
                }
                l0 L10 = J.L(f43915b, arrayList2);
                E z5 = J.z();
                for (int i11 = 0; i11 < L10.f46304d; i11++) {
                    z5.d(((H3.b) L10.get(i11)).f6125a);
                }
                return z5.g();
            }
        }
        F f6 = J.f46228b;
        return l0.f46302e;
    }

    @Override // e3.InterfaceC3174a
    public final long b(long j10) {
        ArrayList arrayList = this.f43916a;
        if (arrayList.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j10 < ((H3.b) arrayList.get(0)).f6126b) {
            return -9223372036854775807L;
        }
        long j11 = ((H3.b) arrayList.get(0)).f6126b;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            long j12 = ((H3.b) arrayList.get(i10)).f6126b;
            long j13 = ((H3.b) arrayList.get(i10)).f6128d;
            if (j13 > j10) {
                if (j12 > j10) {
                    break;
                }
                j11 = Math.max(j11, j12);
            } else {
                j11 = Math.max(j11, j13);
            }
        }
        return j11;
    }

    @Override // e3.InterfaceC3174a
    public final long c(long j10) {
        int i10 = 0;
        long j11 = -9223372036854775807L;
        while (true) {
            ArrayList arrayList = this.f43916a;
            if (i10 >= arrayList.size()) {
                break;
            }
            long j12 = ((H3.b) arrayList.get(i10)).f6126b;
            long j13 = ((H3.b) arrayList.get(i10)).f6128d;
            if (j10 < j12) {
                j11 = j11 == -9223372036854775807L ? j12 : Math.min(j11, j12);
            } else {
                if (j10 < j13) {
                    j11 = j11 == -9223372036854775807L ? j13 : Math.min(j11, j13);
                }
                i10++;
            }
        }
        if (j11 != -9223372036854775807L) {
            return j11;
        }
        return Long.MIN_VALUE;
    }

    @Override // e3.InterfaceC3174a
    public final void clear() {
        this.f43916a.clear();
    }

    @Override // e3.InterfaceC3174a
    public final boolean d(H3.b bVar, long j10) {
        long j11 = bVar.f6126b;
        y.k(j11 != -9223372036854775807L);
        y.k(bVar.f6127c != -9223372036854775807L);
        boolean z5 = j11 <= j10 && j10 < bVar.f6128d;
        ArrayList arrayList = this.f43916a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j11 >= ((H3.b) arrayList.get(size)).f6126b) {
                arrayList.add(size + 1, bVar);
                return z5;
            }
        }
        arrayList.add(0, bVar);
        return z5;
    }

    @Override // e3.InterfaceC3174a
    public final void g(long j10) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f43916a;
            if (i10 >= arrayList.size()) {
                return;
            }
            long j11 = ((H3.b) arrayList.get(i10)).f6126b;
            if (j10 > j11 && j10 > ((H3.b) arrayList.get(i10)).f6128d) {
                arrayList.remove(i10);
                i10--;
            } else if (j10 < j11) {
                return;
            }
            i10++;
        }
    }
}
