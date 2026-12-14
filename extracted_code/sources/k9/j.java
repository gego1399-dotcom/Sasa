package k9;

import B5.A;
import G8.w;
import I.C;
import Rd.A0;
import V7.N;
import com.checkout.components.interfaces.component.StoredCardSubmitHandler;
import com.checkout.components.interfaces.model.PaymentState;
import com.checkout.components.interfaces.model.StoredCardDisplayMode;
import com.checkout.components.interfaces.model.extensions.PaymentStateExtensionsKt;
import com.checkout.components.interfaces.model.paymentsession.StoredCardInstrument;
import com.google.android.gms.internal.auth.AbstractC2093y;
import com.shakebugs.shake.internal.O2;
import com.shakebugs.shake.internal.V;
import dl.E0;
import dl.G;
import dl.G0;
import dl.J;
import dl.W;
import gl.C3434V;
import gl.a0;
import gl.j0;
import gl.l0;
import h0.H0;
import h0.InterfaceC3475b0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kl.C4061e;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.t;
import kotlin.collections.y;
import kotlin.collections.z;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import l9.C4146a;
import m9.C4217c;
import m9.C4218d;
import m9.C4219e;
import o2.C4479d;
import p9.C4567a;
import p9.C4574h;
import p9.C4575i;
import p9.InterfaceC4576j;

