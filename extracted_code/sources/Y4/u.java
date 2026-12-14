package y4;

import R1.C0746a0;
import R1.W;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import de.C2959j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import y.C5263f;
import y.C5276t;

/* loaded from: classes3.dex */
public abstract class u implements Cloneable {

    /* renamed from: A, reason: collision with root package name */
    public static final Animator[] f58319A = new Animator[0];

    /* renamed from: B, reason: collision with root package name */
    public static final int[] f58320B = {2, 1, 3, 4};

    /* renamed from: C, reason: collision with root package name */
    public static final tj.c f58321C = new tj.c(18);

    /* renamed from: D, reason: collision with root package name */
    public static final ThreadLocal f58322D = new ThreadLocal();

    /* renamed from: k, reason: collision with root package name */
    public ArrayList f58333k;

    /* renamed from: l, reason: collision with root package name */
    public ArrayList f58334l;
    public s[] m;

    /* renamed from: v, reason: collision with root package name */
    public C5316i f58341v;

    /* renamed from: x, reason: collision with root package name */
    public long f58343x;

    /* renamed from: y, reason: collision with root package name */
    public r f58344y;

    /* renamed from: z, reason: collision with root package name */
    public long f58345z;

    /* renamed from: a, reason: collision with root package name */
    public final String f58323a = getClass().getName();

    /* renamed from: b, reason: collision with root package name */
    public long f58324b = -1;

    /* renamed from: c, reason: collision with root package name */
    public long f58325c = -1;

    /* renamed from: d, reason: collision with root package name */
    public TimeInterpolator f58326d = null;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f58327e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f58328f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public C2959j f58329g = new C2959j();

    /* renamed from: h, reason: collision with root package name */
    public C2959j f58330h = new C2959j();

    /* renamed from: i, reason: collision with root package name */
    public C5306A f58331i = null;

    /* renamed from: j, reason: collision with root package name */
    public final int[] f58332j = f58320B;
    public final ArrayList n = new ArrayList();

    /* renamed from: o, reason: collision with root package name */
    public Animator[] f58335o = f58319A;

    /* renamed from: p, reason: collision with root package name */
    public int f58336p = 0;

    /* renamed from: q, reason: collision with root package name */
    public boolean f58337q = false;

    /* renamed from: r, reason: collision with root package name */
    public boolean f58338r = false;

    /* renamed from: s, reason: collision with root package name */
    public u f58339s = null;

    /* renamed from: t, reason: collision with root package name */
    public ArrayList f58340t = null;
    public ArrayList u = new ArrayList();

    /* renamed from: w, reason: collision with root package name */
    public tj.c f58342w = f58321C;

    public static void c(C2959j c2959j, View view, D d7) {
        C5263f c5263f = (C5263f) c2959j.f42403b;
        C5263f c5263f2 = (C5263f) c2959j.f42405d;
        SparseArray sparseArray = (SparseArray) c2959j.f42406e;
        C5276t c5276t = (C5276t) c2959j.f42404c;
        c5263f.put(view, d7);
        int id2 = view.getId();
        if (id2 >= 0) {
            if (sparseArray.indexOfKey(id2) >= 0) {
                sparseArray.put(id2, null);
            } else {
                sparseArray.put(id2, view);
            }
        }
        WeakHashMap weakHashMap = W.f13115a;
        String transitionName = view.getTransitionName();
        if (transitionName != null) {
            if (c5263f2.containsKey(transitionName)) {
                c5263f2.put(transitionName, null);
            } else {
                c5263f2.put(transitionName, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (c5276t.c(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    c5276t.e(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) c5276t.b(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    c5276t.e(itemIdAtPosition, null);
                }
            }
        }
    }

    public static C5263f p() {
        ThreadLocal threadLocal = f58322D;
        C5263f c5263f = (C5263f) threadLocal.get();
        if (c5263f != null) {
            return c5263f;
        }
        C5263f c5263f2 = new C5263f(0);
        threadLocal.set(c5263f2);
        return c5263f2;
    }

    public static boolean w(D d7, D d8, String str) {
        Object obj = d7.f58246a.get(str);
        Object obj2 = d8.f58246a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public u B(s sVar) {
        u uVar;
        ArrayList arrayList = this.f58340t;
        if (arrayList != null) {
            if (!arrayList.remove(sVar) && (uVar = this.f58339s) != null) {
                uVar.B(sVar);
            }
            if (this.f58340t.size() == 0) {
                this.f58340t = null;
            }
        }
        return this;
    }

    public void C(View view) {
        this.f58328f.remove(view);
    }

    public void D(View view) {
        if (this.f58337q) {
            if (!this.f58338r) {
                ArrayList arrayList = this.n;
                int size = arrayList.size();
                Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f58335o);
                this.f58335o = f58319A;
                for (int i10 = size - 1; i10 >= 0; i10--) {
                    Animator animator = animatorArr[i10];
                    animatorArr[i10] = null;
                    animator.resume();
                }
                this.f58335o = animatorArr;
                x(this, t.f58318N0, false);
            }
            this.f58337q = false;
        }
    }

    public void E() {
        M();
        C5263f p10 = p();
        Iterator it = this.u.iterator();
        while (it.hasNext()) {
            Animator animator = (Animator) it.next();
            if (p10.containsKey(animator)) {
                M();
                if (animator != null) {
                    animator.addListener(new C0746a0(this, p10));
                    long j10 = this.f58325c;
                    if (j10 >= 0) {
                        animator.setDuration(j10);
                    }
                    long j11 = this.f58324b;
                    if (j11 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j11);
                    }
                    TimeInterpolator timeInterpolator = this.f58326d;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new Bc.a(7, this));
                    animator.start();
                }
            }
        }
        this.u.clear();
        m();
    }

    public void F(long j10, long j11) {
        long j12 = this.f58343x;
        int i10 = 0;
        boolean z5 = j10 < j11;
        if ((j11 < 0 && j10 >= 0) || (j11 > j12 && j10 <= j12)) {
            this.f58338r = false;
            x(this, t.f58314J0, z5);
        }
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f58335o);
        this.f58335o = f58319A;
        while (i10 < size) {
            Animator animator = animatorArr[i10];
            animatorArr[i10] = null;
            p.b(animator, Math.min(Math.max(0L, j10), p.a(animator)));
            i10++;
            j12 = j12;
        }
        long j13 = j12;
        this.f58335o = animatorArr;
        if ((j10 <= j13 || j11 > j13) && (j10 >= 0 || j11 < 0)) {
            return;
        }
        if (j10 > j13) {
            this.f58338r = true;
        }
        x(this, t.f58315K0, z5);
    }

