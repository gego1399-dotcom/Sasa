package androidx.fragment.app;

import E1.C0270j;
import R1.InterfaceC0769m;
import Rj.InterfaceC0848d;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.EnumC1343q;
import androidx.lifecycle.InterfaceC1349x;
import com.talabat.R;
import e.C3077C;
import e.InterfaceC3078D;
import i.AbstractC3621h;
import i.C3620g;
import i.InterfaceC3622i;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import m2.AbstractC4195c;
import m2.C4193a;
import m2.C4194b;
import t2.C4843a;

/* loaded from: classes.dex */
public abstract class k0 {

    /* renamed from: A, reason: collision with root package name */
    public I f21515A;

    /* renamed from: D, reason: collision with root package name */
    public C3620g f21518D;

    /* renamed from: E, reason: collision with root package name */
    public C3620g f21519E;

    /* renamed from: F, reason: collision with root package name */
    public C3620g f21520F;

    /* renamed from: H, reason: collision with root package name */
    public boolean f21522H;

    /* renamed from: I, reason: collision with root package name */
    public boolean f21523I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f21524J;

    /* renamed from: K, reason: collision with root package name */
    public boolean f21525K;

    /* renamed from: L, reason: collision with root package name */
    public boolean f21526L;

    /* renamed from: M, reason: collision with root package name */
    public ArrayList f21527M;

    /* renamed from: N, reason: collision with root package name */
    public ArrayList f21528N;

    /* renamed from: O, reason: collision with root package name */
    public ArrayList f21529O;

    /* renamed from: P, reason: collision with root package name */
    public n0 f21530P;

    /* renamed from: b, reason: collision with root package name */
    public boolean f21533b;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f21536e;

    /* renamed from: g, reason: collision with root package name */
    public C3077C f21538g;

    /* renamed from: r, reason: collision with root package name */
    public final X f21547r;

    /* renamed from: s, reason: collision with root package name */
    public final X f21548s;

    /* renamed from: t, reason: collision with root package name */
    public final X f21549t;
    public final X u;

    /* renamed from: x, reason: collision with root package name */
    public T f21552x;

    /* renamed from: y, reason: collision with root package name */
    public Q f21553y;

    /* renamed from: z, reason: collision with root package name */
    public I f21554z;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f21532a = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final s0 f21534c = new s0();

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f21535d = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final V f21537f = new V(this);

    /* renamed from: h, reason: collision with root package name */
    public C1292a f21539h = null;

    /* renamed from: i, reason: collision with root package name */
    public boolean f21540i = false;

    /* renamed from: j, reason: collision with root package name */
    public final Z f21541j = new Z(this);

    /* renamed from: k, reason: collision with root package name */
    public final AtomicInteger f21542k = new AtomicInteger();

    /* renamed from: l, reason: collision with root package name */
    public final Map f21543l = Collections.synchronizedMap(new HashMap());
    public final Map m = Collections.synchronizedMap(new HashMap());
    public final Map n = Collections.synchronizedMap(new HashMap());

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f21544o = new ArrayList();

    /* renamed from: p, reason: collision with root package name */
    public final Rh.J f21545p = new Rh.J(this);

    /* renamed from: q, reason: collision with root package name */
    public final CopyOnWriteArrayList f21546q = new CopyOnWriteArrayList();

    /* renamed from: v, reason: collision with root package name */
    public final C1293a0 f21550v = new C1293a0(this);

    /* renamed from: w, reason: collision with root package name */
    public int f21551w = -1;

    /* renamed from: B, reason: collision with root package name */
    public final C1295b0 f21516B = new C1295b0(this);

    /* renamed from: C, reason: collision with root package name */
    public final io.sentry.util.g f21517C = new io.sentry.util.g(8);

    /* renamed from: G, reason: collision with root package name */
    public ArrayDeque f21521G = new ArrayDeque();

    /* renamed from: Q, reason: collision with root package name */
    public final RunnableC1325y f21531Q = new RunnableC1325y(1, this);

    /* JADX WARN: Type inference failed for: r0v17, types: [androidx.fragment.app.X] */
    /* JADX WARN: Type inference failed for: r0v18, types: [androidx.fragment.app.X] */
    /* JADX WARN: Type inference failed for: r0v19, types: [androidx.fragment.app.X] */
    /* JADX WARN: Type inference failed for: r0v20, types: [androidx.fragment.app.X] */
    public k0() {
        final int i10 = 0;
        this.f21547r = new Q1.a(this) { // from class: androidx.fragment.app.X

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k0 f21471b;

            {
                this.f21471b = this;
            }

            @Override // Q1.a
            public final void accept(Object obj) {
                switch (i10) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        k0 k0Var = this.f21471b;
                        if (k0Var.N()) {
                            k0Var.i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        k0 k0Var2 = this.f21471b;
                        if (k0Var2.N() && num.intValue() == 80) {
                            k0Var2.m(false);
                            break;
                        }
                        break;
                    case 2:
                        C0270j c0270j = (C0270j) obj;
                        k0 k0Var3 = this.f21471b;
                        if (k0Var3.N()) {
                            k0Var3.n(c0270j.a(), false);
                            break;
                        }
                        break;
                    default:
                        E1.b0 b0Var = (E1.b0) obj;
                        k0 k0Var4 = this.f21471b;
                        if (k0Var4.N()) {
                            k0Var4.s(b0Var.a(), false);
                            break;
                        }
                        break;
                }
            }
        };
        final int i11 = 1;
        this.f21548s = new Q1.a(this) { // from class: androidx.fragment.app.X

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k0 f21471b;

            {
                this.f21471b = this;
            }

            @Override // Q1.a
            public final void accept(Object obj) {
                switch (i11) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        k0 k0Var = this.f21471b;
                        if (k0Var.N()) {
                            k0Var.i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        k0 k0Var2 = this.f21471b;
                        if (k0Var2.N() && num.intValue() == 80) {
                            k0Var2.m(false);
                            break;
                        }
                        break;
                    case 2:
                        C0270j c0270j = (C0270j) obj;
                        k0 k0Var3 = this.f21471b;
                        if (k0Var3.N()) {
                            k0Var3.n(c0270j.a(), false);
                            break;
                        }
                        break;
                    default:
                        E1.b0 b0Var = (E1.b0) obj;
                        k0 k0Var4 = this.f21471b;
                        if (k0Var4.N()) {
                            k0Var4.s(b0Var.a(), false);
                            break;
                        }
                        break;
                }
            }
        };
        final int i12 = 2;
        this.f21549t = new Q1.a(this) { // from class: androidx.fragment.app.X

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k0 f21471b;

            {
                this.f21471b = this;
            }

            @Override // Q1.a
            public final void accept(Object obj) {
                switch (i12) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        k0 k0Var = this.f21471b;
                        if (k0Var.N()) {
                            k0Var.i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        k0 k0Var2 = this.f21471b;
                        if (k0Var2.N() && num.intValue() == 80) {
                            k0Var2.m(false);
                            break;
                        }
                        break;
                    case 2:
                        C0270j c0270j = (C0270j) obj;
                        k0 k0Var3 = this.f21471b;
                        if (k0Var3.N()) {
                            k0Var3.n(c0270j.a(), false);
                            break;
                        }
                        break;
                    default:
                        E1.b0 b0Var = (E1.b0) obj;
                        k0 k0Var4 = this.f21471b;
                        if (k0Var4.N()) {
                            k0Var4.s(b0Var.a(), false);
                            break;
                        }
                        break;
                }
            }
        };
        final int i13 = 3;
        this.u = new Q1.a(this) { // from class: androidx.fragment.app.X

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k0 f21471b;

            {
                this.f21471b = this;
            }

            @Override // Q1.a
            public final void accept(Object obj) {
                switch (i13) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        k0 k0Var = this.f21471b;
                        if (k0Var.N()) {
                            k0Var.i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        k0 k0Var2 = this.f21471b;
                        if (k0Var2.N() && num.intValue() == 80) {
                            k0Var2.m(false);
                            break;
                        }
                        break;
                    case 2:
                        C0270j c0270j = (C0270j) obj;
                        k0 k0Var3 = this.f21471b;
                        if (k0Var3.N()) {
                            k0Var3.n(c0270j.a(), false);
                            break;
                        }
                        break;
                    default:
                        E1.b0 b0Var = (E1.b0) obj;
                        k0 k0Var4 = this.f21471b;
                        if (k0Var4.N()) {
                            k0Var4.s(b0Var.a(), false);
                            break;
                        }
                        break;
                }
            }
        };
    }