/* loaded from: classes3.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final m9.l f50583a;

    /* renamed from: b, reason: collision with root package name */
    public final C4479d f50584b;

    /* renamed from: c, reason: collision with root package name */
    public final StoredCardSubmitHandler f50585c;

    /* renamed from: d, reason: collision with root package name */
    public final j0 f50586d;

    /* renamed from: e, reason: collision with root package name */
    public final G f50587e;

    /* renamed from: f, reason: collision with root package name */
    public final C4218d f50588f;

    /* renamed from: g, reason: collision with root package name */
    public final K8.b f50589g;

    /* renamed from: h, reason: collision with root package name */
    public final N f50590h;

    /* renamed from: i, reason: collision with root package name */
    public final m9.i f50591i;

    /* renamed from: j, reason: collision with root package name */
    public final m9.i f50592j;

    /* renamed from: k, reason: collision with root package name */
    public final m9.g f50593k;

    /* renamed from: l, reason: collision with root package name */
    public final LinkedHashMap f50594l;
    public final l0 m;
    public final C3434V n;

    /* renamed from: o, reason: collision with root package name */
    public final l0 f50595o;

    /* renamed from: p, reason: collision with root package name */
    public final AtomicBoolean f50596p;

    /* renamed from: q, reason: collision with root package name */
    public final O9.j f50597q;

    /* renamed from: r, reason: collision with root package name */
    public W7.f f50598r;

    /* renamed from: s, reason: collision with root package name */
    public A f50599s;

    /* renamed from: t, reason: collision with root package name */
    public W7.g f50600t;
    public Function1 u;

    /* renamed from: v, reason: collision with root package name */
    public final C f50601v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f50602w;

    /* renamed from: x, reason: collision with root package name */
    public final C4146a f50603x;

    /* renamed from: y, reason: collision with root package name */
    public final C4567a f50604y;

    public j(List list, w wVar, W7.s sVar, m9.l lVar, C4479d selection, Km.f fVar, C3434V c3434v, K8.b bVar, N n, m9.i iVar, m9.i iVar2, m9.g gVar) {
        int collectionSizeOrDefault;
        String instrumentReference;
        G0 d7 = J.d();
        C4061e c4061e = W.f42970a;
        il.d b7 = J.b(A0.L(d7, il.o.f47249a.f44245e));
        C4218d c4218d = new C4218d(wVar);
        Intrinsics.d(selection, "selection");
        this.f50583a = lVar;
        this.f50584b = selection;
        this.f50585c = fVar;
        this.f50586d = c3434v;
        this.f50587e = b7;
        this.f50588f = c4218d;
        this.f50589g = bVar;
        this.f50590h = n;
        this.f50591i = iVar;
        this.f50592j = iVar2;
        this.f50593k = gVar;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
        int l10 = z.l(collectionSizeOrDefault);
        LinkedHashMap linkedHashMap = new LinkedHashMap(l10 < 16 ? 16 : l10);
        for (Object obj : list) {
            linkedHashMap.put(obj, c4218d.a((StoredCardInstrument) obj));
        }
        this.f50594l = linkedHashMap;
        l0 c2 = a0.c(new k(AbstractC2093y.f(list, new O2(1, this, j.class, "baseAvailability", "baseAvailability(Lcom/checkout/components/interfaces/model/paymentsession/StoredCardInstrument;)Lcom/checkout/components/merchantstoredcards/model/StoredCardAvailability;", 0, 14)) == null ? h.f50579b : wVar.f5671a == StoredCardDisplayMode.DEFAULT_ONLY ? h.f50578a : h.f50579b, list, t.f50853a, false));
        this.m = c2;
        this.n = new C3434V(c2);
        this.f50595o = a0.c(null);
        this.f50596p = new AtomicBoolean(false);
        this.f50597q = new O9.j(5, this.f50586d, this);
        C4479d c4479d = this.f50584b;
        StoredCardInstrument f6 = AbstractC2093y.f(list, new O2(1, this, j.class, "baseAvailability", "baseAvailability(Lcom/checkout/components/interfaces/model/paymentsession/StoredCardInstrument;)Lcom/checkout/components/merchantstoredcards/model/StoredCardAvailability;", 0, 13));
        Object c4575i = (f6 == null || (instrumentReference = f6.getInstrumentReference()) == null) ? C4574h.f53945a : new C4575i(instrumentReference);
        H0 h02 = (H0) ((InterfaceC3475b0) c4479d.f53358b);
        if (((InterfaceC4576j) h02.getValue()) == null) {
            h02.setValue(c4575i);
        }
        this.f50601v = new C();
        this.f50603x = new C4146a(this.f50583a, new O2(1, this, j.class, "instrumentAvailability", "instrumentAvailability(Lcom/checkout/components/interfaces/model/paymentsession/StoredCardInstrument;)Lcom/checkout/components/merchantstoredcards/model/StoredCardAvailability;", 0, 16), new i(this, 0), new i(this, 1));
        this.f50604y = new C4567a(sVar, false);
    }

    public static final C4217c d(j jVar, StoredCardInstrument storedCardInstrument) {
        Map map = ((k) jVar.n.f45566a.getValue()).f50607c;
        C4217c c4217c = (C4217c) jVar.f50594l.get(storedCardInstrument);
        if (c4217c == null) {
            c4217c = jVar.f50588f.a(storedCardInstrument);
        }
        boolean z5 = c4217c.f51708a;
        String instrumentReference = storedCardInstrument.getInstrumentReference();
        return (instrumentReference != null && map.containsKey(instrumentReference) && c4217c.f51709b == null && !z5) ? new C4217c(z5, new m9.n((String) map.get(instrumentReference))) : c4217c;
    }

    public final E0 a(String str, Function1 function1) {
        l0 l0Var;
        Object value;
        AtomicBoolean atomicBoolean = this.f50596p;
        if (atomicBoolean.get() || PaymentStateExtensionsKt.isInProgressOrCompleted((PaymentState) this.f50586d.getValue())) {
            return null;
        }
        do {
            l0Var = this.f50595o;
            value = l0Var.getValue();
        } while (!l0Var.h(value, str));
        atomicBoolean.set(true);
        return J.x(this.f50587e, null, null, new V(function1, this, (Continuation) null), 3);
    }

    public final void b(boolean z5, String str) {
        A a2;
        Object value;
        Object value2;
        k kVar;
        Map map;
        LinkedHashMap linkedHashMap;
        Function1 function1 = this.u;
        if (function1 == null) {
            return;
        }
        C3434V c3434v = this.n;
        List list = ((k) c3434v.f45566a.getValue()).f50606b;
        Map map2 = ((k) c3434v.f45566a.getValue()).f50607c;
        m9.f b7 = this.f50593k.b(new C4219e(str, list, map2, function1, new W7.h(16, list, this)));
        InterfaceC4576j interfaceC4576j = b7.f51721b;
        Map r5 = y.r(b7.f51720a, map2.keySet());
        boolean isEmpty = r5.isEmpty();
        l0 l0Var = this.m;
        if (!isEmpty) {
            do {
                value2 = l0Var.getValue();
                kVar = (k) value2;
                map = kVar.f50607c;
                linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : r5.entrySet()) {
                    if (!kVar.f50607c.containsKey((String) entry.getKey())) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
            } while (!l0Var.h(value2, k.a(kVar, y.t(map, linkedHashMap), 11)));
        }
        C4479d c4479d = this.f50584b;
        InterfaceC4576j q5 = c4479d.q();
        C4575i c4575i = q5 instanceof C4575i ? (C4575i) q5 : null;
        boolean areEqual = Intrinsics.areEqual(c4575i != null ? c4575i.f53946a : null, str);
        if (b7.f51722c && areEqual) {
            ((H0) ((InterfaceC3475b0) c4479d.f53358b)).setValue(interfaceC4576j);
            if (interfaceC4576j instanceof C4574h) {
                do {
                    value = l0Var.getValue();
                    h hVar = h.f50578a;
                } while (!l0Var.h(value, k.a((k) value, null, 14)));
            }
            if (!z5 || (a2 = this.f50599s) == null) {
                return;
            }
            a2.invoke();
        }
    }

    public final boolean c(InterfaceC4576j interfaceC4576j) {
        C4479d c4479d = this.f50584b;
        if (Intrinsics.areEqual(c4479d.q(), interfaceC4576j)) {
            return false;
        }
        ((H0) ((InterfaceC3475b0) c4479d.f53358b)).setValue(interfaceC4576j);
        A a2 = this.f50599s;
        if (a2 == null) {
            return true;
        }
        a2.invoke();
        return true;
    }

    public final void e() {
        l0 l0Var;
        Object value;
        do {
            l0Var = this.m;
            value = l0Var.getValue();
            h hVar = h.f50578a;
        } while (!l0Var.h(value, k.a((k) value, null, 14)));
    }

    public final StoredCardInstrument f() {
        List list;
        C3434V c3434v = this.n;
        Object obj = null;
        if (((k) c3434v.f45566a.getValue()).f50608d) {
            return null;
        }
        if (((k) c3434v.f45566a.getValue()).f50608d) {
            list = CollectionsKt.emptyList();
        } else {
            List list2 = ((k) c3434v.f45566a.getValue()).f50606b;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list2) {
                String instrumentReference = ((StoredCardInstrument) obj2).getInstrumentReference();
                if (instrumentReference != null && !StringsKt.G1(instrumentReference)) {
                    arrayList.add(obj2);
                }
            }
            list = arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : list) {
            StoredCardInstrument storedCardInstrument = (StoredCardInstrument) obj3;
            Map map = ((k) c3434v.f45566a.getValue()).f50607c;
            C4217c c4217c = (C4217c) this.f50594l.get(storedCardInstrument);
            if (c4217c == null) {
                c4217c = this.f50588f.a(storedCardInstrument);
            }
            boolean z5 = c4217c.f51708a;
            String instrumentReference2 = storedCardInstrument.getInstrumentReference();
            if (instrumentReference2 != null && map.containsKey(instrumentReference2) && c4217c.f51709b == null && !z5) {
                c4217c = new C4217c(z5, new m9.n((String) map.get(instrumentReference2)));
            }
            if (c4217c.a()) {
                arrayList2.add(obj3);
            }
        }
        int size = arrayList2.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                break;
            }
            Object obj4 = arrayList2.get(i10);
            i10++;
            String instrumentReference3 = ((StoredCardInstrument) obj4).getInstrumentReference();
            InterfaceC4576j q5 = this.f50584b.q();
            C4575i c4575i = q5 instanceof C4575i ? (C4575i) q5 : null;
            if (Intrinsics.areEqual(instrumentReference3, c4575i != null ? c4575i.f53946a : null)) {
                obj = obj4;
                break;
            }
        }
        StoredCardInstrument storedCardInstrument2 = (StoredCardInstrument) obj;
        if (storedCardInstrument2 == null) {
            return AbstractC2093y.f(((k) c3434v.f45566a.getValue()).f50606b, new O2(1, this, j.class, "instrumentAvailability", "instrumentAvailability(Lcom/checkout/components/interfaces/model/paymentsession/StoredCardInstrument;)Lcom/checkout/components/merchantstoredcards/model/StoredCardAvailability;", 0, 15));
        }
        return storedCardInstrument2;
    }

    public final String g() {
        if (((k) this.n.f45566a.getValue()).f50605a == h.f50578a) {
            StoredCardInstrument f6 = f();
            if (f6 != null) {
                return f6.getInstrumentReference();
            }
        } else {
            InterfaceC4576j q5 = this.f50584b.q();
            C4575i c4575i = q5 instanceof C4575i ? (C4575i) q5 : null;
            if (c4575i != null) {
                return c4575i.f53946a;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x00bc, code lost:
    
        if (r9 == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x00be, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b1, code lost:
    
        if (r9 == r1) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0081, code lost:
    
        if (r9 == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0076, code lost:
    
        if (r9 == r1) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x005d, code lost:
    
        if (r9 == r1) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0098, code lost:
    
        if (r9 == r1) goto L53;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(kotlin.coroutines.Continuation r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof k9.r
            if (r0 == 0) goto L13
            r0 = r9
            k9.r r0 = (k9.r) r0
            int r1 = r0.f50631l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f50631l = r1
            goto L18
        L13:
            k9.r r0 = new k9.r
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.f50629j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f50631l
            r3 = 0
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            if (r2 == 0) goto L48
            if (r2 == r7) goto L44
            if (r2 == r6) goto L40
            if (r2 == r5) goto L3c
            if (r2 != r4) goto L34
            kotlin.ResultKt.a(r9)
            goto Lb4
        L34:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L3c:
            kotlin.ResultKt.a(r9)
            goto L9b
        L40:
            kotlin.ResultKt.a(r9)
            goto L79
        L44:
            kotlin.ResultKt.a(r9)
            goto L60
        L48:
            kotlin.ResultKt.a(r9)
            java.lang.String r9 = r8.g()
            if (r9 == 0) goto L84
            com.checkout.components.interfaces.api.TokenizableComponent r9 = com.bumptech.glide.c.k(r8, r9)
            if (r9 == 0) goto L67
            r0.f50631l = r7
            java.lang.Object r9 = r9.isValid(r0)
            if (r9 != r1) goto L60
            goto Lb3
        L60:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            goto L68
        L67:
            r9 = r7
        L68:
            if (r9 == 0) goto Lbf
            m9.i r9 = r8.f50591i
            if (r9 == 0) goto L80
            kotlin.jvm.functions.Function1 r9 = r9.f51730b
            r0.f50631l = r6
            java.lang.Object r9 = r9.invoke(r0)
            if (r9 != r1) goto L79
            goto Lb3
        L79:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            goto L81
        L80:
            r9 = r7
        L81:
            if (r9 == 0) goto Lbf
            goto Lbe
        L84:
            o2.d r9 = r8.f50584b
            p9.j r9 = r9.q()
            boolean r9 = r9 instanceof p9.C4574h
            if (r9 == 0) goto Lbf
            V7.N r9 = r8.f50590h
            if (r9 == 0) goto La2
            r0.f50631l = r5
            java.lang.Object r9 = r9.invoke(r0)
            if (r9 != r1) goto L9b
            goto Lb3
        L9b:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            goto La3
        La2:
            r9 = r3
        La3:
            if (r9 == 0) goto Lbf
            m9.i r9 = r8.f50592j
            if (r9 == 0) goto Lbb
            kotlin.jvm.functions.Function1 r9 = r9.f51730b
            r0.f50631l = r4
            java.lang.Object r9 = r9.invoke(r0)
            if (r9 != r1) goto Lb4
        Lb3:
            return r1
        Lb4:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            goto Lbc
        Lbb:
            r9 = r7
        Lbc:
            if (r9 == 0) goto Lbf
        Lbe:
            r3 = r7
        Lbf:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r3)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: k9.j.h(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final ArrayList i() {
        List list;
        int collectionSizeOrDefault;
        C3434V c3434v = this.n;
        if (((k) c3434v.f45566a.getValue()).f50608d) {
            list = CollectionsKt.emptyList();
        } else {
            List list2 = ((k) c3434v.f45566a.getValue()).f50606b;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                String instrumentReference = ((StoredCardInstrument) obj).getInstrumentReference();
                if (instrumentReference != null && !StringsKt.G1(instrumentReference)) {
                    arrayList.add(obj);
                }
            }
            list = arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            StoredCardInstrument storedCardInstrument = (StoredCardInstrument) obj2;
            Map map = ((k) c3434v.f45566a.getValue()).f50607c;
            C4217c c4217c = (C4217c) this.f50594l.get(storedCardInstrument);
            if (c4217c == null) {
                c4217c = this.f50588f.a(storedCardInstrument);
            }
            boolean z5 = c4217c.f51708a;
            String instrumentReference2 = storedCardInstrument.getInstrumentReference();
            if (instrumentReference2 != null && map.containsKey(instrumentReference2) && c4217c.f51709b == null && !z5) {
                c4217c = new C4217c(z5, new m9.n((String) map.get(instrumentReference2)));
            }
            if (c4217c.a()) {
                arrayList2.add(obj2);
            }
        }
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10);
        ArrayList arrayList3 = new ArrayList(collectionSizeOrDefault);
        int size = arrayList2.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj3 = arrayList2.get(i10);
            i10++;
            arrayList3.add(this.f50603x.a((StoredCardInstrument) obj3));
        }
        return arrayList3;
    }
}
