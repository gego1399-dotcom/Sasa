package h0;

import android.util.Log;
import com.google.android.gms.internal.identity.C2111q;
import com.google.android.recaptcha.internal.I7;
import com.google.firebase.messaging.C2637g;
import dl.C3056n;
import dl.C3059o0;
import dl.C3064r0;
import dl.InterfaceC3054m;
import dl.InterfaceC3061p0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import n0.C4334b;
import r0.AbstractC4681f;
import r0.C4677b;
import r0.C4683h;
import y.C5252J;
import y.C5253K;

/* renamed from: h0.q0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3505q0 extends AbstractC3510v {

    /* renamed from: y, reason: collision with root package name */
    public static final gl.l0 f45879y = gl.a0.c(C4334b.f52127d);

    /* renamed from: z, reason: collision with root package name */
    public static final AtomicReference f45880z = new AtomicReference(Boolean.FALSE);

    /* renamed from: a, reason: collision with root package name */
    public final C3482f f45881a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f45882b;

    /* renamed from: c, reason: collision with root package name */
    public InterfaceC3061p0 f45883c;

    /* renamed from: d, reason: collision with root package name */
    public Throwable f45884d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f45885e;

    /* renamed from: f, reason: collision with root package name */
    public List f45886f;

    /* renamed from: g, reason: collision with root package name */
    public C5253K f45887g;

    /* renamed from: h, reason: collision with root package name */
    public final j0.e f45888h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f45889i;

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f45890j;

    /* renamed from: k, reason: collision with root package name */
    public final C5252J f45891k;

    /* renamed from: l, reason: collision with root package name */
    public final I7 f45892l;
    public final C5252J m;
    public final C5252J n;

    /* renamed from: o, reason: collision with root package name */
    public ArrayList f45893o;

    /* renamed from: p, reason: collision with root package name */
    public LinkedHashSet f45894p;

    /* renamed from: q, reason: collision with root package name */
    public C3056n f45895q;

    /* renamed from: r, reason: collision with root package name */
    public C2111q f45896r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f45897s;

    /* renamed from: t, reason: collision with root package name */
    public final gl.l0 f45898t;
    public final C2637g u;

    /* renamed from: v, reason: collision with root package name */
    public final C3064r0 f45899v;

    /* renamed from: w, reason: collision with root package name */
    public final Aj.k f45900w;

    /* renamed from: x, reason: collision with root package name */
    public final W f45901x;

    public C3505q0(Aj.k kVar) {
        C3482f c3482f = new C3482f(new com.deliveryhero.perseus.e(7, this));
        this.f45881a = c3482f;
        this.f45882b = new Object();
        this.f45885e = new ArrayList();
        this.f45887g = new C5253K();
        this.f45888h = new j0.e(new C3513y[16]);
        this.f45889i = new ArrayList();
        this.f45890j = new ArrayList();
        this.f45891k = new C5252J();
        this.f45892l = new I7(11);
        this.m = new C5252J();
        this.n = new C5252J();
        this.f45898t = gl.a0.c(EnumC3499n0.f45853c);
        this.u = new C2637g(18);
        C3064r0 c3064r0 = new C3064r0((InterfaceC3061p0) kVar.get(C3059o0.f43021a));
        c3064r0.l(new W7.p(15, this));
        this.f45899v = c3064r0;
        this.f45900w = kVar.plus(c3482f).plus(c3064r0);
        this.f45901x = new W(8);
    }

    public static final void B(ArrayList arrayList, C3505q0 c3505q0, C3513y c3513y) {
        arrayList.clear();
        synchronized (c3505q0.f45882b) {
            try {
                Iterator it = c3505q0.f45890j.iterator();
                while (it.hasNext()) {
                    AbstractC3473a0 abstractC3473a0 = (AbstractC3473a0) it.next();
                    abstractC3473a0.getClass();
                    if (Intrinsics.areEqual(null, c3513y)) {
                        arrayList.add(abstractC3473a0);
                        it.remove();
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void u(C4677b c4677b) {
        try {
            if (c4677b.w() instanceof C4683h) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
        } finally {
            c4677b.c();
        }
    }

    public final void A(C3513y c3513y) {
        synchronized (this.f45882b) {
            ArrayList arrayList = this.f45890j;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((AbstractC3473a0) arrayList.get(i10)).getClass();
                if (Intrinsics.areEqual(null, c3513y)) {
                    Unit unit = Unit.INSTANCE;
                    ArrayList arrayList2 = new ArrayList();
                    B(arrayList2, this, c3513y);
                    while (!arrayList2.isEmpty()) {
                        C(arrayList2, null);
                        B(arrayList2, this, c3513y);
                    }
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x014b, code lost:
    
        r3 = r11.size();
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0150, code lost:
    
        if (r4 >= r3) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x015c, code lost:
    
        if (((kotlin.Pair) r11.get(r4)).getSecond() == null) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x015e, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0161, code lost:
    
        r3 = new java.util.ArrayList(r11.size());
        r4 = r11.size();
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x016f, code lost:
    
        if (r9 >= r4) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0171, code lost:
    
        r12 = (kotlin.Pair) r11.get(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x017b, code lost:
    
        if (r12.getSecond() != null) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x017d, code lost:
    
        r12 = (h0.AbstractC3473a0) r12.getFirst();
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0186, code lost:
    
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0189, code lost:
    
        r4 = r17.f45882b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x018b, code lost:
    
        monitor-enter(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x018c, code lost:
    
        kotlin.collections.CollectionsKt__MutableCollectionsKt.addAll(r17.f45890j, r3);
        r3 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0193, code lost:
    
        monitor-exit(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0194, code lost:
    
        r3 = new java.util.ArrayList(r11.size());
        r4 = r11.size();
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01a2, code lost:
    
        if (r9 >= r4) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01a4, code lost:
    
        r12 = r11.get(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01af, code lost:
    
        if (((kotlin.Pair) r12).getSecond() == null) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01b1, code lost:
    
        r3.add(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01b4, code lost:
    
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01b7, code lost:
    
        r11 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List C(java.util.List r18, y.C5253K r19) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.C3505q0.C(java.util.List, y.K):java.util.List");
    }

    public final C3513y D(C3513y c3513y, C5253K c5253k) {
        C4677b C9;
        if (c3513y.f46008v.f45912F || c3513y.f46009w == 3) {
            return null;
        }
        LinkedHashSet linkedHashSet = this.f45894p;
        if (linkedHashSet == null || !linkedHashSet.contains(c3513y)) {
            W7.p pVar = new W7.p(14, c3513y);
            W7.h hVar = new W7.h(10, c3513y, c5253k);
            AbstractC4681f k10 = r0.n.k();
            C4677b c4677b = k10 instanceof C4677b ? (C4677b) k10 : null;
            if (c4677b == null || (C9 = c4677b.C(pVar, hVar)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                AbstractC4681f j10 = C9.j();
                if (c5253k != null) {
                    try {
                        if (c5253k.h()) {
                            U.l lVar = new U.l(29, c5253k, c3513y);
                            C3507s c3507s = c3513y.f46008v;
                            if (c3507s.f45912F) {
                                AbstractC3508t.c("Preparing a composition while composing is not supported");
                            }
                            c3507s.f45912F = true;
                            try {
                                lVar.invoke();
                                c3507s.f45912F = false;
                            } catch (Throwable th2) {
                                c3507s.f45912F = false;
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        AbstractC4681f.q(j10);
                        throw th3;
                    }
                }
                boolean x10 = c3513y.x();
                AbstractC4681f.q(j10);
                if (x10) {
                    return c3513y;
                }
            } finally {
                u(C9);
            }
        }
        return null;
    }

    public final void E(Throwable th2, C3513y c3513y) {
        int i10 = 19;
        if (!((Boolean) f45880z.get()).booleanValue() || (th2 instanceof C3496m)) {
            synchronized (this.f45882b) {
                C2111q c2111q = this.f45896r;
                if (c2111q != null) {
                    throw ((Throwable) c2111q.f29522b);
                }
                this.f45896r = new C2111q(i10, th2);
                Unit unit = Unit.INSTANCE;
            }
            throw th2;
        }
        synchronized (this.f45882b) {
            try {
                Log.e("ComposeInternal", "Error was captured in composition while live edit was enabled.", th2);
                this.f45889i.clear();
                this.f45888h.g();
                this.f45887g = new C5253K();
                this.f45890j.clear();
                this.f45891k.a();
                this.m.a();
                this.f45896r = new C2111q(i10, th2);
                if (c3513y != null) {
                    G(c3513y);
                }
                w();
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final boolean F() {
        CollectionsKt.emptyList();
        synchronized (this.f45882b) {
            boolean z5 = true;
            if (this.f45887g.g()) {
                if (this.f45888h.f49737c == 0 && !x() && !this.f45891k.j()) {
                    z5 = false;
                }
                return z5;
            }
            List z6 = z();
            j0.i iVar = new j0.i(this.f45887g);
            this.f45887g = new C5253K();
            try {
                int size = z6.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((C3513y) z6.get(i10)).y(iVar);
                    if (((EnumC3499n0) this.f45898t.getValue()).compareTo(EnumC3499n0.f45852b) <= 0) {
                        break;
                    }
                }
                synchronized (this.f45882b) {
                    if (w() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    if (this.f45888h.f49737c == 0 && !x() && !this.f45891k.j()) {
                        z5 = false;
                    }
                }
                return z5;
            } catch (Throwable th2) {
                synchronized (this.f45882b) {
                    C5253K c5253k = this.f45887g;
                    c5253k.getClass();
                    Iterator<E> it = iVar.iterator();
                    while (it.hasNext()) {
                        c5253k.j(it.next());
                    }
                    throw th2;
                }
            }
        }
    }

    public final void G(C3513y c3513y) {
        ArrayList arrayList = this.f45893o;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f45893o = arrayList;
        }
        if (!arrayList.contains(c3513y)) {
            arrayList.add(c3513y);
        }
        if (this.f45885e.remove(c3513y)) {
            this.f45886f = null;
        }
    }

    @Override // h0.AbstractC3510v
    public final void a(C3513y c3513y, Function2 function2) {
        EnumC3499n0 enumC3499n0;
        boolean contains;
        C4677b C9;
        boolean z5 = c3513y.f46008v.f45912F;
        synchronized (this.f45882b) {
            EnumC3499n0 enumC3499n02 = (EnumC3499n0) this.f45898t.getValue();
            enumC3499n0 = EnumC3499n0.f45852b;
            contains = enumC3499n02.compareTo(enumC3499n0) > 0 ? true ^ z().contains(c3513y) : true;
        }
        try {
            W7.p pVar = new W7.p(14, c3513y);
            W7.h hVar = new W7.h(10, c3513y, null);
            AbstractC4681f k10 = r0.n.k();
            C4677b c4677b = k10 instanceof C4677b ? (C4677b) k10 : null;
            if (c4677b == null || (C9 = c4677b.C(pVar, hVar)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                AbstractC4681f j10 = C9.j();
                try {
                    c3513y.j(function2);
                    Unit unit = Unit.INSTANCE;
                    synchronized (this.f45882b) {
                        if (((EnumC3499n0) this.f45898t.getValue()).compareTo(enumC3499n0) > 0 && !z().contains(c3513y)) {
                            this.f45885e.add(c3513y);
                            this.f45886f = null;
                        }
                    }
                    if (!z5) {
                        r0.n.k().m();
                    }
                    try {
                        A(c3513y);
                        try {
                            c3513y.d();
                            c3513y.f();
                            if (z5) {
                                return;
                            }
                            r0.n.k().m();
                        } catch (Throwable th2) {
                            E(th2, null);
                        }
                    } catch (Throwable th3) {
                        E(th3, c3513y);
                    }
                } finally {
                    AbstractC4681f.q(j10);
                }
            } finally {
                u(C9);
            }
        } catch (Throwable th4) {
            if (contains) {
                synchronized (this.f45882b) {
                    Unit unit2 = Unit.INSTANCE;
                }
            }
            E(th4, c3513y);
        }
    }

    @Override // h0.AbstractC3510v
    public final C5253K b(C3513y c3513y, K2.D d7, Function2 function2) {
        C2637g c2637g = this.u;
        try {
            K2.D d8 = c3513y.f46003p;
            c3513y.f46003p = d7;
            try {
                a(c3513y, function2);
                C5253K c5253k = (C5253K) c2637g.get();
                if (c5253k == null) {
                    c5253k = y.T.f57899a;
                    Intrinsics.b(c5253k, "null cannot be cast to non-null type androidx.collection.ScatterSet<E of androidx.collection.ScatterSetKt.emptyScatterSet>");
                }
                return c5253k;
            } finally {
                c3513y.f46003p = d8;
            }
        } finally {
            c2637g.q(null);
        }
    }

    @Override // h0.AbstractC3510v
    public final boolean d() {
        return ((Boolean) f45880z.get()).booleanValue();
    }

    @Override // h0.AbstractC3510v
    public final boolean e() {
        return false;
    }

    @Override // h0.AbstractC3510v
    public final boolean f() {
        return false;
    }

    @Override // h0.AbstractC3510v
    public final long g() {
        return 1000;
    }

    @Override // h0.AbstractC3510v
    public final InterfaceC3509u h() {
        return null;
    }

    @Override // h0.AbstractC3510v
    public final Aj.k j() {
        return this.f45900w;
    }

    @Override // h0.AbstractC3510v
    public final void k(C3513y c3513y) {
        InterfaceC3054m interfaceC3054m;
        synchronized (this.f45882b) {
            if (this.f45888h.j(c3513y)) {
                interfaceC3054m = null;
            } else {
                this.f45888h.b(c3513y);
                interfaceC3054m = w();
            }
        }
        if (interfaceC3054m != null) {
            Result.Companion companion = Result.INSTANCE;
            ((C3056n) interfaceC3054m).resumeWith(Result.m66constructorimpl(Unit.INSTANCE));
        }
    }

    @Override // h0.AbstractC3510v
    public final Z l(AbstractC3473a0 abstractC3473a0) {
        Z z5;
        synchronized (this.f45882b) {
            z5 = (Z) this.m.k(abstractC3473a0);
        }
        return z5;
    }

    @Override // h0.AbstractC3510v
    public final C5253K m(C3513y c3513y, K2.D d7, C5253K c5253k) {
        C2637g c2637g = this.u;
        try {
            F();
            c3513y.y(new j0.i(c5253k));
            K2.D d8 = c3513y.f46003p;
            c3513y.f46003p = d7;
            try {
                C3513y D10 = D(c3513y, null);
                if (D10 != null) {
                    A(c3513y);
                    D10.d();
                    D10.f();
                }
                C5253K c5253k2 = (C5253K) c2637g.get();
                if (c5253k2 == null) {
                    c5253k2 = y.T.f57899a;
                    Intrinsics.b(c5253k2, "null cannot be cast to non-null type androidx.collection.ScatterSet<E of androidx.collection.ScatterSetKt.emptyScatterSet>");
                }
                return c5253k2;
            } finally {
                c3513y.f46003p = d8;
            }
        } finally {
            c2637g.q(null);
        }
    }

    @Override // h0.AbstractC3510v
    public final void n(Set set) {
    }

    @Override // h0.AbstractC3510v
    public final void p(C3497m0 c3497m0) {
        C2637g c2637g = this.u;
        C5253K c5253k = (C5253K) c2637g.get();
        if (c5253k == null) {
            C5253K c5253k2 = y.T.f57899a;
            c5253k = new C5253K();
            c2637g.q(c5253k);
        }
        c5253k.a(c3497m0);
    }

    @Override // h0.AbstractC3510v
    public final void q(C3513y c3513y) {
        synchronized (this.f45882b) {
            try {
                LinkedHashSet linkedHashSet = this.f45894p;
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    this.f45894p = linkedHashSet;
                }
                linkedHashSet.add(c3513y);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // h0.AbstractC3510v
    public final void t(C3513y c3513y) {
        synchronized (this.f45882b) {
            if (this.f45885e.remove(c3513y)) {
                this.f45886f = null;
            }
            this.f45888h.m(c3513y);
            this.f45889i.remove(c3513y);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void v() {
        synchronized (this.f45882b) {
            try {
                if (((EnumC3499n0) this.f45898t.getValue()).compareTo(EnumC3499n0.f45855e) >= 0) {
                    gl.l0 l0Var = this.f45898t;
                    EnumC3499n0 enumC3499n0 = EnumC3499n0.f45852b;
                    l0Var.getClass();
                    l0Var.j(null, enumC3499n0);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f45899v.b(null);
    }

    public final InterfaceC3054m w() {
        EnumC3499n0 enumC3499n0;
        gl.l0 l0Var = this.f45898t;
        int compareTo = ((EnumC3499n0) l0Var.getValue()).compareTo(EnumC3499n0.f45852b);
        ArrayList arrayList = this.f45890j;
        ArrayList arrayList2 = this.f45889i;
        j0.e eVar = this.f45888h;
        if (compareTo > 0) {
            if (this.f45896r != null) {
                enumC3499n0 = EnumC3499n0.f45853c;
            } else if (this.f45883c == null) {
                this.f45887g = new C5253K();
                eVar.g();
                enumC3499n0 = x() ? EnumC3499n0.f45854d : EnumC3499n0.f45853c;
            } else {
                enumC3499n0 = (eVar.f49737c == 0 && !this.f45887g.h() && arrayList2.isEmpty() && arrayList.isEmpty() && !x() && !this.f45891k.j()) ? EnumC3499n0.f45855e : EnumC3499n0.f45856f;
            }
            l0Var.getClass();
            l0Var.j(null, enumC3499n0);
            if (enumC3499n0 != EnumC3499n0.f45856f) {
                return null;
            }
            C3056n c3056n = this.f45895q;
            this.f45895q = null;
            return c3056n;
        }
        for (C3513y c3513y : z()) {
        }
        this.f45885e.clear();
        this.f45886f = CollectionsKt.emptyList();
        this.f45887g = new C5253K();
        eVar.g();
        arrayList2.clear();
        arrayList.clear();
        this.f45893o = null;
        C3056n c3056n2 = this.f45895q;
        if (c3056n2 != null) {
            c3056n2.a(null);
        }
        this.f45895q = null;
        this.f45896r = null;
        return null;
    }

    public final boolean x() {
        return !this.f45897s && (this.f45881a.f45795d.get() & 134217727) > 0;
    }

    public final boolean y() {
        boolean z5;
        synchronized (this.f45882b) {
            if (!this.f45887g.h() && this.f45888h.f49737c == 0) {
                z5 = x();
            }
        }
        return z5;
    }

    public final List z() {
        List list = this.f45886f;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = this.f45885e;
        List emptyList = arrayList.isEmpty() ? CollectionsKt.emptyList() : new ArrayList(arrayList);
        this.f45886f = emptyList;
        return emptyList;
    }
}