    public static HashSet F(C1292a c1292a) {
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < c1292a.f21620c.size(); i10++) {
            I i11 = ((t0) c1292a.f21620c.get(i10)).f21608b;
            if (i11 != null && c1292a.f21626i) {
                hashSet.add(i11);
            }
        }
        return hashSet;
    }

    public static boolean L(int i10) {
        return Log.isLoggable("FragmentManager", i10);
    }

    public static boolean M(I i10) {
        if (i10.mHasMenu && i10.mMenuVisible) {
            return true;
        }
        Iterator it = i10.mChildFragmentManager.f21534c.e().iterator();
        boolean z5 = false;
        while (it.hasNext()) {
            I i11 = (I) it.next();
            if (i11 != null) {
                z5 = M(i11);
            }
            if (z5) {
                return true;
            }
        }
        return false;
    }

    public static boolean O(I i10) {
        if (i10 == null) {
            return true;
        }
        k0 k0Var = i10.mFragmentManager;
        return i10.equals(k0Var.f21515A) && O(k0Var.f21554z);
    }

    public final void A(C1292a c1292a, boolean z5) {
        if (z5 && (this.f21552x == null || this.f21525K)) {
            return;
        }
        y(z5);
        C1292a c1292a2 = this.f21539h;
        if (c1292a2 != null) {
            c1292a2.u = false;
            c1292a2.g();
            if (L(3)) {
                Objects.toString(this.f21539h);
                Objects.toString(c1292a);
            }
            this.f21539h.i(false, false);
            this.f21539h.a(this.f21527M, this.f21528N);
            Iterator it = this.f21539h.f21620c.iterator();
            while (it.hasNext()) {
                I i10 = ((t0) it.next()).f21608b;
                if (i10 != null) {
                    i10.mTransitioning = false;
                }
            }
            this.f21539h = null;
        }
        c1292a.a(this.f21527M, this.f21528N);
        this.f21533b = true;
        try {
            V(this.f21527M, this.f21528N);
            d();
            h0();
            boolean z6 = this.f21526L;
            s0 s0Var = this.f21534c;
            if (z6) {
                this.f21526L = false;
                Iterator it2 = s0Var.d().iterator();
                while (it2.hasNext()) {
                    r0 r0Var = (r0) it2.next();
                    I i11 = r0Var.f21598c;
                    if (i11.mDeferStart) {
                        if (this.f21533b) {
                            this.f21526L = true;
                        } else {
                            i11.mDeferStart = false;
                            r0Var.i();
                        }
                    }
                }
            }
            s0Var.f21603b.values().removeAll(Collections.singleton(null));
        } catch (Throwable th2) {
            d();
            throw th2;
        }
    }

    public final void B(ArrayList arrayList, ArrayList arrayList2, int i10, int i11) {
        int i12;
        boolean z5;
        int i13;
        boolean z6;
        int i14;
        int i15;
        boolean z10;
        int i16;
        int i17;
        int i18 = i10;
        boolean z11 = ((C1292a) arrayList.get(i18)).f21633r;
        ArrayList arrayList3 = this.f21529O;
        if (arrayList3 == null) {
            this.f21529O = new ArrayList();
        } else {
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.f21529O;
        s0 s0Var = this.f21534c;
        arrayList4.addAll(s0Var.f());
        I i19 = this.f21515A;
        int i20 = i18;
        boolean z12 = false;
        while (true) {
            int i21 = 1;
            if (i20 >= i11) {
                boolean z13 = z11;
                boolean z14 = z12;
                this.f21529O.clear();
                if (!z13 && this.f21551w >= 1) {
                    for (int i22 = i18; i22 < i11; i22++) {
                        Iterator it = ((C1292a) arrayList.get(i22)).f21620c.iterator();
                        while (it.hasNext()) {
                            I i23 = ((t0) it.next()).f21608b;
                            if (i23 != null && i23.mFragmentManager != null) {
                                s0Var.g(g(i23));
                            }
                        }
                    }
                }
                int i24 = i18;
                while (i24 < i11) {
                    C1292a c1292a = (C1292a) arrayList.get(i24);
                    if (((Boolean) arrayList2.get(i24)).booleanValue()) {
                        c1292a.f(-1);
                        k0 k0Var = c1292a.f21475t;
                        ArrayList arrayList5 = c1292a.f21620c;
                        boolean z15 = true;
                        for (int size = arrayList5.size() - 1; size >= 0; size--) {
                            t0 t0Var = (t0) arrayList5.get(size);
                            I i25 = t0Var.f21608b;
                            if (i25 != null) {
                                i25.mBeingSaved = false;
                                i25.setPopDirection(z15);
                                int i26 = c1292a.f21625h;
                                int i27 = 8194;
                                int i28 = 4097;
                                if (i26 != 4097) {
                                    if (i26 != 8194) {
                                        i27 = 4100;
                                        if (i26 != 8197) {
                                            i28 = 4099;
                                            if (i26 != 4099) {
                                                i27 = i26 != 4100 ? 0 : 8197;
                                            }
                                        }
                                    }
                                    i27 = i28;
                                }
                                i25.setNextTransition(i27);
                                i25.setSharedElementNames(c1292a.f21632q, c1292a.f21631p);
                            }
                            switch (t0Var.f21607a) {
                                case 1:
                                    i25.setAnimations(t0Var.f21610d, t0Var.f21611e, t0Var.f21612f, t0Var.f21613g);
                                    z15 = true;
                                    k0Var.Z(i25, true);
                                    k0Var.U(i25);
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + t0Var.f21607a);
                                case 3:
                                    i25.setAnimations(t0Var.f21610d, t0Var.f21611e, t0Var.f21612f, t0Var.f21613g);
                                    k0Var.a(i25);
                                    z15 = true;
                                case 4:
                                    i25.setAnimations(t0Var.f21610d, t0Var.f21611e, t0Var.f21612f, t0Var.f21613g);
                                    k0Var.getClass();
                                    if (L(2)) {
                                        Objects.toString(i25);
                                    }
                                    if (i25.mHidden) {
                                        i25.mHidden = false;
                                        i25.mHiddenChanged = !i25.mHiddenChanged;
                                    }
                                    z15 = true;
                                case 5:
                                    i25.setAnimations(t0Var.f21610d, t0Var.f21611e, t0Var.f21612f, t0Var.f21613g);
                                    k0Var.Z(i25, true);
                                    if (L(2)) {
                                        Objects.toString(i25);
                                    }
                                    if (!i25.mHidden) {
                                        i25.mHidden = true;
                                        i25.mHiddenChanged = !i25.mHiddenChanged;
                                        k0Var.e0(i25);
                                    }
                                    z15 = true;
                                case 6:
                                    i25.setAnimations(t0Var.f21610d, t0Var.f21611e, t0Var.f21612f, t0Var.f21613g);
                                    k0Var.c(i25);
                                    z15 = true;
                                case 7:
                                    i25.setAnimations(t0Var.f21610d, t0Var.f21611e, t0Var.f21612f, t0Var.f21613g);
                                    k0Var.Z(i25, true);
                                    k0Var.h(i25);
                                    z15 = true;
                                case 8:
                                    k0Var.d0(null);
                                    z15 = true;
                                case 9:
                                    k0Var.d0(i25);
                                    z15 = true;
                                case 10:
                                    k0Var.c0(i25, t0Var.f21614h);
                                    z15 = true;
                            }
                        }
                    } else {
                        c1292a.f(1);
                        k0 k0Var2 = c1292a.f21475t;
                        ArrayList arrayList6 = c1292a.f21620c;
                        int size2 = arrayList6.size();
                        int i29 = 0;
                        while (i29 < size2) {
                            t0 t0Var2 = (t0) arrayList6.get(i29);
                            I i30 = t0Var2.f21608b;
                            if (i30 != null) {
                                i30.mBeingSaved = false;
                                i30.setPopDirection(false);
                                i30.setNextTransition(c1292a.f21625h);
                                i30.setSharedElementNames(c1292a.f21631p, c1292a.f21632q);
                            }
                            switch (t0Var2.f21607a) {
                                case 1:
                                    i12 = i24;
                                    i30.setAnimations(t0Var2.f21610d, t0Var2.f21611e, t0Var2.f21612f, t0Var2.f21613g);
                                    k0Var2.Z(i30, false);
                                    k0Var2.a(i30);
                                    i29++;
                                    i24 = i12;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + t0Var2.f21607a);
                                case 3:
                                    i12 = i24;
                                    i30.setAnimations(t0Var2.f21610d, t0Var2.f21611e, t0Var2.f21612f, t0Var2.f21613g);
                                    k0Var2.U(i30);
                                    i29++;
                                    i24 = i12;
                                case 4:
                                    i12 = i24;
                                    i30.setAnimations(t0Var2.f21610d, t0Var2.f21611e, t0Var2.f21612f, t0Var2.f21613g);
                                    k0Var2.getClass();
                                    if (L(2)) {
                                        Objects.toString(i30);
                                    }
                                    if (!i30.mHidden) {
                                        i30.mHidden = true;
                                        i30.mHiddenChanged = !i30.mHiddenChanged;
                                        k0Var2.e0(i30);
                                    }
                                    i29++;
                                    i24 = i12;
                                case 5:
                                    i12 = i24;
                                    i30.setAnimations(t0Var2.f21610d, t0Var2.f21611e, t0Var2.f21612f, t0Var2.f21613g);
                                    k0Var2.Z(i30, false);
                                    if (L(2)) {
                                        Objects.toString(i30);
                                    }
                                    if (i30.mHidden) {
                                        i30.mHidden = false;
                                        i30.mHiddenChanged = !i30.mHiddenChanged;
                                    }
                                    i29++;
                                    i24 = i12;
                                case 6:
                                    i12 = i24;
                                    i30.setAnimations(t0Var2.f21610d, t0Var2.f21611e, t0Var2.f21612f, t0Var2.f21613g);
                                    k0Var2.h(i30);
                                    i29++;
                                    i24 = i12;
                                case 7:
                                    i12 = i24;
                                    i30.setAnimations(t0Var2.f21610d, t0Var2.f21611e, t0Var2.f21612f, t0Var2.f21613g);
                                    k0Var2.Z(i30, false);
                                    k0Var2.c(i30);
                                    i29++;
                                    i24 = i12;
                                case 8:
                                    k0Var2.d0(i30);
                                    i12 = i24;
                                    i29++;
                                    i24 = i12;
                                case 9:
                                    k0Var2.d0(null);
                                    i12 = i24;
                                    i29++;
                                    i24 = i12;
                                case 10:
                                    k0Var2.c0(i30, t0Var2.f21615i);
                                    i12 = i24;
                                    i29++;
                                    i24 = i12;
                            }
                        }
                    }
                    i24++;
                }
                boolean booleanValue = ((Boolean) arrayList2.get(i11 - 1)).booleanValue();
                ArrayList arrayList7 = this.f21544o;
                if (z14 && !arrayList7.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        linkedHashSet.addAll(F((C1292a) it2.next()));
                    }
                    if (this.f21539h == null) {
                        Iterator it3 = arrayList7.iterator();
                        while (it3.hasNext()) {
                            if (it3.next() != null) {
                                throw new ClassCastException();
                            }
                            Iterator it4 = linkedHashSet.iterator();
                            if (it4.hasNext()) {
                                throw null;
                            }
                        }
                        Iterator it5 = arrayList7.iterator();
                        while (it5.hasNext()) {
                            if (it5.next() != null) {
                                throw new ClassCastException();
                            }
                            Iterator it6 = linkedHashSet.iterator();
                            if (it6.hasNext()) {
                                throw null;
                            }
                        }
                    }
                }
                for (int i31 = i18; i31 < i11; i31++) {
                    C1292a c1292a2 = (C1292a) arrayList.get(i31);
                    if (booleanValue) {
                        for (int size3 = c1292a2.f21620c.size() - 1; size3 >= 0; size3--) {
                            I i32 = ((t0) c1292a2.f21620c.get(size3)).f21608b;
                            if (i32 != null) {
                                g(i32).i();
                            }
                        }
                    } else {
                        Iterator it7 = c1292a2.f21620c.iterator();
                        while (it7.hasNext()) {
                            I i33 = ((t0) it7.next()).f21608b;
                            if (i33 != null) {
                                g(i33).i();
                            }
                        }
                    }
                }
                P(this.f21551w, true);
                Iterator it8 = f(arrayList, i18, i11).iterator();
                while (it8.hasNext()) {
                    C1317p c1317p = (C1317p) it8.next();
                    c1317p.f21590e = booleanValue;
                    c1317p.l();
                    c1317p.e();
                }
                while (i18 < i11) {
                    C1292a c1292a3 = (C1292a) arrayList.get(i18);
                    if (((Boolean) arrayList2.get(i18)).booleanValue() && c1292a3.f21476v >= 0) {
                        c1292a3.f21476v = -1;
                    }
                    if (c1292a3.f21634s != null) {
                        for (int i34 = 0; i34 < c1292a3.f21634s.size(); i34++) {
                            ((Runnable) c1292a3.f21634s.get(i34)).run();
                        }
                        c1292a3.f21634s = null;
                    }
                    i18++;
                }
                if (!z14 || arrayList7.size() <= 0) {
                    return;
                }
                A.B.u(arrayList7.get(0));
                throw null;
            }
            C1292a c1292a4 = (C1292a) arrayList.get(i20);
            if (((Boolean) arrayList2.get(i20)).booleanValue()) {
                z5 = z11;
                i13 = i20;
                z6 = z12;
                int i35 = 1;
                ArrayList arrayList8 = this.f21529O;
                ArrayList arrayList9 = c1292a4.f21620c;
                int size4 = arrayList9.size() - 1;
                while (size4 >= 0) {
                    t0 t0Var3 = (t0) arrayList9.get(size4);
                    int i36 = t0Var3.f21607a;
                    if (i36 != i35) {
                        if (i36 != 3) {
                            switch (i36) {
                                case 8:
                                    i19 = null;
                                    break;
                                case 9:
                                    i19 = t0Var3.f21608b;
                                    break;
                                case 10:
                                    t0Var3.f21615i = t0Var3.f21614h;
                                    break;
                            }
                            size4--;
                            i35 = 1;
                        }
                        arrayList8.add(t0Var3.f21608b);
                        size4--;
                        i35 = 1;
                    }
                    arrayList8.remove(t0Var3.f21608b);
                    size4--;
                    i35 = 1;
                }
            } else {
                ArrayList arrayList10 = this.f21529O;
                ArrayList arrayList11 = c1292a4.f21620c;
                int i37 = 0;
                while (i37 < arrayList11.size()) {
                    t0 t0Var4 = (t0) arrayList11.get(i37);
                    boolean z16 = z11;
                    int i38 = t0Var4.f21607a;
                    if (i38 != i21) {
                        if (i38 != 2) {
                            if (i38 == 3 || i38 == 6) {
                                i14 = i20;
                                arrayList10.remove(t0Var4.f21608b);
                                I i39 = t0Var4.f21608b;
                                if (i39 == i19) {
                                    arrayList11.add(i37, new t0(i39, 9));
                                    i37++;
                                    z10 = z12;
                                    i19 = null;
                                    i15 = 1;
                                }
                            } else if (i38 == 7) {
                                i14 = i20;
                                i15 = 1;
                            } else if (i38 != 8) {
                                i14 = i20;
                            } else {
                                i14 = i20;
                                arrayList11.add(i37, new t0(i19, 9, 0));
                                t0Var4.f21609c = true;
                                i37++;
                                i19 = t0Var4.f21608b;
                            }
                            z10 = z12;
                            i15 = 1;
                        } else {
                            i14 = i20;
                            I i40 = t0Var4.f21608b;
                            int i41 = i40.mContainerId;
                            int size5 = arrayList10.size() - 1;
                            boolean z17 = false;
                            while (size5 >= 0) {
                                boolean z18 = z12;
                                I i42 = (I) arrayList10.get(size5);
                                int i43 = size5;
                                if (i42.mContainerId != i41) {
                                    i16 = i41;
                                } else if (i42 == i40) {
                                    i16 = i41;
                                    z17 = true;
                                } else {
                                    if (i42 == i19) {
                                        i16 = i41;
                                        i17 = 0;
                                        arrayList11.add(i37, new t0(i42, 9, 0));
                                        i37++;
                                        i19 = null;
                                    } else {
                                        i16 = i41;
                                        i17 = 0;
                                    }
                                    t0 t0Var5 = new t0(i42, 3, i17);
                                    t0Var5.f21610d = t0Var4.f21610d;
                                    t0Var5.f21612f = t0Var4.f21612f;
                                    t0Var5.f21611e = t0Var4.f21611e;
                                    t0Var5.f21613g = t0Var4.f21613g;
                                    arrayList11.add(i37, t0Var5);
                                    arrayList10.remove(i42);
                                    i37++;
                                    i19 = i19;
                                }
                                size5 = i43 - 1;
                                i41 = i16;
                                z12 = z18;
                            }
                            z10 = z12;
                            i15 = 1;
                            if (z17) {
                                arrayList11.remove(i37);
                                i37--;
                            } else {
                                t0Var4.f21607a = 1;
                                t0Var4.f21609c = true;
                                arrayList10.add(i40);
                            }
                        }
                        i37 += i15;
                        i21 = i15;
                        z11 = z16;
                        i20 = i14;
                        z12 = z10;
                    } else {
                        i14 = i20;
                        i15 = i21;
                    }
                    z10 = z12;
                    arrayList10.add(t0Var4.f21608b);
                    i37 += i15;
                    i21 = i15;
                    z11 = z16;
                    i20 = i14;
                    z12 = z10;
                }
                z5 = z11;
                i13 = i20;
                z6 = z12;
            }
            z12 = z6 || c1292a4.f21626i;
            i20 = i13 + 1;
            z11 = z5;
        }
    }

    public final I C(int i10) {
        s0 s0Var = this.f21534c;
        ArrayList arrayList = s0Var.f21602a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            I i11 = (I) arrayList.get(size);
            if (i11 != null && i11.mFragmentId == i10) {
                return i11;
            }
        }
        for (r0 r0Var : s0Var.f21603b.values()) {
            if (r0Var != null) {
                I i12 = r0Var.f21598c;
                if (i12.mFragmentId == i10) {
                    return i12;
                }
            }
        }
        return null;
    }

    public final I D(String str) {
        s0 s0Var = this.f21534c;
        ArrayList arrayList = s0Var.f21602a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            I i10 = (I) arrayList.get(size);
            if (i10 != null && str.equals(i10.mTag)) {
                return i10;
            }
        }
        for (r0 r0Var : s0Var.f21603b.values()) {
            if (r0Var != null) {
                I i11 = r0Var.f21598c;
                if (str.equals(i11.mTag)) {
                    return i11;
                }
            }
        }
        return null;
    }

    public final void E() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            C1317p c1317p = (C1317p) it.next();
            if (c1317p.f21591f) {
                L(2);
                c1317p.f21591f = false;
                c1317p.e();
            }
        }
    }

    public final C1292a G(int i10) {
        if (i10 != this.f21535d.size()) {
            return (C1292a) this.f21535d.get(i10);
        }
        C1292a c1292a = this.f21539h;
        if (c1292a != null) {
            return c1292a;
        }
        throw new IndexOutOfBoundsException();
    }

    public final int H() {
        return this.f21535d.size() + (this.f21539h != null ? 1 : 0);
    }

    public final ViewGroup I(I i10) {
        ViewGroup viewGroup = i10.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (i10.mContainerId <= 0 || !this.f21553y.c()) {
            return null;
        }
        View b7 = this.f21553y.b(i10.mContainerId);
        if (b7 instanceof ViewGroup) {
            return (ViewGroup) b7;
        }
        return null;
    }

    public final C1295b0 J() {
        I i10 = this.f21554z;
        return i10 != null ? i10.mFragmentManager.J() : this.f21516B;
    }

    public final io.sentry.util.g K() {
        I i10 = this.f21554z;
        return i10 != null ? i10.mFragmentManager.K() : this.f21517C;
    }

    public final boolean N() {
        I i10 = this.f21554z;
        if (i10 == null) {
            return true;
        }
        return i10.isAdded() && this.f21554z.getParentFragmentManager().N();
    }

    public final void P(int i10, boolean z5) {
        T t9;
        if (this.f21552x == null && i10 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z5 || i10 != this.f21551w) {
            this.f21551w = i10;
            s0 s0Var = this.f21534c;
            HashMap hashMap = s0Var.f21603b;
            Iterator it = s0Var.f21602a.iterator();
            while (it.hasNext()) {
                r0 r0Var = (r0) hashMap.get(((I) it.next()).mWho);
                if (r0Var != null) {
                    r0Var.i();
                }
            }
            for (r0 r0Var2 : hashMap.values()) {
                if (r0Var2 != null) {
                    r0Var2.i();
                    I i11 = r0Var2.f21598c;
                    if (i11.mRemoving && !i11.isInBackStack()) {
                        if (i11.mBeingSaved && !s0Var.f21604c.containsKey(i11.mWho)) {
                            s0Var.i(r0Var2.l(), i11.mWho);
                        }
                        s0Var.h(r0Var2);
                    }
                }
            }
            Iterator it2 = s0Var.d().iterator();
            while (it2.hasNext()) {
                r0 r0Var3 = (r0) it2.next();
                I i12 = r0Var3.f21598c;
                if (i12.mDeferStart) {
                    if (this.f21533b) {
                        this.f21526L = true;
                    } else {
                        i12.mDeferStart = false;
                        r0Var3.i();
                    }
                }
            }
            if (this.f21522H && (t9 = this.f21552x) != null && this.f21551w == 7) {
                ((M) t9).f21453e.invalidateMenu();
                this.f21522H = false;
            }
        }
    }

    public final void Q() {
        if (this.f21552x == null) {
            return;
        }
        this.f21523I = false;
        this.f21524J = false;
        this.f21530P.f21580D = false;
        for (I i10 : this.f21534c.f()) {
            if (i10 != null) {
                i10.noteStateNotSaved();
            }
        }
    }

    public final boolean R() {
        return S(-1, 0, null);
    }

    public final boolean S(int i10, int i11, String str) {
        z(false);
        y(true);
        I i12 = this.f21515A;
        if (i12 != null && i10 < 0 && str == null && i12.getChildFragmentManager().R()) {
            return true;
        }
        boolean T7 = T(this.f21527M, this.f21528N, str, i10, i11);
        if (T7) {
            this.f21533b = true;
            try {
                V(this.f21527M, this.f21528N);
            } finally {
                d();
            }
        }
        h0();
        boolean z5 = this.f21526L;
        s0 s0Var = this.f21534c;
        if (z5) {
            this.f21526L = false;
            Iterator it = s0Var.d().iterator();
            while (it.hasNext()) {
                r0 r0Var = (r0) it.next();
                I i13 = r0Var.f21598c;
                if (i13.mDeferStart) {
                    if (this.f21533b) {
                        this.f21526L = true;
                    } else {
                        i13.mDeferStart = false;
                        r0Var.i();
                    }
                }
            }
        }
        s0Var.f21603b.values().removeAll(Collections.singleton(null));
        return T7;
    }

    public final boolean T(ArrayList arrayList, ArrayList arrayList2, String str, int i10, int i11) {
        boolean z5 = (i11 & 1) != 0;
        int i12 = -1;
        if (!this.f21535d.isEmpty()) {
            if (str != null || i10 >= 0) {
                int size = this.f21535d.size() - 1;
                while (size >= 0) {
                    C1292a c1292a = (C1292a) this.f21535d.get(size);
                    if ((str != null && str.equals(c1292a.f21628k)) || (i10 >= 0 && i10 == c1292a.f21476v)) {
                        break;
                    }
                    size--;
                }
                if (size < 0) {
                    i12 = size;
                } else if (z5) {
                    i12 = size;
                    while (i12 > 0) {
                        C1292a c1292a2 = (C1292a) this.f21535d.get(i12 - 1);
                        if ((str == null || !str.equals(c1292a2.f21628k)) && (i10 < 0 || i10 != c1292a2.f21476v)) {
                            break;
                        }
                        i12--;
                    }
                } else if (size != this.f21535d.size() - 1) {
                    i12 = size + 1;
                }
            } else {
                i12 = z5 ? 0 : this.f21535d.size() - 1;
            }
        }
        if (i12 < 0) {
            return false;
        }
        for (int size2 = this.f21535d.size() - 1; size2 >= i12; size2--) {
            arrayList.add((C1292a) this.f21535d.remove(size2));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void U(I i10) {
        if (L(2)) {
            Objects.toString(i10);
        }
        boolean isInBackStack = i10.isInBackStack();
        if (i10.mDetached && isInBackStack) {
            return;
        }
        s0 s0Var = this.f21534c;
        synchronized (s0Var.f21602a) {
            s0Var.f21602a.remove(i10);
        }
        i10.mAdded = false;
        if (M(i10)) {
            this.f21522H = true;
        }
        i10.mRemoving = true;
        e0(i10);
    }

    public final void V(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            if (!((C1292a) arrayList.get(i10)).f21633r) {
                if (i11 != i10) {
                    B(arrayList, arrayList2, i11, i10);
                }
                i11 = i10 + 1;
                if (((Boolean) arrayList2.get(i10)).booleanValue()) {
                    while (i11 < size && ((Boolean) arrayList2.get(i11)).booleanValue() && !((C1292a) arrayList.get(i11)).f21633r) {
                        i11++;
                    }
                }
                B(arrayList, arrayList2, i10, i11);
                i10 = i11 - 1;
            }
            i10++;
        }
        if (i11 != size) {
            B(arrayList, arrayList2, i11, size);
        }
    }

    public final void W(Bundle bundle) {
        Rh.J j10;
        r0 r0Var;
        Bundle bundle2;
        Bundle bundle3;
        for (String str : bundle.keySet()) {
            if (str.startsWith("result_") && (bundle3 = bundle.getBundle(str)) != null) {
                bundle3.setClassLoader(this.f21552x.f21463b.getClassLoader());
                this.m.put(str.substring(7), bundle3);
            }
        }
        HashMap hashMap = new HashMap();
        for (String str2 : bundle.keySet()) {
            if (str2.startsWith("fragment_") && (bundle2 = bundle.getBundle(str2)) != null) {
                bundle2.setClassLoader(this.f21552x.f21463b.getClassLoader());
                hashMap.put(str2.substring(9), bundle2);
            }
        }
        s0 s0Var = this.f21534c;
        HashMap hashMap2 = s0Var.f21604c;
        HashMap hashMap3 = s0Var.f21603b;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        FragmentManagerState fragmentManagerState = (FragmentManagerState) bundle.getParcelable("state");
        if (fragmentManagerState == null) {
            return;
        }
        hashMap3.clear();
        Iterator it = fragmentManagerState.f21412a.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            j10 = this.f21545p;
            if (!hasNext) {
                break;
            }
            Bundle i10 = s0Var.i(null, (String) it.next());
            if (i10 != null) {
                I i11 = (I) this.f21530P.f21581y.get(((FragmentState) i10.getParcelable("state")).f21421b);
                if (i11 != null) {
                    if (L(2)) {
                        i11.toString();
                    }
                    r0Var = new r0(j10, s0Var, i11, i10);
                } else {
                    r0Var = new r0(this.f21545p, this.f21534c, this.f21552x.f21463b.getClassLoader(), J(), i10);
                }
                I i12 = r0Var.f21598c;
                i12.mSavedFragmentState = i10;
                i12.mFragmentManager = this;
                if (L(2)) {
                    i12.toString();
                }
                r0Var.j(this.f21552x.f21463b.getClassLoader());
                s0Var.g(r0Var);
                r0Var.f21600e = this.f21551w;
            }
        }
        n0 n0Var = this.f21530P;
        n0Var.getClass();
        Iterator it2 = new ArrayList(n0Var.f21581y.values()).iterator();
        while (it2.hasNext()) {
            I i13 = (I) it2.next();
            if (hashMap3.get(i13.mWho) == null) {
                if (L(2)) {
                    i13.toString();
                    Objects.toString(fragmentManagerState.f21412a);
                }
                this.f21530P.d(i13);
                i13.mFragmentManager = this;
                r0 r0Var2 = new r0(j10, s0Var, i13);
                r0Var2.f21600e = 1;
                r0Var2.i();
                i13.mRemoving = true;
                r0Var2.i();
            }
        }
        ArrayList<String> arrayList = fragmentManagerState.f21413b;
        s0Var.f21602a.clear();
        if (arrayList != null) {
            for (String str3 : arrayList) {
                I b7 = s0Var.b(str3);
                if (b7 == null) {
                    throw new IllegalStateException(A.B.m("No instantiated fragment for (", str3, ")"));
                }
                if (L(2)) {
                    b7.toString();
                }
                s0Var.a(b7);
            }
        }
        if (fragmentManagerState.f21414c != null) {
            this.f21535d = new ArrayList(fragmentManagerState.f21414c.length);
            int i14 = 0;
            while (true) {
                BackStackRecordState[] backStackRecordStateArr = fragmentManagerState.f21414c;
                if (i14 >= backStackRecordStateArr.length) {
                    break;
                }
                C1292a a2 = backStackRecordStateArr[i14].a(this);
                if (L(2)) {
                    a2.toString();
                    PrintWriter printWriter = new PrintWriter(new E0());
                    a2.j("  ", printWriter, false);
                    printWriter.close();
                }
                this.f21535d.add(a2);
                i14++;
            }
        } else {
            this.f21535d = new ArrayList();
        }
        this.f21542k.set(fragmentManagerState.f21415d);
        String str4 = fragmentManagerState.f21416e;
        if (str4 != null) {
            I b8 = s0Var.b(str4);
            this.f21515A = b8;
            r(b8);
        }
        ArrayList arrayList2 = fragmentManagerState.f21417f;
        if (arrayList2 != null) {
            for (int i15 = 0; i15 < arrayList2.size(); i15++) {
                this.f21543l.put((String) arrayList2.get(i15), (BackStackState) fragmentManagerState.f21418g.get(i15));
            }
        }
        this.f21521G = new ArrayDeque(fragmentManagerState.f21419h);
    }

    public final Bundle X() {
        BackStackRecordState[] backStackRecordStateArr;
        ArrayList arrayList;
        Bundle bundle = new Bundle();
        E();
        w();
        z(true);
        this.f21523I = true;
        this.f21530P.f21580D = true;
        s0 s0Var = this.f21534c;
        s0Var.getClass();
        HashMap hashMap = s0Var.f21603b;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        for (r0 r0Var : hashMap.values()) {
            if (r0Var != null) {
                I i10 = r0Var.f21598c;
                s0Var.i(r0Var.l(), i10.mWho);
                arrayList2.add(i10.mWho);
                if (L(2)) {
                    i10.toString();
                    Objects.toString(i10.mSavedFragmentState);
                }
            }
        }
        HashMap hashMap2 = this.f21534c.f21604c;
        if (hashMap2.isEmpty()) {
            L(2);
            return bundle;
        }
        s0 s0Var2 = this.f21534c;
        synchronized (s0Var2.f21602a) {
            try {
                backStackRecordStateArr = null;
                if (s0Var2.f21602a.isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(s0Var2.f21602a.size());
                    Iterator it = s0Var2.f21602a.iterator();
                    while (it.hasNext()) {
                        I i11 = (I) it.next();
                        arrayList.add(i11.mWho);
                        if (L(2)) {
                            i11.toString();
                        }
                    }
                }
            } finally {
            }
        }
        int size = this.f21535d.size();
        if (size > 0) {
            backStackRecordStateArr = new BackStackRecordState[size];
            for (int i12 = 0; i12 < size; i12++) {
                backStackRecordStateArr[i12] = new BackStackRecordState((C1292a) this.f21535d.get(i12));
                if (L(2)) {
                    Objects.toString(this.f21535d.get(i12));
                }
            }
        }
        FragmentManagerState fragmentManagerState = new FragmentManagerState();
        fragmentManagerState.f21412a = arrayList2;
        fragmentManagerState.f21413b = arrayList;
        fragmentManagerState.f21414c = backStackRecordStateArr;
        fragmentManagerState.f21415d = this.f21542k.get();
        I i13 = this.f21515A;
        if (i13 != null) {
            fragmentManagerState.f21416e = i13.mWho;
        }
        fragmentManagerState.f21417f.addAll(this.f21543l.keySet());
        fragmentManagerState.f21418g.addAll(this.f21543l.values());
        fragmentManagerState.f21419h = new ArrayList(this.f21521G);
        bundle.putParcelable("state", fragmentManagerState);
        for (String str : this.m.keySet()) {
            bundle.putBundle(Rh.C.p("result_", str), (Bundle) this.m.get(str));
        }
        for (String str2 : hashMap2.keySet()) {
            bundle.putBundle(Rh.C.p("fragment_", str2), (Bundle) hashMap2.get(str2));
        }
        return bundle;
    }

    public final void Y() {
        synchronized (this.f21532a) {
            try {
                if (this.f21532a.size() == 1) {
                    this.f21552x.f21464c.removeCallbacks(this.f21531Q);
                    this.f21552x.f21464c.post(this.f21531Q);
                    h0();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void Z(I i10, boolean z5) {
        ViewGroup I10 = I(i10);
        if (I10 == null || !(I10 instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) I10).setDrawDisappearingViewsLast(!z5);
    }

    public final r0 a(I i10) {
        String str = i10.mPreviousWho;
        if (str != null) {
            C4194b c4194b = AbstractC4195c.f51596a;
            AbstractC4195c.b(new C4193a(i10, str));
            AbstractC4195c.a(i10).getClass();
        }
        if (L(2)) {
            i10.toString();
        }
        r0 g8 = g(i10);
        i10.mFragmentManager = this;
        s0 s0Var = this.f21534c;
        s0Var.g(g8);
        if (!i10.mDetached) {
            s0Var.a(i10);
            i10.mRemoving = false;
            if (i10.mView == null) {
                i10.mHiddenChanged = false;
            }
            if (M(i10)) {
                this.f21522H = true;
            }
        }
        return g8;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a0(android.os.Bundle r3, java.lang.String r4) {
        /*
            r2 = this;
            java.util.Map r0 = r2.n
            java.lang.Object r0 = r0.get(r4)
            androidx.fragment.app.g0 r0 = (androidx.fragment.app.C1305g0) r0
            if (r0 == 0) goto L16
            androidx.lifecycle.q r1 = androidx.lifecycle.EnumC1343q.f21740a
            boolean r1 = r0.a()
            if (r1 == 0) goto L16
            r0.g(r3, r4)
            goto L1b
        L16:
            java.util.Map r0 = r2.m
            r0.put(r4, r3)
        L1b:
            r4 = 2
            boolean r4 = L(r4)
            if (r4 == 0) goto L25
            java.util.Objects.toString(r3)
        L25:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.k0.a0(android.os.Bundle, java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(T t9, Q q5, I i10) {
        if (this.f21552x != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f21552x = t9;
        this.f21553y = q5;
        this.f21554z = i10;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f21546q;
        if (i10 != null) {
            copyOnWriteArrayList.add(new C1299d0(i10));
        } else if (t9 instanceof o0) {
            copyOnWriteArrayList.add((o0) t9);
        }
        if (this.f21554z != null) {
            h0();
        }
        if (t9 instanceof InterfaceC3078D) {
            InterfaceC3078D interfaceC3078D = (InterfaceC3078D) t9;
            C3077C onBackPressedDispatcher = interfaceC3078D.getOnBackPressedDispatcher();
            this.f21538g = onBackPressedDispatcher;
            InterfaceC1349x interfaceC1349x = interfaceC3078D;
            if (i10 != null) {
                interfaceC1349x = i10;
            }
            onBackPressedDispatcher.a(interfaceC1349x, this.f21541j);
        }
        if (i10 != null) {
            n0 n0Var = i10.mFragmentManager.f21530P;
            HashMap hashMap = n0Var.f21582z;
            n0 n0Var2 = (n0) hashMap.get(i10.mWho);
            if (n0Var2 == null) {
                n0Var2 = new n0(n0Var.f21578B);
                hashMap.put(i10.mWho, n0Var2);
            }
            this.f21530P = n0Var2;
        } else if (t9 instanceof androidx.lifecycle.n0) {
            androidx.lifecycle.m0 store = ((androidx.lifecycle.n0) t9).getViewModelStore();
            Intrinsics.d(store, "store");
            C4843a defaultCreationExtras = C4843a.f55088b;
            Intrinsics.d(defaultCreationExtras, "defaultCreationExtras");
            Em.X x10 = new Em.X(store, n0.f21576E, defaultCreationExtras);
            InterfaceC0848d D10 = A2.k.D(n0.class);
            String u = D10.u();
            if (u == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            this.f21530P = (n0) x10.h(D10, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(u));
        } else {
            this.f21530P = new n0(false);
        }
        n0 n0Var3 = this.f21530P;
        n0Var3.f21580D = this.f21523I || this.f21524J;
        this.f21534c.f21605d = n0Var3;
        Object obj = this.f21552x;
        if ((obj instanceof m4.f) && i10 == null) {
            m4.d savedStateRegistry = ((m4.f) obj).getSavedStateRegistry();
            savedStateRegistry.c("android:support:fragments", new J(1, this));
            Bundle a2 = savedStateRegistry.a("android:support:fragments");
            if (a2 != null) {
                W(a2);
            }
        }
        Object obj2 = this.f21552x;
        if (obj2 instanceof InterfaceC3622i) {
            AbstractC3621h activityResultRegistry = ((InterfaceC3622i) obj2).getActivityResultRegistry();
            String p10 = Rh.C.p("FragmentManager:", i10 != null ? A.B.q(new StringBuilder(), i10.mWho, ":") : "");
            this.f21518D = activityResultRegistry.d(j0.f.h(p10, "StartActivityForResult"), new C1301e0(2), new Y(this, 1));
            this.f21519E = activityResultRegistry.d(j0.f.h(p10, "StartIntentSenderForResult"), new C1301e0(0), new Y(this, 2));
            this.f21520F = activityResultRegistry.d(j0.f.h(p10, "RequestPermissions"), new C1301e0(1), new Y(this, 0));
        }
        Object obj3 = this.f21552x;
        if (obj3 instanceof F1.f) {
            ((F1.f) obj3).addOnConfigurationChangedListener(this.f21547r);
        }
        Object obj4 = this.f21552x;
        if (obj4 instanceof F1.g) {
            ((F1.g) obj4).addOnTrimMemoryListener(this.f21548s);
        }
        Object obj5 = this.f21552x;
        if (obj5 instanceof E1.Y) {
            ((E1.Y) obj5).addOnMultiWindowModeChangedListener(this.f21549t);
        }
        Object obj6 = this.f21552x;
        if (obj6 instanceof E1.Z) {
            ((E1.Z) obj6).addOnPictureInPictureModeChangedListener(this.u);
        }
        Object obj7 = this.f21552x;
        if ((obj7 instanceof InterfaceC0769m) && i10 == null) {
            ((InterfaceC0769m) obj7).addMenuProvider(this.f21550v);
        }
    }

    public final void b0(String str, InterfaceC1349x interfaceC1349x, p0 p0Var) {
        androidx.lifecycle.r lifecycle = interfaceC1349x.getLifecycle();
        if (lifecycle.b() == EnumC1343q.f21740a) {
            return;
        }
        C1297c0 c1297c0 = new C1297c0(this, str, p0Var, lifecycle);
        C1305g0 c1305g0 = (C1305g0) this.n.put(str, new C1305g0(lifecycle, p0Var, c1297c0));
        if (c1305g0 != null) {
            c1305g0.b();
        }
        if (L(2)) {
            lifecycle.toString();
            Objects.toString(p0Var);
        }
        lifecycle.a(c1297c0);
    }

    public final void c(I i10) {
        if (L(2)) {
            Objects.toString(i10);
        }
        if (i10.mDetached) {
            i10.mDetached = false;
            if (i10.mAdded) {
                return;
            }
            this.f21534c.a(i10);
            if (L(2)) {
                i10.toString();
            }
            if (M(i10)) {
                this.f21522H = true;
            }
        }
    }

    public final void c0(I i10, EnumC1343q enumC1343q) {
        if (i10.equals(this.f21534c.b(i10.mWho)) && (i10.mHost == null || i10.mFragmentManager == this)) {
            i10.mMaxState = enumC1343q;
            return;
        }
        throw new IllegalArgumentException("Fragment " + i10 + " is not an active fragment of FragmentManager " + this);
    }

    public final void d() {
        this.f21533b = false;
        this.f21528N.clear();
        this.f21527M.clear();
    }

    public final void d0(I i10) {
        if (i10 != null) {
            if (!i10.equals(this.f21534c.b(i10.mWho)) || (i10.mHost != null && i10.mFragmentManager != this)) {
                throw new IllegalArgumentException("Fragment " + i10 + " is not an active fragment of FragmentManager " + this);
            }
        }
        I i11 = this.f21515A;
        this.f21515A = i10;
        r(i11);
        r(this.f21515A);
    }

    public final HashSet e() {
        C1317p c1317p;
        HashSet hashSet = new HashSet();
        Iterator it = this.f21534c.d().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((r0) it.next()).f21598c.mContainer;
            if (viewGroup != null) {
                io.sentry.util.g factory = K();
                Intrinsics.d(factory, "factory");
                Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
                if (tag instanceof C1317p) {
                    c1317p = (C1317p) tag;
                } else {
                    c1317p = new C1317p(viewGroup);
                    viewGroup.setTag(R.id.special_effects_controller_view_tag, c1317p);
                }
                hashSet.add(c1317p);
            }
        }
        return hashSet;
    }

    public final void e0(I i10) {
        ViewGroup I10 = I(i10);
        if (I10 != null) {
            if (i10.getPopExitAnim() + i10.getPopEnterAnim() + i10.getExitAnim() + i10.getEnterAnim() > 0) {
                if (I10.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    I10.setTag(R.id.visible_removing_fragment_view_tag, i10);
                }
                ((I) I10.getTag(R.id.visible_removing_fragment_view_tag)).setPopDirection(i10.getPopDirection());
            }
        }
    }

    public final HashSet f(ArrayList arrayList, int i10, int i11) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i10 < i11) {
            Iterator it = ((C1292a) arrayList.get(i10)).f21620c.iterator();
            while (it.hasNext()) {
                I i12 = ((t0) it.next()).f21608b;
                if (i12 != null && (viewGroup = i12.mContainer) != null) {
                    hashSet.add(C1317p.j(viewGroup, this));
                }
            }
            i10++;
        }
        return hashSet;
    }

    public final void f0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new E0());
        T t9 = this.f21552x;
        if (t9 == null) {
            try {
                v("  ", null, printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e10) {
                Log.e("FragmentManager", "Failed dumping state", e10);
                throw illegalStateException;
            }
        }
        try {
            ((M) t9).f21453e.dump("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e11) {
            Log.e("FragmentManager", "Failed dumping state", e11);
            throw illegalStateException;
        }
    }

    public final r0 g(I i10) {
        String str = i10.mWho;
        s0 s0Var = this.f21534c;
        r0 r0Var = (r0) s0Var.f21603b.get(str);
        if (r0Var != null) {
            return r0Var;
        }
        r0 r0Var2 = new r0(this.f21545p, s0Var, i10);
        r0Var2.j(this.f21552x.f21463b.getClassLoader());
        r0Var2.f21600e = this.f21551w;
        return r0Var2;
    }

    public final void g0(AbstractC1303f0 cb2) {
        Rh.J j10 = this.f21545p;
        j10.getClass();
        Intrinsics.d(cb2, "cb");
        synchronized (((CopyOnWriteArrayList) j10.f14493c)) {
            try {
                int size = ((CopyOnWriteArrayList) j10.f14493c).size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size) {
                        break;
                    }
                    if (((W) ((CopyOnWriteArrayList) j10.f14493c).get(i10)).a() == cb2) {
                        ((CopyOnWriteArrayList) j10.f14493c).remove(i10);
                        break;
                    }
                    i10++;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void h(I i10) {
        if (L(2)) {
            Objects.toString(i10);
        }
        if (i10.mDetached) {
            return;
        }
        i10.mDetached = true;
        if (i10.mAdded) {
            if (L(2)) {
                i10.toString();
            }
            s0 s0Var = this.f21534c;
            synchronized (s0Var.f21602a) {
                s0Var.f21602a.remove(i10);
            }
            i10.mAdded = false;
            if (M(i10)) {
                this.f21522H = true;
            }
            e0(i10);
        }
    }

    public final void h0() {
        synchronized (this.f21532a) {
            try {
                if (!this.f21532a.isEmpty()) {
                    this.f21541j.setEnabled(true);
                    if (L(3)) {
                        toString();
                    }
                } else {
                    boolean z5 = H() > 0 && O(this.f21554z);
                    if (L(3)) {
                        toString();
                    }
                    this.f21541j.setEnabled(z5);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void i(boolean z5, Configuration configuration) {
        if (z5 && (this.f21552x instanceof F1.f)) {
            f0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (I i10 : this.f21534c.f()) {
            if (i10 != null) {
                i10.performConfigurationChanged(configuration);
                if (z5) {
                    i10.mChildFragmentManager.i(true, configuration);
                }
            }
        }
    }

    public final boolean j(MenuItem menuItem) {
        if (this.f21551w < 1) {
            return false;
        }
        for (I i10 : this.f21534c.f()) {
            if (i10 != null && i10.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final boolean k(Menu menu, MenuInflater menuInflater) {
        if (this.f21551w < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z5 = false;
        for (I i10 : this.f21534c.f()) {
            if (i10 != null && i10.isMenuVisible() && i10.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(i10);
                z5 = true;
            }
        }
        if (this.f21536e != null) {
            for (int i11 = 0; i11 < this.f21536e.size(); i11++) {
                I i12 = (I) this.f21536e.get(i11);
                if (arrayList == null || !arrayList.contains(i12)) {
                    i12.onDestroyOptionsMenu();
                }
            }
        }
        this.f21536e = arrayList;
        return z5;
    }

    public final void l() {
        boolean z5 = true;
        this.f21525K = true;
        z(true);
        w();
        T t9 = this.f21552x;
        boolean z6 = t9 instanceof androidx.lifecycle.n0;
        s0 s0Var = this.f21534c;
        if (z6) {
            z5 = s0Var.f21605d.f21579C;
        } else {
            N n = t9.f21463b;
            if (n != null) {
                z5 = true ^ n.isChangingConfigurations();
            }
        }
        if (z5) {
            Iterator it = this.f21543l.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((BackStackState) it.next()).f21369a.iterator();
                while (it2.hasNext()) {
                    s0Var.f21605d.b((String) it2.next(), false);
                }
            }
        }
        u(-1);
        Object obj = this.f21552x;
        if (obj instanceof F1.g) {
            ((F1.g) obj).removeOnTrimMemoryListener(this.f21548s);
        }
        Object obj2 = this.f21552x;
        if (obj2 instanceof F1.f) {
            ((F1.f) obj2).removeOnConfigurationChangedListener(this.f21547r);
        }
        Object obj3 = this.f21552x;
        if (obj3 instanceof E1.Y) {
            ((E1.Y) obj3).removeOnMultiWindowModeChangedListener(this.f21549t);
        }
        Object obj4 = this.f21552x;
        if (obj4 instanceof E1.Z) {
            ((E1.Z) obj4).removeOnPictureInPictureModeChangedListener(this.u);
        }
        Object obj5 = this.f21552x;
        if ((obj5 instanceof InterfaceC0769m) && this.f21554z == null) {
            ((InterfaceC0769m) obj5).removeMenuProvider(this.f21550v);
        }
        this.f21552x = null;
        this.f21553y = null;
        this.f21554z = null;
        if (this.f21538g != null) {
            this.f21541j.remove();
            this.f21538g = null;
        }
        C3620g c3620g = this.f21518D;
        if (c3620g != null) {
            c3620g.b();
            this.f21519E.b();
            this.f21520F.b();
        }
    }

    public final void m(boolean z5) {
        if (z5 && (this.f21552x instanceof F1.g)) {
            f0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (I i10 : this.f21534c.f()) {
            if (i10 != null) {
                i10.performLowMemory();
                if (z5) {
                    i10.mChildFragmentManager.m(true);
                }
            }
        }
    }

    public final void n(boolean z5, boolean z6) {
        if (z6 && (this.f21552x instanceof E1.Y)) {
            f0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (I i10 : this.f21534c.f()) {
            if (i10 != null) {
                i10.performMultiWindowModeChanged(z5);
                if (z6) {
                    i10.mChildFragmentManager.n(z5, true);
                }
            }
        }
    }

    public final void o() {
        Iterator it = this.f21534c.e().iterator();
        while (it.hasNext()) {
            I i10 = (I) it.next();
            if (i10 != null) {
                i10.onHiddenChanged(i10.isHidden());
                i10.mChildFragmentManager.o();
            }
        }
    }

    public final boolean p(MenuItem menuItem) {
        if (this.f21551w < 1) {
            return false;
        }
        for (I i10 : this.f21534c.f()) {
            if (i10 != null && i10.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final void q(Menu menu) {
        if (this.f21551w < 1) {
            return;
        }
        for (I i10 : this.f21534c.f()) {
            if (i10 != null) {
                i10.performOptionsMenuClosed(menu);
            }
        }
    }

    public final void r(I i10) {
        if (i10 != null) {
            if (i10.equals(this.f21534c.b(i10.mWho))) {
                i10.performPrimaryNavigationFragmentChanged();
            }
        }
    }

    public final void s(boolean z5, boolean z6) {
        if (z6 && (this.f21552x instanceof E1.Z)) {
            f0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (I i10 : this.f21534c.f()) {
            if (i10 != null) {
                i10.performPictureInPictureModeChanged(z5);
                if (z6) {
                    i10.mChildFragmentManager.s(z5, true);
                }
            }
        }
    }

    public final boolean t(Menu menu) {
        boolean z5 = false;
        if (this.f21551w < 1) {
            return false;
        }
        for (I i10 : this.f21534c.f()) {
            if (i10 != null && i10.isMenuVisible() && i10.performPrepareOptionsMenu(menu)) {
                z5 = true;
            }
        }
        return z5;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        I i10 = this.f21554z;
        if (i10 != null) {
            sb2.append(i10.getClass().getSimpleName());
            sb2.append("{");
            sb2.append(Integer.toHexString(System.identityHashCode(this.f21554z)));
            sb2.append("}");
        } else {
            T t9 = this.f21552x;
            if (t9 != null) {
                sb2.append(t9.getClass().getSimpleName());
                sb2.append("{");
                sb2.append(Integer.toHexString(System.identityHashCode(this.f21552x)));
                sb2.append("}");
            } else {
                sb2.append("null");
            }
        }
        sb2.append("}}");
        return sb2.toString();
    }

    public final void u(int i10) {
        try {
            this.f21533b = true;
            for (r0 r0Var : this.f21534c.f21603b.values()) {
                if (r0Var != null) {
                    r0Var.f21600e = i10;
                }
            }
            P(i10, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((C1317p) it.next()).i();
            }
            this.f21533b = false;
            z(true);
        } catch (Throwable th2) {
            this.f21533b = false;
            throw th2;
        }
    }

    public final void v(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        String h6 = j0.f.h(str, "    ");
        s0 s0Var = this.f21534c;
        ArrayList arrayList = s0Var.f21602a;
        String h10 = j0.f.h(str, "    ");
        HashMap hashMap = s0Var.f21603b;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (r0 r0Var : hashMap.values()) {
                printWriter.print(str);
                if (r0Var != null) {
                    I i10 = r0Var.f21598c;
                    printWriter.println(i10);
                    i10.dump(h10, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size2 = arrayList.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i11 = 0; i11 < size2; i11++) {
                I i12 = (I) arrayList.get(i11);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i11);
                printWriter.print(": ");
                printWriter.println(i12.toString());
            }
        }
        ArrayList arrayList2 = this.f21536e;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i13 = 0; i13 < size; i13++) {
                I i14 = (I) this.f21536e.get(i13);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i13);
                printWriter.print(": ");
                printWriter.println(i14.toString());
            }
        }
        int size3 = this.f21535d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i15 = 0; i15 < size3; i15++) {
                C1292a c1292a = (C1292a) this.f21535d.get(i15);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i15);
                printWriter.print(": ");
                printWriter.println(c1292a.toString());
                c1292a.j(h6, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f21542k.get());
        synchronized (this.f21532a) {
            try {
                int size4 = this.f21532a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i16 = 0; i16 < size4; i16++) {
                        Object obj = (InterfaceC1307h0) this.f21532a.get(i16);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i16);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f21552x);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f21553y);
        if (this.f21554z != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f21554z);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f21551w);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f21523I);
        printWriter.print(" mStopped=");
        printWriter.print(this.f21524J);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f21525K);
        if (this.f21522H) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f21522H);
        }
    }

    public final void w() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((C1317p) it.next()).i();
        }
    }

    public final void x(InterfaceC1307h0 interfaceC1307h0, boolean z5) {
        if (!z5) {
            if (this.f21552x == null) {
                if (!this.f21525K) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            if (this.f21523I || this.f21524J) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f21532a) {
            try {
                if (this.f21552x == null) {
                    if (!z5) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f21532a.add(interfaceC1307h0);
                    Y();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void y(boolean z5) {
        if (this.f21533b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f21552x == null) {
            if (!this.f21525K) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f21552x.f21464c.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z5 && (this.f21523I || this.f21524J)) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.f21527M == null) {
            this.f21527M = new ArrayList();
            this.f21528N = new ArrayList();
        }
    }

    public final boolean z(boolean z5) {
        boolean z6;
        C1292a c1292a;
        y(z5);
        if (!this.f21540i && (c1292a = this.f21539h) != null) {
            c1292a.u = false;
            c1292a.g();
            if (L(3)) {
                Objects.toString(this.f21539h);
                Objects.toString(this.f21532a);
            }
            this.f21539h.i(false, false);
            this.f21532a.add(0, this.f21539h);
            Iterator it = this.f21539h.f21620c.iterator();
            while (it.hasNext()) {
                I i10 = ((t0) it.next()).f21608b;
                if (i10 != null) {
                    i10.mTransitioning = false;
                }
            }
            this.f21539h = null;
        }
        boolean z10 = false;
        while (true) {
            ArrayList arrayList = this.f21527M;
            ArrayList arrayList2 = this.f21528N;
            synchronized (this.f21532a) {
                if (this.f21532a.isEmpty()) {
                    z6 = false;
                } else {
                    try {
                        int size = this.f21532a.size();
                        z6 = false;
                        for (int i11 = 0; i11 < size; i11++) {
                            z6 |= ((InterfaceC1307h0) this.f21532a.get(i11)).a(arrayList, arrayList2);
                        }
                    } finally {
                    }
                }
            }
            if (!z6) {
                break;
            }
            this.f21533b = true;
            try {
                V(this.f21527M, this.f21528N);
                d();
                z10 = true;
            } catch (Throwable th2) {
                d();
                throw th2;
            }
        }
        h0();
        if (this.f21526L) {
            this.f21526L = false;
            Iterator it2 = this.f21534c.d().iterator();
            while (it2.hasNext()) {
                r0 r0Var = (r0) it2.next();
                I i12 = r0Var.f21598c;
                if (i12.mDeferStart) {
                    if (this.f21533b) {
                        this.f21526L = true;
                    } else {
                        i12.mDeferStart = false;
                        r0Var.i();
                    }
                }
            }
        }
        this.f21534c.f21603b.values().removeAll(Collections.singleton(null));
        return z10;
    }
}
