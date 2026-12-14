package G2;

import P4.y;
import Rh.C;
import java.util.ArrayList;
import java.util.TreeSet;

/* loaded from: classes3.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final int f5518a;

    /* renamed from: b, reason: collision with root package name */
    public final String f5519b;

    /* renamed from: c, reason: collision with root package name */
    public final TreeSet f5520c = new TreeSet();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f5521d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public r f5522e;

    public n(int i10, String str, r rVar) {
        this.f5518a = i10;
        this.f5519b = str;
        this.f5522e = rVar;
    }

    public final long a(long j10, long j11) {
        y.k(j10 >= 0);
        y.k(j11 >= 0);
        x b7 = b(j10, j11);
        long j12 = b7.f5502c;
        if (!b7.f5503d) {
            if (j12 == -1) {
                j12 = Long.MAX_VALUE;
            }
            return -Math.min(j12, j11);
        }
        long j13 = j10 + j11;
        long j14 = j13 >= 0 ? j13 : Long.MAX_VALUE;
        long j15 = b7.f5501b + j12;
        if (j15 < j14) {
            for (x xVar : this.f5520c.tailSet(b7, false)) {
                long j16 = xVar.f5501b;
                if (j16 > j15) {
                    break;
                }
                j15 = Math.max(j15, j16 + xVar.f5502c);
                if (j15 >= j14) {
                    break;
                }
            }
        }
        return Math.min(j15 - j10, j11);
    }

    public final x b(long j10, long j11) {
        long j12 = j11;
        x xVar = new x(this.f5519b, j10, -1L, -9223372036854775807L, null);
        TreeSet treeSet = this.f5520c;
        x xVar2 = (x) treeSet.floor(xVar);
        if (xVar2 != null && xVar2.f5501b + xVar2.f5502c > j10) {
            return xVar2;
        }
        x xVar3 = (x) treeSet.ceiling(xVar);
        if (xVar3 != null) {
            long j13 = xVar3.f5501b - j10;
            j12 = j12 == -1 ? j13 : Math.min(j13, j12);
        }
        return new x(this.f5519b, j10, j12, -9223372036854775807L, null);
    }

    public final boolean c(long j10, long j11) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f5521d;
            if (i10 >= arrayList.size()) {
                return false;
            }
            m mVar = (m) arrayList.get(i10);
            long j12 = mVar.f5516a;
            long j13 = mVar.f5517b;
            if (j13 == -1) {
                if (j10 >= j12) {
                    return true;
                }
            } else if (j11 != -1 && j12 <= j10 && j10 + j11 <= j12 + j13) {
                return true;
            }
            i10++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n.class == obj.getClass()) {
            n nVar = (n) obj;
            if (this.f5518a == nVar.f5518a && this.f5519b.equals(nVar.f5519b) && this.f5520c.equals(nVar.f5520c) && this.f5522e.equals(nVar.f5522e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f5522e.hashCode() + C.e(this.f5518a * 31, 31, this.f5519b);
    }
}
