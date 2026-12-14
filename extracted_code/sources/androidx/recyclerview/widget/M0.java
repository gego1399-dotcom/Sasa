package androidx.recyclerview.widget;

import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Arrays;
import y.AbstractC5277u;
import y.C5276t;

/* loaded from: classes3.dex */
public final class M0 {

    /* renamed from: a, reason: collision with root package name */
    public Object f22039a;

    /* renamed from: b, reason: collision with root package name */
    public Object f22040b;

    public M0(int i10) {
        switch (i10) {
            case 3:
                this.f22039a = new y.U(0);
                this.f22040b = new C5276t((Object) null);
                break;
            default:
                this.f22039a = new SparseIntArray();
                this.f22040b = new SparseIntArray();
                break;
        }
    }

    public static int d(int i10, int i11) {
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            i12++;
            if (i12 == i11) {
                i13++;
                i12 = 0;
            } else if (i12 > i11) {
                i13++;
                i12 = 1;
            }
        }
        return i12 + 1 > i11 ? i13 + 1 : i13;
    }

    public void a(G0 g02, Hi.g gVar) {
        y.U u = (y.U) this.f22039a;
        S0 s02 = (S0) u.get(g02);
        if (s02 == null) {
            s02 = S0.a();
            u.put(g02, s02);
        }
        s02.f22166c = gVar;
        s02.f22164a |= 8;
    }

    public void b() {
        int[] iArr = (int[]) this.f22039a;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        this.f22040b = null;
    }

    public void c(int i10) {
        int[] iArr = (int[]) this.f22039a;
        if (iArr == null) {
            int[] iArr2 = new int[Math.max(i10, 10) + 1];
            this.f22039a = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i10 >= iArr.length) {
            int length = iArr.length;
            while (length <= i10) {
                length *= 2;
            }
            int[] iArr3 = new int[length];
            this.f22039a = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            int[] iArr4 = (int[]) this.f22039a;
            Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
        }
    }

    public void e() {
        ((SparseIntArray) this.f22039a).clear();
    }

    public void f(int i10, int i11) {
        int[] iArr = (int[]) this.f22039a;
        if (iArr == null || i10 >= iArr.length) {
            return;
        }
        int i12 = i10 + i11;
        c(i12);
        int[] iArr2 = (int[]) this.f22039a;
        System.arraycopy(iArr2, i10, iArr2, i12, (iArr2.length - i10) - i11);
        Arrays.fill((int[]) this.f22039a, i10, i12, -1);
        ArrayList arrayList = (ArrayList) this.f22040b;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) this.f22040b).get(size);
            int i13 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f22186a;
            if (i13 >= i10) {
                staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f22186a = i13 + i11;
            }
        }
    }

    public void g(int i10, int i11) {
        int[] iArr = (int[]) this.f22039a;
        if (iArr == null || i10 >= iArr.length) {
            return;
        }
        int i12 = i10 + i11;
        c(i12);
        int[] iArr2 = (int[]) this.f22039a;
        System.arraycopy(iArr2, i12, iArr2, i10, (iArr2.length - i10) - i11);
        int[] iArr3 = (int[]) this.f22039a;
        Arrays.fill(iArr3, iArr3.length - i11, iArr3.length, -1);
        ArrayList arrayList = (ArrayList) this.f22040b;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) this.f22040b).get(size);
            int i13 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f22186a;
            if (i13 >= i10) {
                if (i13 < i12) {
                    ((ArrayList) this.f22040b).remove(size);
                } else {
                    staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f22186a = i13 - i11;
                }
            }
        }
    }

    public Hi.g h(G0 g02, int i10) {
        S0 s02;
        Hi.g gVar;
        y.U u = (y.U) this.f22039a;
        int d7 = u.d(g02);
        if (d7 >= 0 && (s02 = (S0) u.j(d7)) != null) {
            int i11 = s02.f22164a;
            if ((i11 & i10) != 0) {
                int i12 = i11 & (~i10);
                s02.f22164a = i12;
                if (i10 == 4) {
                    gVar = s02.f22165b;
                } else {
                    if (i10 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    gVar = s02.f22166c;
                }
                if ((i12 & 12) == 0) {
                    u.h(d7);
                    s02.f22164a = 0;
                    s02.f22165b = null;
                    s02.f22166c = null;
                    S0.f22163d.a(s02);
                }
                return gVar;
            }
        }
        return null;
    }

    public void i(G0 g02) {
        S0 s02 = (S0) ((y.U) this.f22039a).get(g02);
        if (s02 == null) {
            return;
        }
        s02.f22164a &= -2;
    }

    public void j(G0 g02) {
        C5276t c5276t = (C5276t) this.f22040b;
        int g8 = c5276t.g() - 1;
        while (true) {
            if (g8 < 0) {
                break;
            }
            if (g02 == c5276t.h(g8)) {
                Object[] objArr = c5276t.f57947c;
                Object obj = objArr[g8];
                Object obj2 = AbstractC5277u.f57949a;
                if (obj != obj2) {
                    objArr[g8] = obj2;
                    c5276t.f57945a = true;
                }
            } else {
                g8--;
            }
        }
        S0 s02 = (S0) ((y.U) this.f22039a).remove(g02);
        if (s02 != null) {
            s02.f22164a = 0;
            s02.f22165b = null;
            s02.f22166c = null;
            S0.f22163d.a(s02);
        }
    }
}
