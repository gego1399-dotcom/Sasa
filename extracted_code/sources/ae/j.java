package ae;

import Ak.J;
import com.google.android.gms.internal.measurement.C2313u;
import com.google.android.gms.internal.measurement.l9;
import dc.m1;
import dc.p1;
import dc.s1;
import de.C2957h;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
public final class j implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19926a;

    /* renamed from: b, reason: collision with root package name */
    public int f19927b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19928c;

    public /* synthetic */ j(int i10, Object obj) {
        this.f19926a = i10;
        this.f19928c = obj;
        this.f19927b = 0;
    }

    private final void a() {
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f19926a) {
            case 0:
                if (this.f19927b >= 0) {
                }
                break;
            case 1:
                int i10 = this.f19927b;
                C2313u c2313u = (C2313u) this.f19928c;
                if (i10 < c2313u.n() - c2313u.f()) {
                }
                break;
            case 2:
                if (this.f19927b < ((l9) ((J) this.f19928c).f876b).f30308e) {
                }
                break;
            case 3:
                p1 p1Var = (p1) this.f19928c;
                for (int i11 = this.f19927b; i11 < p1Var.f42209b.size(); i11++) {
                    if (p1Var.f42209b.get(i11) != null) {
                        break;
                    }
                }
                break;
            case 4:
                if (this.f19927b < ((s1) this.f19928c).f42259b.length()) {
                }
                break;
            default:
                if (this.f19927b < ((C2957h) this.f19928c).f42396c) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f19926a) {
            case 0:
                int i10 = this.f19927b;
                f fVar = new f();
                Math.pow(2.0d, i10);
                this.f19927b--;
                return fVar;
            case 1:
                int i11 = this.f19927b;
                C2313u c2313u = (C2313u) this.f19928c;
                if (i11 >= c2313u.n() - c2313u.f()) {
                    throw new NoSuchElementException();
                }
                Object obj = c2313u.f30439b.f30459a[c2313u.f() + i11];
                this.f19927b = i11 + 1;
                return obj;
            case 2:
                int i12 = this.f19927b;
                this.f19927b = i12 + 1;
                l9 l9Var = (l9) ((J) this.f19928c).f876b;
                return l9Var.d(l9Var.f30307d[i12] & 31);
            case 3:
                int i13 = this.f19927b;
                p1 p1Var = (p1) this.f19928c;
                if (i13 >= p1Var.f42209b.size()) {
                    throw new NoSuchElementException();
                }
                for (int i14 = this.f19927b; i14 < p1Var.f42209b.size(); i14++) {
                    if (p1Var.f42209b.get(i14) != null) {
                        this.f19927b = i14;
                        int i15 = this.f19927b;
                        this.f19927b = i15 + 1;
                        return new m1(Double.valueOf(i15));
                    }
                }
                throw new NoSuchElementException();
            case 4:
                if (this.f19927b >= ((s1) this.f19928c).f42259b.length()) {
                    throw new NoSuchElementException();
                }
                int i16 = this.f19927b;
                this.f19927b = i16 + 1;
                return new m1(Double.valueOf(i16));
            default:
                if (!hasNext()) {
                    throw new NoSuchElementException("No more elements.");
                }
                le.c[] cVarArr = ((C2957h) this.f19928c).f42394a;
                int i17 = this.f19927b;
                le.c cVar = cVarArr[i17];
                this.f19927b = i17 + 1;
                return cVar;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f19926a) {
            case 0:
                return;
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            case 4:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException("Can't remove component from immutable Path!");
        }
    }

    public j(C2957h c2957h) {
        this.f19926a = 5;
        this.f19928c = c2957h;
        this.f19927b = c2957h.f42395b;
    }

    public j(k kVar) {
        this.f19926a = 0;
        this.f19928c = kVar;
        this.f19927b = kVar.f19930b - 1;
    }
}
