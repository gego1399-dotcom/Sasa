package y4;

import O4.C0650q;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import androidx.fragment.app.C0;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;
import java.util.ArrayList;
import java.util.Objects;

/* renamed from: y4.m, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public class C5320m extends C0 {
    @Override // androidx.fragment.app.C0
    public final void a(View view, Object obj) {
        ((u) obj).b(view);
    }

    @Override // androidx.fragment.app.C0
    public final void b(Object obj, ArrayList arrayList) {
        u uVar = (u) obj;
        if (uVar == null) {
            return;
        }
        int i10 = 0;
        if (uVar instanceof C5306A) {
            C5306A c5306a = (C5306A) uVar;
            int size = c5306a.f58240E.size();
            while (i10 < size) {
                b(c5306a.P(i10), arrayList);
                i10++;
            }
            return;
        }
        if (C0.k(uVar.f58327e) && C0.k(uVar.f58328f)) {
            int size2 = arrayList.size();
            while (i10 < size2) {
                uVar.b((View) arrayList.get(i10));
                i10++;
            }
        }
    }

    @Override // androidx.fragment.app.C0
    public final void c(Object obj) {
        r rVar = (r) obj;
        rVar.g();
        rVar.f58310d.a(rVar.f58313g.f58343x + 1);
    }

    @Override // androidx.fragment.app.C0
    public final void d(Object obj, T2.p pVar) {
        r rVar = (r) obj;
        rVar.f58312f = pVar;
        rVar.g();
        rVar.f58310d.a(BitmapDescriptorFactory.HUE_RED);
    }

    @Override // androidx.fragment.app.C0
    public final void e(ViewGroup viewGroup, Object obj) {
        y.a(viewGroup, (u) obj);
    }

    @Override // androidx.fragment.app.C0
    public final boolean g(Object obj) {
        return obj instanceof u;
    }

    @Override // androidx.fragment.app.C0
    public final Object h(Object obj) {
        if (obj != null) {
            return ((u) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.C0
    public final Object i(ViewGroup viewGroup, Object obj) {
        u uVar = (u) obj;
        ArrayList arrayList = y.f58352c;
        if (arrayList.contains(viewGroup) || !viewGroup.isLaidOut() || Build.VERSION.SDK_INT < 34) {
            return null;
        }
        if (!uVar.t()) {
            throw new IllegalArgumentException("The Transition must support seeking.");
        }
        arrayList.add(viewGroup);
        u clone = uVar.clone();
        C5306A c5306a = new C5306A();
        c5306a.O(clone);
        y.c(viewGroup, c5306a);
        viewGroup.setTag(R.id.transition_current_scene, null);
        x xVar = new x();
        xVar.f58348a = c5306a;
        xVar.f58349b = viewGroup;
        viewGroup.addOnAttachStateChangeListener(xVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(xVar);
        viewGroup.invalidate();
        r rVar = new r(c5306a);
        c5306a.f58344y = rVar;
        c5306a.a(rVar);
        return c5306a.f58344y;
    }

    @Override // androidx.fragment.app.C0
    public final boolean l() {
        return true;
    }

    @Override // androidx.fragment.app.C0
    public final boolean m(Object obj) {
        boolean t9 = ((u) obj).t();
        if (!t9) {
            Objects.toString(obj);
        }
        return t9;
    }

    @Override // androidx.fragment.app.C0
    public final Object n(Object obj, Object obj2, Object obj3) {
        u uVar = (u) obj;
        u uVar2 = (u) obj2;
        u uVar3 = (u) obj3;
        if (uVar != null && uVar2 != null) {
            C5306A c5306a = new C5306A();
            c5306a.O(uVar);
            c5306a.O(uVar2);
            c5306a.f58241F = false;
            uVar = c5306a;
        } else if (uVar == null) {
            uVar = uVar2 != null ? uVar2 : null;
        }
        if (uVar3 == null) {
            return uVar;
        }
        C5306A c5306a2 = new C5306A();
        if (uVar != null) {
            c5306a2.O(uVar);
        }
        c5306a2.O(uVar3);
        return c5306a2;
    }

    @Override // androidx.fragment.app.C0
    public final Object o(Object obj, Object obj2) {
        C5306A c5306a = new C5306A();
        if (obj != null) {
            c5306a.O((u) obj);
        }
        c5306a.O((u) obj2);
        return c5306a;
    }

    @Override // androidx.fragment.app.C0
    public final void p(Object obj, View view, ArrayList arrayList) {
        ((u) obj).a(new C5317j(view, arrayList));
    }

    @Override // androidx.fragment.app.C0
    public final void q(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2) {
        ((u) obj).a(new C5318k(this, obj2, arrayList, obj3, arrayList2));
    }

    @Override // androidx.fragment.app.C0
    public final void r(Object obj, float f6) {
        r rVar = (r) obj;
        boolean z5 = rVar.f58308b;
        if (z5) {
            C5306A c5306a = rVar.f58313g;
            long j10 = c5306a.f58343x;
            long j11 = (long) (f6 * j10);
            if (j11 == 0) {
                j11 = 1;
            }
            if (j11 == j10) {
                j11 = j10 - 1;
            }
            if (rVar.f58310d != null) {
                throw new IllegalStateException("setCurrentPlayTimeMillis() called after animation has been started");
            }
            long j12 = rVar.f58307a;
            if (j11 == j12 || !z5) {
                return;
            }
            if (!rVar.f58309c) {
                if (j11 == 0 && j12 > 0) {
                    j11 = -1;
                } else if (j11 == j10 && j12 < j10) {
                    j11 = j10 + 1;
                }
                if (j11 != j12) {
                    c5306a.F(j11, j12);
                    rVar.f58307a = j11;
                }
            }
            E6.m mVar = rVar.f58311e;
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            int i10 = (mVar.f4070a + 1) % 20;
            mVar.f4070a = i10;
            ((long[]) mVar.f4071b)[i10] = currentAnimationTimeMillis;
            ((float[]) mVar.f4072c)[i10] = j11;
        }
    }

    @Override // androidx.fragment.app.C0
    public final void s(View view, Object obj) {
        if (view != null) {
            C0.j(view, new Rect());
            ((u) obj).H(new C5316i());
        }
    }

    @Override // androidx.fragment.app.C0
    public final void t(Object obj, Rect rect) {
        ((u) obj).H(new C5316i());
    }

    @Override // androidx.fragment.app.C0
    public final void u(androidx.fragment.app.I i10, Object obj, N1.b bVar, Runnable runnable) {
        v(obj, bVar, null, runnable);
    }

    @Override // androidx.fragment.app.C0
    public final void v(Object obj, N1.b bVar, Ye.p pVar, Runnable runnable) {
        u uVar = (u) obj;
        C0650q c0650q = new C0650q(pVar, uVar, runnable, 15);
        synchronized (bVar) {
            while (bVar.f10484b) {
                try {
                    try {
                        bVar.wait();
                    } catch (InterruptedException unused) {
                    }
                } finally {
                }
            }
            if (((C0650q) bVar.f10485c) != c0650q) {
                bVar.f10485c = c0650q;
                if (bVar.f10483a) {
                    Runnable runnable2 = (Runnable) c0650q.f11148b;
                    u uVar2 = (u) c0650q.f11149c;
                    Runnable runnable3 = (Runnable) c0650q.f11150d;
                    if (runnable2 == null) {
                        uVar2.cancel();
                        runnable3.run();
                    } else {
                        runnable2.run();
                    }
                }
            }
        }
        uVar.a(new C5319l(runnable));
    }

    @Override // androidx.fragment.app.C0
    public final void w(Object obj, View view, ArrayList arrayList) {
        C5306A c5306a = (C5306A) obj;
        ArrayList arrayList2 = c5306a.f58328f;
        arrayList2.clear();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            C0.f((View) arrayList.get(i10), arrayList2);
        }
        arrayList2.add(view);
        arrayList.add(view);
        b(c5306a, arrayList);
    }

    @Override // androidx.fragment.app.C0
    public final void x(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        C5306A c5306a = (C5306A) obj;
        if (c5306a != null) {
            ArrayList arrayList3 = c5306a.f58328f;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            z(c5306a, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.C0
    public final Object y(Object obj) {
        if (obj == null) {
            return null;
        }
        C5306A c5306a = new C5306A();
        c5306a.O((u) obj);
        return c5306a;
    }

    public final void z(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        u uVar = (u) obj;
        int i10 = 0;
        if (uVar instanceof C5306A) {
            C5306A c5306a = (C5306A) uVar;
            int size = c5306a.f58240E.size();
            while (i10 < size) {
                z(c5306a.P(i10), arrayList, arrayList2);
                i10++;
            }
            return;
        }
        if (C0.k(uVar.f58327e)) {
            ArrayList arrayList3 = uVar.f58328f;
            if (arrayList3.size() == arrayList.size() && arrayList3.containsAll(arrayList)) {
                int size2 = arrayList2 == null ? 0 : arrayList2.size();
                while (i10 < size2) {
                    uVar.b((View) arrayList2.get(i10));
                    i10++;
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    uVar.C((View) arrayList.get(size3));
                }
            }
        }
    }
}