    public void G(long j10) {
        this.f58325c = j10;
    }

    public void H(C5316i c5316i) {
        this.f58341v = c5316i;
    }

    public void I(TimeInterpolator timeInterpolator) {
        this.f58326d = timeInterpolator;
    }

    public void J(tj.c cVar) {
        if (cVar == null) {
            this.f58342w = f58321C;
        } else {
            this.f58342w = cVar;
        }
    }

    public void K() {
    }

    public void L(long j10) {
        this.f58324b = j10;
    }

    public final void M() {
        if (this.f58336p == 0) {
            x(this, t.f58314J0, false);
            this.f58338r = false;
        }
        this.f58336p++;
    }

    public String N(String str) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(getClass().getSimpleName());
        sb2.append("@");
        sb2.append(Integer.toHexString(hashCode()));
        sb2.append(": ");
        if (this.f58325c != -1) {
            sb2.append("dur(");
            sb2.append(this.f58325c);
            sb2.append(") ");
        }
        if (this.f58324b != -1) {
            sb2.append("dly(");
            sb2.append(this.f58324b);
            sb2.append(") ");
        }
        if (this.f58326d != null) {
            sb2.append("interp(");
            sb2.append(this.f58326d);
            sb2.append(") ");
        }
        ArrayList arrayList = this.f58327e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f58328f;
        if (size > 0 || arrayList2.size() > 0) {
            sb2.append("tgts(");
            if (arrayList.size() > 0) {
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    if (i10 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(arrayList.get(i10));
                }
            }
            if (arrayList2.size() > 0) {
                for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                    if (i11 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(arrayList2.get(i11));
                }
            }
            sb2.append(")");
        }
        return sb2.toString();
    }

    public void a(s sVar) {
        if (this.f58340t == null) {
            this.f58340t = new ArrayList();
        }
        this.f58340t.add(sVar);
    }

    public void b(View view) {
        this.f58328f.add(view);
    }

    public void cancel() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f58335o);
        this.f58335o = f58319A;
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator animator = animatorArr[i10];
            animatorArr[i10] = null;
            animator.cancel();
        }
        this.f58335o = animatorArr;
        x(this, t.f58316L0, false);
    }

    public abstract void d(D d7);

    public final void e(View view, boolean z5) {
        if (view == null) {
            return;
        }
        view.getId();
        if (view.getParent() instanceof ViewGroup) {
            D d7 = new D(view);
            if (z5) {
                g(d7);
            } else {
                d(d7);
            }
            d7.f58248c.add(this);
            f(d7);
            if (z5) {
                c(this.f58329g, view, d7);
            } else {
                c(this.f58330h, view, d7);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                e(viewGroup.getChildAt(i10), z5);
            }
        }
    }

    public void f(D d7) {
    }

    public abstract void g(D d7);

    public final void h(ViewGroup viewGroup, boolean z5) {
        i(z5);
        ArrayList arrayList = this.f58327e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f58328f;
        if (size <= 0 && arrayList2.size() <= 0) {
            e(viewGroup, z5);
            return;
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            View findViewById = viewGroup.findViewById(((Integer) arrayList.get(i10)).intValue());
            if (findViewById != null) {
                D d7 = new D(findViewById);
                if (z5) {
                    g(d7);
                } else {
                    d(d7);
                }
                d7.f58248c.add(this);
                f(d7);
                if (z5) {
                    c(this.f58329g, findViewById, d7);
                } else {
                    c(this.f58330h, findViewById, d7);
                }
            }
        }
        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
            View view = (View) arrayList2.get(i11);
            D d8 = new D(view);
            if (z5) {
                g(d8);
            } else {
                d(d8);
            }
            d8.f58248c.add(this);
            f(d8);
            if (z5) {
                c(this.f58329g, view, d8);
            } else {
                c(this.f58330h, view, d8);
            }
        }
    }

    public final void i(boolean z5) {
        if (z5) {
            ((C5263f) this.f58329g.f42403b).clear();
            ((SparseArray) this.f58329g.f42406e).clear();
            ((C5276t) this.f58329g.f42404c).a();
        } else {
            ((C5263f) this.f58330h.f42403b).clear();
            ((SparseArray) this.f58330h.f42406e).clear();
            ((C5276t) this.f58330h.f42404c).a();
        }
    }

    @Override // 
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public u clone() {
        try {
            u uVar = (u) super.clone();
            uVar.u = new ArrayList();
            uVar.f58329g = new C2959j();
            uVar.f58330h = new C2959j();
            uVar.f58333k = null;
            uVar.f58334l = null;
            uVar.f58344y = null;
            uVar.f58339s = this;
            uVar.f58340t = null;
            return uVar;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    public Animator k(ViewGroup viewGroup, D d7, D d8) {
        return null;
    }

    public void l(ViewGroup viewGroup, C2959j c2959j, C2959j c2959j2, ArrayList arrayList, ArrayList arrayList2) {
        int i10;
        boolean z5;
        View view;
        D d7;
        Animator animator;
        D d8;
        C5263f p10 = p();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        boolean z6 = o().f58344y != null;
        int i11 = 0;
        while (i11 < size) {
            D d10 = (D) arrayList.get(i11);
            D d11 = (D) arrayList2.get(i11);
            if (d10 != null && !d10.f58248c.contains(this)) {
                d10 = null;
            }
            if (d11 != null && !d11.f58248c.contains(this)) {
                d11 = null;
            }
            if ((d10 != null || d11 != null) && (d10 == null || d11 == null || u(d10, d11))) {
                Animator k10 = k(viewGroup, d10, d11);
                if (k10 != null) {
                    String str = this.f58323a;
                    if (d11 != null) {
                        view = d11.f58247b;
                        String[] q5 = q();
                        if (q5 != null && q5.length > 0) {
                            d8 = new D(view);
                            D d12 = (D) ((C5263f) c2959j2.f42403b).get(view);
                            i10 = size;
                            z5 = z6;
                            if (d12 != null) {
                                for (String str2 : q5) {
                                    d8.f58246a.put(str2, d12.f58246a.get(str2));
                                }
                            }
                            int i12 = p10.f57902c;
                            int i13 = 0;
                            while (true) {
                                if (i13 >= i12) {
                                    animator = k10;
                                    break;
                                }
                                C5322o c5322o = (C5322o) p10.get((Animator) p10.f(i13));
                                if (c5322o.f58302c != null && c5322o.f58300a == view && c5322o.f58301b.equals(str) && c5322o.f58302c.equals(d8)) {
                                    animator = null;
                                    break;
                                }
                                i13++;
                            }
                        } else {
                            i10 = size;
                            z5 = z6;
                            animator = k10;
                            d8 = null;
                        }
                        k10 = animator;
                        d7 = d8;
                    } else {
                        i10 = size;
                        z5 = z6;
                        view = d10.f58247b;
                        d7 = null;
                    }
                    if (k10 != null) {
                        WindowId windowId = viewGroup.getWindowId();
                        C5322o c5322o2 = new C5322o();
                        c5322o2.f58300a = view;
                        c5322o2.f58301b = str;
                        c5322o2.f58302c = d7;
                        c5322o2.f58303d = windowId;
                        c5322o2.f58304e = this;
                        c5322o2.f58305f = k10;
                        if (z5) {
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.play(k10);
                            k10 = animatorSet;
                        }
                        p10.put(k10, c5322o2);
                        this.u.add(k10);
                    }
                    i11++;
                    size = i10;
                    z6 = z5;
                }
            }
            i10 = size;
            z5 = z6;
            i11++;
            size = i10;
            z6 = z5;
        }
        if (sparseIntArray.size() != 0) {
            for (int i14 = 0; i14 < sparseIntArray.size(); i14++) {
                C5322o c5322o3 = (C5322o) p10.get((Animator) this.u.get(sparseIntArray.keyAt(i14)));
                c5322o3.f58305f.setStartDelay(c5322o3.f58305f.getStartDelay() + (sparseIntArray.valueAt(i14) - Long.MAX_VALUE));
            }
        }
    }

    public final void m() {
        int i10 = this.f58336p - 1;
        this.f58336p = i10;
        if (i10 == 0) {
            x(this, t.f58315K0, false);
            for (int i11 = 0; i11 < ((C5276t) this.f58329g.f42404c).g(); i11++) {
                View view = (View) ((C5276t) this.f58329g.f42404c).h(i11);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i12 = 0; i12 < ((C5276t) this.f58330h.f42404c).g(); i12++) {
                View view2 = (View) ((C5276t) this.f58330h.f42404c).h(i12);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.f58338r = true;
        }
    }

    public final D n(View view, boolean z5) {
        C5306A c5306a = this.f58331i;
        if (c5306a != null) {
            return c5306a.n(view, z5);
        }
        ArrayList arrayList = z5 ? this.f58333k : this.f58334l;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            }
            D d7 = (D) arrayList.get(i10);
            if (d7 == null) {
                return null;
            }
            if (d7.f58247b == view) {
                break;
            }
            i10++;
        }
        if (i10 >= 0) {
            return (D) (z5 ? this.f58334l : this.f58333k).get(i10);
        }
        return null;
    }

    public final u o() {
        C5306A c5306a = this.f58331i;
        return c5306a != null ? c5306a.o() : this;
    }

    public String[] q() {
        return null;
    }

    public final D r(View view, boolean z5) {
        C5306A c5306a = this.f58331i;
        if (c5306a != null) {
            return c5306a.r(view, z5);
        }
        return (D) ((C5263f) (z5 ? this.f58329g : this.f58330h).f42403b).get(view);
    }

    public boolean s() {
        return !this.n.isEmpty();
    }

    public abstract boolean t();

    public final String toString() {
        return N("");
    }

    public boolean u(D d7, D d8) {
        if (d7 != null && d8 != null) {
            String[] q5 = q();
            if (q5 != null) {
                for (String str : q5) {
                    if (w(d7, d8, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = d7.f58246a.keySet().iterator();
                while (it.hasNext()) {
                    if (w(d7, d8, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean v(View view) {
        int id2 = view.getId();
        ArrayList arrayList = this.f58327e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f58328f;
        return (size == 0 && arrayList2.size() == 0) || arrayList.contains(Integer.valueOf(id2)) || arrayList2.contains(view);
    }

    public final void x(u uVar, t tVar, boolean z5) {
        u uVar2 = this.f58339s;
        if (uVar2 != null) {
            uVar2.x(uVar, tVar, z5);
        }
        ArrayList arrayList = this.f58340t;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.f58340t.size();
        s[] sVarArr = this.m;
        if (sVarArr == null) {
            sVarArr = new s[size];
        }
        this.m = null;
        s[] sVarArr2 = (s[]) this.f58340t.toArray(sVarArr);
        for (int i10 = 0; i10 < size; i10++) {
            tVar.b(sVarArr2[i10], uVar, z5);
            sVarArr2[i10] = null;
        }
        this.m = sVarArr2;
    }

    public void y(View view) {
        if (this.f58338r) {
            return;
        }
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f58335o);
        this.f58335o = f58319A;
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator animator = animatorArr[i10];
            animatorArr[i10] = null;
            animator.pause();
        }
        this.f58335o = animatorArr;
        x(this, t.f58317M0, false);
        this.f58337q = true;
    }

    public void z() {
        C5263f p10 = p();
        this.f58343x = 0L;
        for (int i10 = 0; i10 < this.u.size(); i10++) {
            Animator animator = (Animator) this.u.get(i10);
            C5322o c5322o = (C5322o) p10.get(animator);
            if (animator != null && c5322o != null) {
                Animator animator2 = c5322o.f58305f;
                long j10 = this.f58325c;
                if (j10 >= 0) {
                    animator2.setDuration(j10);
                }
                long j11 = this.f58324b;
                if (j11 >= 0) {
                    animator2.setStartDelay(animator2.getStartDelay() + j11);
                }
                TimeInterpolator timeInterpolator = this.f58326d;
                if (timeInterpolator != null) {
                    animator2.setInterpolator(timeInterpolator);
                }
                this.n.add(animator);
                this.f58343x = Math.max(this.f58343x, p.a(animator));
            }
        }
        this.u.clear();
    }
}
