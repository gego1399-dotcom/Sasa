package androidx.fragment.app;

import R1.ViewTreeObserverOnPreDrawListenerC0781z;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import e.C3080a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import y.C5263f;

/* renamed from: androidx.fragment.app.n, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1315n extends G0 {

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f21563c;

    /* renamed from: d, reason: collision with root package name */
    public final H0 f21564d;

    /* renamed from: e, reason: collision with root package name */
    public final H0 f21565e;

    /* renamed from: f, reason: collision with root package name */
    public final C0 f21566f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f21567g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f21568h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f21569i;

    /* renamed from: j, reason: collision with root package name */
    public final C5263f f21570j;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f21571k;

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f21572l;
    public final C5263f m;
    public final C5263f n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f21573o;

    /* renamed from: p, reason: collision with root package name */
    public final N1.b f21574p = new N1.b();

    /* renamed from: q, reason: collision with root package name */
    public Object f21575q;

    public C1315n(ArrayList arrayList, H0 h02, H0 h03, C0 c0, Object obj, ArrayList arrayList2, ArrayList arrayList3, C5263f c5263f, ArrayList arrayList4, ArrayList arrayList5, C5263f c5263f2, C5263f c5263f3, boolean z5) {
        this.f21563c = arrayList;
        this.f21564d = h02;
        this.f21565e = h03;
        this.f21566f = c0;
        this.f21567g = obj;
        this.f21568h = arrayList2;
        this.f21569i = arrayList3;
        this.f21570j = c5263f;
        this.f21571k = arrayList4;
        this.f21572l = arrayList5;
        this.m = c5263f2;
        this.n = c5263f3;
        this.f21573o = z5;
    }

    public static void h(View view, ArrayList arrayList) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int i10 = R1.X.f13121a;
        if (viewGroup.isTransitionGroup()) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if (childAt.getVisibility() == 0) {
                h(childAt, arrayList);
            }
        }
    }

    @Override // androidx.fragment.app.G0
    public final boolean b() {
        Object obj;
        C0 c0 = this.f21566f;
        if (!c0.l()) {
            return false;
        }
        ArrayList<C1316o> arrayList = this.f21563c;
        if (!arrayList.isEmpty()) {
            for (C1316o c1316o : arrayList) {
                if (Build.VERSION.SDK_INT < 34 || (obj = c1316o.f21583b) == null || !c0.m(obj)) {
                    return false;
                }
            }
        }
        Object obj2 = this.f21567g;
        return obj2 == null || c0.m(obj2);
    }

    @Override // androidx.fragment.app.G0
    public final void c(ViewGroup container) {
        Intrinsics.d(container, "container");
        this.f21574p.a();
    }

    @Override // androidx.fragment.app.G0
    public final void d(ViewGroup container) {
        int collectionSizeOrDefault;
        Intrinsics.d(container, "container");
        boolean isLaidOut = container.isLaidOut();
        ArrayList<C1316o> arrayList = this.f21563c;
        if (!isLaidOut) {
            for (C1316o c1316o : arrayList) {
                H0 h02 = c1316o.f21510a;
                if (k0.L(2)) {
                    container.toString();
                    Objects.toString(h02);
                }
                c1316o.f21510a.c(this);
            }
            return;
        }
        Object obj = this.f21575q;
        C0 c0 = this.f21566f;
        H0 h03 = this.f21565e;
        H0 h04 = this.f21564d;
        if (obj != null) {
            Intrinsics.checkNotNull(obj);
            c0.c(obj);
            if (k0.L(2)) {
                Objects.toString(h04);
                Objects.toString(h03);
                return;
            }
            return;
        }
        Pair i10 = i(container, h03, h04);
        ArrayList arrayList2 = (ArrayList) i10.f50799a;
        Object obj2 = i10.f50800b;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
        ArrayList arrayList3 = new ArrayList(collectionSizeOrDefault);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList3.add(((C1316o) it.next()).f21510a);
        }
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            H0 h05 = (H0) it2.next();
            c0.u(h05.f21437c, obj2, this.f21574p, new RunnableC1312k(h05, this, 1));
        }
        k(arrayList2, container, new C1313l(this, container, obj2));
        if (k0.L(2)) {
            Objects.toString(h04);
            Objects.toString(h03);
        }
    }

    @Override // androidx.fragment.app.G0
    public final void e(C3080a c3080a, ViewGroup container) {
        Intrinsics.d(container, "container");
        Object obj = this.f21575q;
        if (obj != null) {
            this.f21566f.r(obj, c3080a.f43061c);
        }
    }

    @Override // androidx.fragment.app.G0
    public final void f(ViewGroup container) {
        int collectionSizeOrDefault;
        Object obj;
        Intrinsics.d(container, "container");
        boolean isLaidOut = container.isLaidOut();
        ArrayList arrayList = this.f21563c;
        if (!isLaidOut) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                H0 h02 = ((C1316o) it.next()).f21510a;
                if (k0.L(2)) {
                    container.toString();
                    Objects.toString(h02);
                }
            }
            return;
        }
        boolean j10 = j();
        H0 h03 = this.f21565e;
        H0 h04 = this.f21564d;
        if (j10 && (obj = this.f21567g) != null && !b()) {
            Objects.toString(obj);
            Objects.toString(h04);
            Objects.toString(h03);
        }
        if (b() && j()) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Pair i10 = i(container, h03, h04);
            ArrayList arrayList2 = (ArrayList) i10.f50799a;
            Object obj2 = i10.f50800b;
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
            ArrayList arrayList3 = new ArrayList(collectionSizeOrDefault);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((C1316o) it2.next()).f21510a);
            }
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                H0 h05 = (H0) it3.next();
                Ye.p pVar = new Ye.p(2, objectRef);
                I i11 = h05.f21437c;
                this.f21566f.v(obj2, this.f21574p, pVar, new RunnableC1312k(h05, this, 0));
            }
            k(arrayList2, container, new C1314m(this, container, obj2, objectRef));
        }
    }

    public final Pair i(ViewGroup viewGroup, H0 h02, H0 h03) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Object obj;
        C0 c0;
        ArrayList arrayList3;
        View view = new View(viewGroup.getContext());
        Rect rect = new Rect();
        ArrayList arrayList4 = this.f21563c;
        Iterator it = arrayList4.iterator();
        View view2 = null;
        boolean z5 = false;
        while (true) {
            boolean hasNext = it.hasNext();
            arrayList = this.f21569i;
            arrayList2 = this.f21568h;
            obj = this.f21567g;
            c0 = this.f21566f;
            if (!hasNext) {
                break;
            }
            if (!((C1316o) it.next()).g() || h03 == null || h02 == null || this.f21570j.isEmpty() || obj == null) {
                arrayList3 = arrayList4;
            } else {
                I inFragment = h02.f21437c;
                I outFragment = h03.f21437c;
                A0 a02 = v0.f21635a;
                arrayList3 = arrayList4;
                Intrinsics.d(inFragment, "inFragment");
                Intrinsics.d(outFragment, "outFragment");
                if (this.f21573o) {
                    outFragment.getEnterTransitionCallback();
                } else {
                    inFragment.getEnterTransitionCallback();
                }
                ViewTreeObserverOnPreDrawListenerC0781z.a(viewGroup, new Ch.b(h02, h03, this, 14));
                C5263f c5263f = this.m;
                arrayList2.addAll(c5263f.values());
                ArrayList arrayList5 = this.f21572l;
                if (!arrayList5.isEmpty()) {
                    Object obj2 = arrayList5.get(0);
                    Intrinsics.c(obj2, "exitingNames[0]");
                    View view3 = (View) c5263f.get((String) obj2);
                    c0.s(view3, obj);
                    view2 = view3;
                }
                C5263f c5263f2 = this.n;
                arrayList.addAll(c5263f2.values());
                ArrayList arrayList6 = this.f21571k;
                if (!arrayList6.isEmpty()) {
                    Object obj3 = arrayList6.get(0);
                    Intrinsics.c(obj3, "enteringNames[0]");
                    View view4 = (View) c5263f2.get((String) obj3);
                    if (view4 != null) {
                        ViewTreeObserverOnPreDrawListenerC0781z.a(viewGroup, new T2.p(c0, view4, rect));
                        z5 = true;
                    }
                }
                c0.w(obj, view, arrayList2);
                Object obj4 = this.f21567g;
                c0.q(obj4, null, null, obj4, arrayList);
            }
            arrayList4 = arrayList3;
        }
        ArrayList arrayList7 = arrayList4;
        ArrayList arrayList8 = arrayList;
        ArrayList arrayList9 = new ArrayList();
        Iterator it2 = arrayList7.iterator();
        Object obj5 = null;
        Object obj6 = null;
        while (it2.hasNext()) {
            C1316o c1316o = (C1316o) it2.next();
            ArrayList arrayList10 = arrayList8;
            H0 h04 = c1316o.f21510a;
            Iterator it3 = it2;
            Object h6 = c0.h(c1316o.f21583b);
            if (h6 != null) {
                boolean z6 = z5;
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = arrayList2;
                I i10 = h04.f21437c;
                Object obj7 = obj;
                View view5 = i10.mView;
                Object obj8 = obj6;
                Intrinsics.c(view5, "operation.fragment.mView");
                h(view5, arrayList11);
                if (obj7 != null && (h04 == h03 || h04 == h02)) {
                    if (h04 == h03) {
                        arrayList11.removeAll(CollectionsKt.K0(arrayList12));
                    } else {
                        arrayList11.removeAll(CollectionsKt.K0(arrayList10));
                    }
                }
                if (arrayList11.isEmpty()) {
                    c0.a(view, h6);
                } else {
                    c0.b(h6, arrayList11);
                    c0.q(h6, h6, arrayList11, null, null);
                    if (h04.f21435a == 3) {
                        h04.f21443i = false;
                        ArrayList arrayList13 = new ArrayList(arrayList11);
                        arrayList13.remove(i10.mView);
                        c0.p(h6, i10.mView, arrayList13);
                        ViewTreeObserverOnPreDrawListenerC0781z.a(viewGroup, new Ye.p(3, arrayList11));
                    }
                }
                if (h04.f21435a == 2) {
                    arrayList9.addAll(arrayList11);
                    if (z6) {
                        c0.t(h6, rect);
                    }
                    if (k0.L(2)) {
                        h6.toString();
                        Iterator it4 = arrayList11.iterator();
                        while (it4.hasNext()) {
                            Object transitioningViews = it4.next();
                            Intrinsics.c(transitioningViews, "transitioningViews");
                            ((View) transitioningViews).toString();
                        }
                    }
                } else {
                    c0.s(view2, h6);
                    if (k0.L(2)) {
                        h6.toString();
                        Iterator it5 = arrayList11.iterator();
                        while (it5.hasNext()) {
                            Object transitioningViews2 = it5.next();
                            Intrinsics.c(transitioningViews2, "transitioningViews");
                            ((View) transitioningViews2).toString();
                        }
                    }
                }
                if (c1316o.f21584c) {
                    obj5 = c0.o(obj5, h6);
                    arrayList8 = arrayList10;
                    it2 = it3;
                    z5 = z6;
                    arrayList2 = arrayList12;
                    obj = obj7;
                    obj6 = obj8;
                } else {
                    obj6 = c0.o(obj8, h6);
                    arrayList8 = arrayList10;
                    it2 = it3;
                    z5 = z6;
                    arrayList2 = arrayList12;
                    obj = obj7;
                }
            } else {
                arrayList8 = arrayList10;
                it2 = it3;
            }
        }
        Object n = c0.n(obj5, obj6, obj);
        if (k0.L(2)) {
            Objects.toString(n);
        }
        return new Pair(arrayList9, n);
    }

    public final boolean j() {
        ArrayList arrayList = this.f21563c;
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((C1316o) it.next()).f21510a.f21437c.mTransitioning) {
                return false;
            }
        }
        return true;
    }

    public final void k(ArrayList arrayList, ViewGroup viewGroup, Function0 function0) {
        v0.b(4, arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f21569i;
        int size = arrayList3.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view = (View) arrayList3.get(i10);
            WeakHashMap weakHashMap = R1.W.f13115a;
            arrayList2.add(view.getTransitionName());
            view.setTransitionName(null);
        }
        boolean L10 = k0.L(2);
        ArrayList arrayList4 = this.f21568h;
        if (L10) {
            Iterator it = arrayList4.iterator();
            while (it.hasNext()) {
                Object sharedElementFirstOutViews = it.next();
                Intrinsics.c(sharedElementFirstOutViews, "sharedElementFirstOutViews");
                View view2 = (View) sharedElementFirstOutViews;
                view2.toString();
                WeakHashMap weakHashMap2 = R1.W.f13115a;
                view2.getTransitionName();
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Object sharedElementLastInViews = it2.next();
                Intrinsics.c(sharedElementLastInViews, "sharedElementLastInViews");
                View view3 = (View) sharedElementLastInViews;
                view3.toString();
                WeakHashMap weakHashMap3 = R1.W.f13115a;
                view3.getTransitionName();
            }
        }
        function0.invoke();
        int size2 = arrayList3.size();
        ArrayList arrayList5 = new ArrayList();
        for (int i11 = 0; i11 < size2; i11++) {
            View view4 = (View) arrayList4.get(i11);
            WeakHashMap weakHashMap4 = R1.W.f13115a;
            String transitionName = view4.getTransitionName();
            arrayList5.add(transitionName);
            if (transitionName != null) {
                view4.setTransitionName(null);
                String str = (String) this.f21570j.get(transitionName);
                int i12 = 0;
                while (true) {
                    if (i12 >= size2) {
                        break;
                    }
                    if (str.equals(arrayList2.get(i12))) {
                        ((View) arrayList3.get(i12)).setTransitionName(transitionName);
                        break;
                    }
                    i12++;
                }
            }
        }
        ViewTreeObserverOnPreDrawListenerC0781z.a(viewGroup, new B0(size2, arrayList3, arrayList2, arrayList4, arrayList5));
        v0.b(0, arrayList);
        this.f21566f.x(this.f21567g, arrayList4, arrayList3);
    }
}
