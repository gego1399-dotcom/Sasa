package Y;

import A.D;
import A.P;
import Ak.AbstractC0105b;
import Ak.AbstractC0117n;
import Ak.C0111h;
import Ak.C0114k;
import Ak.C0118o;
import Ak.J;
import B.V0;
import B.W0;
import C2.AbstractC0209b;
import C2.C0208a;
import Ek.v;
import Ek.w;
import Em.C0311p;
import Em.InterfaceC0301f;
import Em.InterfaceC0304i;
import L6.E;
import Mk.AbstractC0602b;
import Q0.M;
import Qk.AbstractC0722c;
import Qk.AbstractC0738t;
import Qk.AbstractC0744z;
import Qk.C;
import Qk.C0735p;
import Qk.F;
import Qk.K;
import Qk.Q;
import Qk.T;
import Qk.U;
import Qk.V;
import Qk.X;
import Qk.a0;
import Qk.e0;
import R1.InterfaceC0779x;
import R2.s;
import Rd.H;
import Rk.u;
import S0.AbstractC0880o;
import S0.AbstractC0881p;
import S0.G;
import S0.InterfaceC0884t;
import Y.i;
import ak.AbstractC1204w;
import ak.InterfaceC1170N;
import ak.InterfaceC1173Q;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import ak.InterfaceC1206y;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaPlayer;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.compose.ui.node.LayoutNode;
import androidx.fragment.app.k0;
import androidx.room.I;
import bk.C1531c;
import com.bumptech.glide.p;
import com.google.android.gms.internal.auth.AbstractC2093y;
import com.google.android.gms.tasks.Task;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import dk.C3013i;
import dk.S;
import g3.r;
import h0.H0;
import h0.InterfaceC3475b0;
import h1.AbstractC3533l;
import hd.l0;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.t;
import kotlin.collections.x;
import kotlin.collections.y;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import nf.C4430a;
import ok.C4536a;
import rk.C4734f;
import t0.AbstractC4836q;
import tc.InterfaceC4873i;
import uk.C4985d;
import uk.C4986e;
import uk.C4988g;
import uk.EnumC4984c;
import wk.AbstractC5125d;
import wk.InterfaceC5126e;
import xj.C5226j;
import zk.C5435f;

/* loaded from: classes3.dex */
public final class i implements Rk.b, InterfaceC0304i, Km.g, L6.n, InterfaceC0779x, InterfaceC4873i, Qd.l, s {

    /* renamed from: a, reason: collision with root package name */
    public Object f18534a;

    /* renamed from: b, reason: collision with root package name */
    public Object f18535b;

    public /* synthetic */ i(Object obj, Object obj2) {
        this.f18535b = obj;
        this.f18534a = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static void F0(LayoutNode layoutNode) {
        if (layoutNode.f20948O > 0) {
            if (layoutNode.f20939F.f14680d == G.f14648e && !layoutNode.p() && !layoutNode.q() && !layoutNode.f20949P && layoutNode.K()) {
                AbstractC4836q abstractC4836q = (AbstractC4836q) layoutNode.f20938E.f14820g;
                if ((abstractC4836q.f55001d & 256) != 0) {
                    while (abstractC4836q != null) {
                        if ((abstractC4836q.f55000c & 256) != 0) {
                            AbstractC0881p abstractC0881p = abstractC4836q;
                            ?? r5 = 0;
                            while (abstractC0881p != 0) {
                                if (abstractC0881p instanceof InterfaceC0884t) {
                                    InterfaceC0884t interfaceC0884t = (InterfaceC0884t) abstractC0881p;
                                    interfaceC0884t.v0(AbstractC0880o.e(interfaceC0884t, 256));
                                } else if ((abstractC0881p.f55000c & 256) != 0 && (abstractC0881p instanceof AbstractC0881p)) {
                                    AbstractC4836q abstractC4836q2 = abstractC0881p.f14868p;
                                    int i10 = 0;
                                    abstractC0881p = abstractC0881p;
                                    r5 = r5;
                                    while (abstractC4836q2 != null) {
                                        if ((abstractC4836q2.f55000c & 256) != 0) {
                                            i10++;
                                            r5 = r5;
                                            if (i10 == 1) {
                                                abstractC0881p = abstractC4836q2;
                                            } else {
                                                if (r5 == 0) {
                                                    r5 = new j0.e(new AbstractC4836q[16]);
                                                }
                                                if (abstractC0881p != 0) {
                                                    r5.b(abstractC0881p);
                                                    abstractC0881p = 0;
                                                }
                                                r5.b(abstractC4836q2);
                                            }
                                        }
                                        abstractC4836q2 = abstractC4836q2.f55003f;
                                        abstractC0881p = abstractC0881p;
                                        r5 = r5;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                abstractC0881p = AbstractC0880o.b(r5);
                            }
                        }
                        if ((abstractC4836q.f55001d & 256) == 0) {
                            break;
                        } else {
                            abstractC4836q = abstractC4836q.f55003f;
                        }
                    }
                }
            }
            layoutNode.f20947N = false;
            j0.e A9 = layoutNode.A();
            Object[] objArr = A9.f49735a;
            int i11 = A9.f49737c;
            for (int i12 = 0; i12 < i11; i12++) {
                F0((LayoutNode) objArr[i12]);
            }
        }
    }

    @Override // Rk.b
    public boolean A(Tk.d dVar) {
        Intrinsics.d(dVar, "<this>");
        return Rk.g.D(Rk.g.W(dVar));
    }

    @Override // Rk.b
    public boolean A0(Tk.b bVar) {
        return bVar instanceof Dk.a;
    }

    @Override // Rk.b
    public void B(Tk.c cVar) {
        Intrinsics.d(cVar, "<this>");
        Rk.g.g(cVar);
    }

    public synchronized void B0(int i10) {
        ScheduledFuture scheduledFuture = (ScheduledFuture) ((HashMap) this.f18535b).remove(Integer.valueOf(i10));
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009b  */
    @Override // R1.InterfaceC0779x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public R1.H0 C(R1.H0 r17, android.view.View r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            java.lang.Object r3 = r0.f18534a
            Dc.c r3 = (Dc.c) r3
            java.lang.Object r4 = r0.f18535b
            D2.j r4 = (D2.j) r4
            int r5 = r4.f3176a
            int r6 = r4.f3177b
            int r4 = r4.f3178c
            R1.E0 r7 = r1.f13098a
            r8 = 519(0x207, float:7.27E-43)
            I1.b r8 = r7.i(r8)
            r9 = 32
            I1.b r7 = r7.i(r9)
            java.lang.Object r9 = r3.f3498c
            com.google.android.material.bottomsheet.BottomSheetBehavior r9 = (com.google.android.material.bottomsheet.BottomSheetBehavior) r9
            int r10 = r8.f6918b
            int r11 = r8.f6919c
            int r12 = r8.f6917a
            r9.f31191w = r10
            boolean r10 = Nc.j.e(r2)
            int r13 = r2.getPaddingBottom()
            int r14 = r2.getPaddingLeft()
            int r15 = r2.getPaddingRight()
            boolean r0 = r9.f31184o
            if (r0 == 0) goto L49
            int r13 = r1.a()
            r9.f31190v = r13
            int r13 = r13 + r4
        L49:
            boolean r4 = r9.f31185p
            if (r4 == 0) goto L54
            if (r10 == 0) goto L51
            r4 = r6
            goto L52
        L51:
            r4 = r5
        L52:
            int r14 = r4 + r12
        L54:
            boolean r4 = r9.f31186q
            if (r4 == 0) goto L5e
            if (r10 == 0) goto L5b
            goto L5c
        L5b:
            r5 = r6
        L5c:
            int r15 = r5 + r11
        L5e:
            android.view.ViewGroup$LayoutParams r4 = r2.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r4 = (android.view.ViewGroup.MarginLayoutParams) r4
            boolean r5 = r9.f31188s
            r6 = 1
            if (r5 == 0) goto L71
            int r5 = r4.leftMargin
            if (r5 == r12) goto L71
            r4.leftMargin = r12
            r5 = r6
            goto L72
        L71:
            r5 = 0
        L72:
            boolean r10 = r9.f31189t
            if (r10 == 0) goto L7d
            int r10 = r4.rightMargin
            if (r10 == r11) goto L7d
            r4.rightMargin = r11
            r5 = r6
        L7d:
            boolean r10 = r9.u
            if (r10 == 0) goto L8a
            int r10 = r4.topMargin
            int r8 = r8.f6918b
            if (r10 == r8) goto L8a
            r4.topMargin = r8
            goto L8b
        L8a:
            r6 = r5
        L8b:
            if (r6 == 0) goto L90
            r2.setLayoutParams(r4)
        L90:
            int r4 = r2.getPaddingTop()
            r2.setPadding(r14, r4, r15, r13)
            boolean r2 = r3.f3497b
            if (r2 == 0) goto L9f
            int r3 = r7.f6920d
            r9.m = r3
        L9f:
            if (r0 != 0) goto La5
            if (r2 == 0) goto La4
            goto La5
        La4:
            return r1
        La5:
            r9.Q()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.i.C(R1.H0, android.view.View):R1.H0");
    }

    public synchronized void C0(final int i10, long j10, final boolean z5, final Runnable runnable) {
        try {
            if (((ScheduledExecutorService) this.f18534a).isShutdown()) {
                return;
            }
            B0(i10);
            Runnable runnable2 = new Runnable() { // from class: Qf.h
                @Override // java.lang.Runnable
                public final void run() {
                    i iVar = i.this;
                    boolean z6 = z5;
                    int i11 = i10;
                    Runnable runnable3 = runnable;
                    if (z6) {
                        iVar.getClass();
                    } else {
                        synchronized (iVar) {
                            ((HashMap) iVar.f18535b).remove(Integer.valueOf(i11));
                        }
                    }
                    runnable3.run();
                }
            };
            ((HashMap) this.f18535b).put(Integer.valueOf(i10), z5 ? ((ScheduledExecutorService) this.f18534a).scheduleWithFixedDelay(runnable2, j10, j10, TimeUnit.MILLISECONDS) : ((ScheduledExecutorService) this.f18534a).schedule(runnable2, j10, TimeUnit.MILLISECONDS));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // R2.s
    public r D() {
        return new V2.r(0, ((s) this.f18534a).D(), (List) this.f18535b);
    }

    public H D0() {
        List list = (List) this.f18534a;
        if (list != null) {
            return new H(list, (String) this.f18535b);
        }
        throw new IllegalStateException("Missing required properties: files");
    }

    @Override // Rk.b
    public boolean E(Tk.d dVar) {
        Intrinsics.d(dVar, "<this>");
        return Rk.g.G(g(dVar)) && !Rk.g.H(dVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [kotlin.Pair] */
    public C1531c E0(C4988g proto, InterfaceC5126e nameResolver) {
        Map map;
        int collectionSizeOrDefault;
        Intrinsics.d(proto, "proto");
        Intrinsics.d(nameResolver, "nameResolver");
        InterfaceC1186e f6 = AbstractC1204w.f((InterfaceC1206y) this.f18534a, jc.g.w(nameResolver, proto.f56262c), (V0) this.f18535b);
        if (proto.f56263d.size() != 0 && !Sk.i.f(f6) && Ck.f.n(f6, 5)) {
            Collection C9 = f6.C();
            Intrinsics.c(C9, "annotationClass.constructors");
            C3013i c3013i = (C3013i) CollectionsKt.s0(C9);
            if (c3013i != null) {
                List o02 = c3013i.o0();
                Intrinsics.c(o02, "constructor.valueParameters");
                List list = o02;
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
                int l10 = z.l(collectionSizeOrDefault);
                if (l10 < 16) {
                    l10 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(l10);
                for (Object obj : list) {
                    linkedHashMap.put(((S) obj).getName(), obj);
                }
                List<C4986e> list2 = proto.f56263d;
                Intrinsics.c(list2, "proto.argumentList");
                ArrayList arrayList = new ArrayList();
                for (C4986e it : list2) {
                    Intrinsics.c(it, "it");
                    S s6 = (S) linkedHashMap.get(jc.g.y(nameResolver, it.f56242c));
                    if (s6 != null) {
                        C5435f y6 = jc.g.y(nameResolver, it.f56242c);
                        AbstractC0744z type = s6.getType();
                        Intrinsics.c(type, "parameter.type");
                        C4985d c4985d = it.f56243d;
                        Intrinsics.c(c4985d, "proto.value");
                        Ek.g R02 = R0(type, c4985d, nameResolver);
                        r5 = G0(R02, type, c4985d) ? R02 : null;
                        if (r5 == null) {
                            String message = "Unexpected argument value: actual type " + c4985d.f56215c + " != expected type " + type;
                            Intrinsics.d(message, "message");
                            r5 = new Ek.j(message);
                        }
                        r5 = new Pair(y6, r5);
                    }
                    if (r5 != null) {
                        arrayList.add(r5);
                    }
                }
                map = y.x(arrayList);
                return new C1531c(f6.m(), map, InterfaceC1170N.f20014i0);
            }
        }
        map = t.f50853a;
        return new C1531c(f6.m(), map, InterfaceC1170N.f20014i0);
    }

    @Override // Rk.b
    public boolean F(Tk.f fVar) {
        return Rk.g.y(fVar);
    }

    @Override // Rk.b
    public void G(Tk.d dVar) {
        Rk.g.L(dVar);
    }

    public boolean G0(Ek.g gVar, AbstractC0744z abstractC0744z, C4985d c4985d) {
        InterfaceC1206y interfaceC1206y = (InterfaceC1206y) this.f18534a;
        EnumC4984c enumC4984c = c4985d.f56215c;
        int i10 = enumC4984c == null ? -1 : AbstractC0602b.f10361a[enumC4984c.ordinal()];
        if (i10 == 10) {
            InterfaceC1188g j10 = abstractC0744z.x().j();
            InterfaceC1186e interfaceC1186e = j10 instanceof InterfaceC1186e ? (InterfaceC1186e) j10 : null;
            if (interfaceC1186e == null) {
                return true;
            }
            C5435f c5435f = Xj.h.f18399e;
            return Xj.h.b(interfaceC1186e, Xj.m.f18440P);
        }
        if (i10 != 13) {
            return Intrinsics.areEqual(gVar.a(interfaceC1206y), abstractC0744z);
        }
        if (gVar instanceof Ek.b) {
            Object obj = ((Ek.b) gVar).f4298a;
            if (((List) obj).size() == c4985d.f56223k.size()) {
                AbstractC0744z f6 = interfaceC1206y.i().f(abstractC0744z);
                Iterable N4 = CollectionsKt.N((Collection) obj);
                if ((N4 instanceof Collection) && ((Collection) N4).isEmpty()) {
                    return true;
                }
                Iterator it = N4.iterator();
                while (((Qj.f) it).f12962c) {
                    int nextInt = ((x) it).nextInt();
                    Ek.g gVar2 = (Ek.g) ((List) obj).get(nextInt);
                    C4985d c4985d2 = (C4985d) c4985d.f56223k.get(nextInt);
                    Intrinsics.c(c4985d2, "value.getArrayElement(i)");
                    if (!G0(gVar2, f6, c4985d2)) {
                        return false;
                    }
                }
                return true;
            }
        }
        throw new IllegalStateException(("Deserialized ArrayValue should have the same number of elements as the original array value: " + gVar).toString());
    }

    @Override // Rk.b
    public F H(Tk.c cVar) {
        F Y10;
        Intrinsics.d(cVar, "<this>");
        AbstractC0738t g8 = Rk.g.g(cVar);
        if (g8 != null && (Y10 = Rk.g.Y(g8)) != null) {
            return Y10;
        }
        F h6 = Rk.g.h(cVar);
        Intrinsics.checkNotNull(h6);
        return h6;
    }

    public e0 H0(C4536a c4536a) {
        e0 b0;
        F f6 = c4536a.f53590f;
        return (f6 == null || (b0 = Ol.l.b0(f6)) == null) ? (Sk.f) ((Lazy) this.f18534a).getValue() : b0;
    }

    @Override // Rk.b
    public boolean I(Tk.d dVar) {
        Intrinsics.d(dVar, "<this>");
        return Rk.g.y(Rk.g.W(dVar));
    }

    public AbstractC0744z I0(InterfaceC1173Q typeParameter, C4536a typeAttr) {
        Intrinsics.d(typeParameter, "typeParameter");
        Intrinsics.d(typeAttr, "typeAttr");
        return (AbstractC0744z) ((Pk.e) this.f18535b).invoke(new T(typeParameter, typeAttr));
    }

    @Override // Rk.b
    public V J(Tk.c cVar) {
        return Rk.g.i(cVar);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    public InputMethodManager J0() {
        return (InputMethodManager) this.f18535b.getValue();
    }

    @Override // Rk.b
    public C0735p K(Tk.d dVar) {
        return Rk.g.f(dVar);
    }

    public M K0() {
        return (M) ((H0) ((InterfaceC3475b0) this.f18535b)).getValue();
    }

    @Override // Km.g
    public void L(boolean z5) {
        ((MediaPlayer) this.f18535b).setLooping(z5);
    }

    public synchronized List L0(String str) {
        List list;
        try {
            if (!((ArrayList) this.f18534a).contains(str)) {
                ((ArrayList) this.f18534a).add(str);
            }
            list = (List) ((HashMap) this.f18535b).get(str);
            if (list == null) {
                list = new ArrayList();
                ((HashMap) this.f18535b).put(str, list);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return list;
    }

    @Override // Rk.b
    public boolean M(Tk.f fVar) {
        return Rk.g.x(fVar);
    }

    public p M0(Context context, com.bumptech.glide.b bVar, androidx.lifecycle.r rVar, k0 k0Var, boolean z5) {
        Y6.m.a();
        Y6.m.a();
        HashMap hashMap = (HashMap) this.f18534a;
        p pVar = (p) hashMap.get(rVar);
        if (pVar != null) {
            return pVar;
        }
        R6.h hVar = new R6.h(rVar);
        E e10 = (E) this.f18535b;
        E e11 = new E(this, k0Var);
        e10.getClass();
        p pVar2 = new p(bVar, hVar, e11, context);
        hashMap.put(rVar, pVar2);
        hVar.e(new R6.j(this, rVar));
        if (z5) {
            pVar2.onStart();
        }
        return pVar2;
    }

    @Override // Em.InterfaceC0304i
    public void N(InterfaceC0301f interfaceC0301f, Em.V v10) {
        ((C0311p) this.f18535b).f4453a.execute(new Ch.b(this, (InterfaceC0304i) this.f18534a, v10, 1));
    }

    public synchronized ArrayList N0(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.f18534a).iterator();
        while (it.hasNext()) {
            List<T6.c> list = (List) ((HashMap) this.f18535b).get((String) it.next());
            if (list != null) {
                for (T6.c cVar : list) {
                    if ((cVar.f15664a.isAssignableFrom(cls) && cls2.isAssignableFrom(cVar.f15665b)) && !arrayList.contains(cVar.f15665b)) {
                        arrayList.add(cVar.f15665b);
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // Rk.b
    public Rk.i O(Tk.b bVar) {
        return Rk.g.X(bVar);
    }

    public String O0(C6.f fVar) {
        String str;
        synchronized (((W0) this.f18534a)) {
            str = (String) ((W0) this.f18534a).c(fVar);
        }
        if (str == null) {
            G6.h hVar = (G6.h) ((com.google.android.gms.auth.api.signin.internal.i) this.f18535b).b();
            try {
                fVar.b(hVar.f5573a);
                byte[] digest = hVar.f5573a.digest();
                char[] cArr = Y6.m.f18684b;
                synchronized (cArr) {
                    for (int i10 = 0; i10 < digest.length; i10++) {
                        byte b7 = digest[i10];
                        int i11 = i10 * 2;
                        char[] cArr2 = Y6.m.f18683a;
                        cArr[i11] = cArr2[(b7 & 255) >>> 4];
                        cArr[i11 + 1] = cArr2[b7 & 15];
                    }
                    str = new String(cArr);
                }
            } finally {
                ((com.google.android.gms.auth.api.signin.internal.i) this.f18535b).a(hVar);
            }
        }
        synchronized (((W0) this.f18534a)) {
            ((W0) this.f18534a).f(fVar, str);
        }
        return str;
    }

    @Override // Rk.b
    public void P(Tk.d dVar) {
        Rk.g.M(dVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x01c1, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void P0(android.content.Context r10, org.xmlpull.v1.XmlPullParser r11) {
        /*
            Method dump skipped, instructions count: 510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.i.P0(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    @Override // Rk.b
    public boolean Q(Tk.f fVar) {
        return Rk.g.A(fVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03ff A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x03f0  */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v13 */
    /* JADX WARN: Type inference failed for: r20v14 */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r20v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Q0(java.lang.String r39, java.util.ArrayList r40) {
        /*
            Method dump skipped, instructions count: 1736
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.i.Q0(java.lang.String, java.util.ArrayList):void");
    }

    @Override // Rk.b
    public F R(Tk.c cVar) {
        F N4;
        Intrinsics.d(cVar, "<this>");
        AbstractC0738t g8 = Rk.g.g(cVar);
        if (g8 != null && (N4 = Rk.g.N(g8)) != null) {
            return N4;
        }
        F h6 = Rk.g.h(cVar);
        Intrinsics.checkNotNull(h6);
        return h6;
    }

    public Ek.g R0(AbstractC0744z abstractC0744z, C4985d value, InterfaceC5126e nameResolver) {
        int collectionSizeOrDefault;
        Intrinsics.d(value, "value");
        Intrinsics.d(nameResolver, "nameResolver");
        boolean booleanValue = AbstractC5125d.f57102M.e(value.m).booleanValue();
        EnumC4984c enumC4984c = value.f56215c;
        switch (enumC4984c == null ? -1 : AbstractC0602b.f10361a[enumC4984c.ordinal()]) {
            case 1:
                byte b7 = (byte) value.f56216d;
                return booleanValue ? new Ek.y(b7) : new Ek.d(b7);
            case 2:
                return new Ek.e(Character.valueOf((char) value.f56216d));
            case 3:
                short s6 = (short) value.f56216d;
                return booleanValue ? new Ek.y(s6) : new v(s6);
            case 4:
                int i10 = (int) value.f56216d;
                return booleanValue ? new Ek.y(i10) : new Ek.k(i10);
            case 5:
                long j10 = value.f56216d;
                return booleanValue ? new Ek.y(j10) : new Ek.t(j10);
            case 6:
                return new Ek.c(value.f56217e);
            case 7:
                return new Ek.c(value.f56218f);
            case 8:
                return new Ek.c(Boolean.valueOf(value.f56216d != 0));
            case 9:
                return new w(nameResolver.getString(value.f56219g));
            case 10:
                return new Ek.s(jc.g.w(nameResolver, value.f56220h), value.f56224l);
            case 11:
                return new Ek.i(jc.g.w(nameResolver, value.f56220h), jc.g.y(nameResolver, value.f56221i));
            case 12:
                C4988g c4988g = value.f56222j;
                Intrinsics.c(c4988g, "value.annotation");
                return new Ek.a((Object) E0(c4988g, nameResolver));
            case 13:
                List list = value.f56223k;
                Intrinsics.c(list, "value.arrayElementList");
                List<C4985d> list2 = list;
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
                ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
                for (C4985d it : list2) {
                    F e10 = ((InterfaceC1206y) this.f18534a).i().e();
                    Intrinsics.c(it, "it");
                    arrayList.add(R0(e10, it, nameResolver));
                }
                return new Ek.x(arrayList, abstractC0744z);
            default:
                throw new IllegalStateException(("Unsupported annotation argument type: " + value.f56215c + " (expected " + abstractC0744z + ')').toString());
        }
    }

    @Override // Rk.b
    public boolean S(InterfaceC1173Q interfaceC1173Q, Tk.f fVar) {
        return Rk.g.v(interfaceC1173Q, fVar);
    }

    public void S0(List list) {
        if (list == null) {
            throw new NullPointerException("Null files");
        }
        this.f18534a = list;
    }

    @Override // Em.InterfaceC0304i
    public void T(InterfaceC0301f interfaceC0301f, Throwable th2) {
        ((C0311p) this.f18535b).f4453a.execute(new Ch.b(this, (InterfaceC0304i) this.f18534a, th2, 2));
    }

    public void T0(String str) {
        this.f18535b = str;
    }

    @Override // Rk.b
    public void U(Tk.d dVar, Tk.f fVar) {
    }

    public C0208a U0() {
        File file = (File) this.f18535b;
        File file2 = (File) this.f18534a;
        if (file2.exists()) {
            if (file.exists()) {
                file2.delete();
            } else if (!file2.renameTo(file)) {
                AbstractC0209b.g("AtomicFile", "Couldn't rename file " + file2 + " to backup file " + file);
            }
        }
        try {
            return new C0208a(file2);
        } catch (FileNotFoundException e10) {
            File parentFile = file2.getParentFile();
            if (parentFile == null || !parentFile.mkdirs()) {
                throw new IOException("Couldn't create " + file2, e10);
            }
            try {
                return new C0208a(file2);
            } catch (FileNotFoundException e11) {
                throw new IOException("Couldn't create " + file2, e11);
            }
        }
    }

    @Override // Rk.b
    public boolean V(Tk.f fVar) {
        return Rk.g.G(fVar);
    }

    public C5226j V0(a0 a0Var, List list, C4536a c4536a) {
        e0 e0Var;
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        int collectionSizeOrDefault3;
        C5226j c5226j = new C5226j();
        Iterator it = list.iterator();
        if (it.hasNext()) {
            AbstractC0744z abstractC0744z = (AbstractC0744z) it.next();
            InterfaceC1188g j10 = abstractC0744z.x().j();
            if (j10 instanceof InterfaceC1186e) {
                Set set = c4536a.f53589e;
                e0 A9 = abstractC0744z.A();
                if (A9 instanceof AbstractC0738t) {
                    AbstractC0738t abstractC0738t = (AbstractC0738t) A9;
                    F f6 = abstractC0738t.f13054b;
                    if (!f6.x().getParameters().isEmpty() && f6.x().j() != null) {
                        List parameters = f6.x().getParameters();
                        Intrinsics.c(parameters, "constructor.parameters");
                        List<InterfaceC1173Q> list2 = parameters;
                        collectionSizeOrDefault3 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
                        ArrayList arrayList = new ArrayList(collectionSizeOrDefault3);
                        for (InterfaceC1173Q interfaceC1173Q : list2) {
                            U u = (U) CollectionsKt.P(interfaceC1173Q.getIndex(), abstractC0744z.t());
                            boolean z5 = set != null && set.contains(interfaceC1173Q);
                            if (u != null && !z5) {
                                X f10 = a0Var.f();
                                AbstractC0744z b7 = u.b();
                                Intrinsics.c(b7, "argument.type");
                                if (f10.d(b7) != null) {
                                    arrayList.add(u);
                                }
                            }
                            u = new K(interfaceC1173Q);
                            arrayList.add(u);
                        }
                        f6 = AbstractC0722c.q(f6, arrayList, null, 2);
                    }
                    F f11 = abstractC0738t.f13055c;
                    if (!f11.x().getParameters().isEmpty() && f11.x().j() != null) {
                        List parameters2 = f11.x().getParameters();
                        Intrinsics.c(parameters2, "constructor.parameters");
                        List<InterfaceC1173Q> list3 = parameters2;
                        collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10);
                        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault2);
                        for (InterfaceC1173Q interfaceC1173Q2 : list3) {
                            U u6 = (U) CollectionsKt.P(interfaceC1173Q2.getIndex(), abstractC0744z.t());
                            boolean z6 = set != null && set.contains(interfaceC1173Q2);
                            if (u6 != null && !z6) {
                                X f12 = a0Var.f();
                                AbstractC0744z b8 = u6.b();
                                Intrinsics.c(b8, "argument.type");
                                if (f12.d(b8) != null) {
                                    arrayList2.add(u6);
                                }
                            }
                            u6 = new K(interfaceC1173Q2);
                            arrayList2.add(u6);
                        }
                        f11 = AbstractC0722c.q(f11, arrayList2, null, 2);
                    }
                    e0Var = C.a(f6, f11);
                } else {
                    if (!(A9 instanceof F)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    F f13 = (F) A9;
                    if (f13.x().getParameters().isEmpty() || f13.x().j() == null) {
                        e0Var = f13;
                    } else {
                        List parameters3 = f13.x().getParameters();
                        Intrinsics.c(parameters3, "constructor.parameters");
                        List<InterfaceC1173Q> list4 = parameters3;
                        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10);
                        ArrayList arrayList3 = new ArrayList(collectionSizeOrDefault);
                        for (InterfaceC1173Q interfaceC1173Q3 : list4) {
                            U u10 = (U) CollectionsKt.P(interfaceC1173Q3.getIndex(), abstractC0744z.t());
                            boolean z10 = set != null && set.contains(interfaceC1173Q3);
                            if (u10 != null && !z10) {
                                X f14 = a0Var.f();
                                AbstractC0744z b10 = u10.b();
                                Intrinsics.c(b10, "argument.type");
                                if (f14.d(b10) != null) {
                                    arrayList3.add(u10);
                                }
                            }
                            u10 = new K(interfaceC1173Q3);
                            arrayList3.add(u10);
                        }
                        e0Var = AbstractC0722c.q(f13, arrayList3, null, 2);
                    }
                }
                c5226j.add(a0Var.g(3, AbstractC0722c.h(e0Var, A9)));
            } else if (j10 instanceof InterfaceC1173Q) {
                Set set2 = c4536a.f53589e;
                if (set2 == null || !set2.contains(j10)) {
                    List upperBounds = ((InterfaceC1173Q) j10).getUpperBounds();
                    Intrinsics.c(upperBounds, "declaration.upperBounds");
                    c5226j.addAll(V0(a0Var, upperBounds, c4536a));
                } else {
                    c5226j.add(H0(c4536a));
                }
            }
        }
        return kotlin.collections.o.b(c5226j);
    }

    @Override // Rk.b
    public boolean W(Tk.f fVar) {
        return Rk.g.z(fVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0039, code lost:
    
        if (r5 == null) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public N8.c W0(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.i.W0(java.lang.Object):N8.c");
    }

    @Override // Rk.b
    public U X(Dk.b bVar) {
        return Rk.g.T(bVar);
    }

    public void X0(int i10, C0111h c0111h) {
        Iterator it = (Iterator) this.f18534a;
        while (true) {
            Map.Entry entry = (Map.Entry) this.f18535b;
            if (entry == null || ((C0118o) entry.getKey()).f935a >= i10) {
                return;
            }
            C0118o c0118o = (C0118o) ((Map.Entry) this.f18535b).getKey();
            Object value = ((Map.Entry) this.f18535b).getValue();
            C0114k c0114k = C0114k.f928c;
            Ak.T t9 = c0118o.f936b;
            int i11 = c0118o.f935a;
            if (c0118o.f937c) {
                for (Object obj : (List) value) {
                    if (t9 == Ak.T.f884e) {
                        c0111h.N(i11, 3);
                        ((AbstractC0105b) obj).d(c0111h);
                        c0111h.N(i11, 4);
                    } else {
                        c0111h.N(i11, t9.f889b);
                        C0114k.k(c0111h, t9, obj);
                    }
                }
            } else if (t9 == Ak.T.f884e) {
                c0111h.N(i11, 3);
                ((AbstractC0105b) value).d(c0111h);
                c0111h.N(i11, 4);
            } else {
                c0111h.N(i11, t9.f889b);
                C0114k.k(c0111h, t9, value);
            }
            if (it.hasNext()) {
                this.f18535b = (Map.Entry) it.next();
            } else {
                this.f18535b = null;
            }
        }
    }

    @Override // Rk.b
    public boolean Y(Tk.b bVar) {
        return Rk.g.J(bVar);
    }

    @Override // Rk.b
    public int Z(Tk.c cVar) {
        return Rk.g.c(cVar);
    }

    @Override // Km.g
    public void a() {
        ((MediaPlayer) this.f18535b).prepareAsync();
    }

    @Override // Rk.b
    public Q a0(Tk.d dVar) {
        return Rk.g.W(dVar);
    }

    @Override // Rk.b
    public F b(Tk.d dVar, boolean z5) {
        return Rk.g.Z(dVar, z5);
    }

    @Override // Rk.b
    public F b0(Tk.d dVar) {
        return Rk.g.j(dVar);
    }

    @Override // Rk.b
    public Rk.a c(Tk.d dVar) {
        return Rk.g.U(this, dVar);
    }

    @Override // Rk.b
    public int c0(Tk.f fVar) {
        return Rk.g.R(fVar);
    }

    @Override // Qd.l
    public void d(Qd.k kVar, int i10) {
        int[] iArr = (int[]) this.f18535b;
        try {
            kVar.read((byte[]) this.f18534a, iArr[0], i10);
            iArr[0] = iArr[0] + i10;
        } finally {
            kVar.close();
        }
    }

    @Override // Rk.b
    public Tk.e d0(Tk.d dVar) {
        return Rk.g.d(dVar);
    }

    @Override // Rk.b
    public boolean e(Tk.f fVar) {
        return Rk.g.E(fVar);
    }

    @Override // Rk.b
    public boolean e0(Tk.d dVar, Tk.d dVar2) {
        return Rk.g.w(dVar, dVar2);
    }

    @Override // Rk.b
    public U f(Tk.c cVar, int i10) {
        return Rk.g.p(cVar, i10);
    }

    @Override // Rk.b
    public Collection f0(Tk.f fVar) {
        return Rk.g.V(fVar);
    }

    @Override // Rk.b
    public Q g(Tk.c cVar) {
        Intrinsics.d(cVar, "<this>");
        F h6 = Rk.g.h(cVar);
        if (h6 == null) {
            h6 = R(cVar);
        }
        return Rk.g.W(h6);
    }

    @Override // Rk.b
    public boolean g0(Tk.c receiver) {
        Intrinsics.d(receiver, "$receiver");
        return receiver instanceof C4734f;
    }

    @Override // Km.g
    public Integer getCurrentPosition() {
        return Integer.valueOf(((MediaPlayer) this.f18535b).getCurrentPosition());
    }

    @Override // Km.g
    public Integer getDuration() {
        Integer valueOf = Integer.valueOf(((MediaPlayer) this.f18535b).getDuration());
        if (valueOf.intValue() == -1) {
            return null;
        }
        return valueOf;
    }

    @Override // Rk.b
    public U h(Tk.d dVar, int i10) {
        Intrinsics.d(dVar, "<this>");
        if (i10 < 0 || i10 >= Rk.g.c(dVar)) {
            return null;
        }
        return Rk.g.p(dVar, i10);
    }

    @Override // Rk.b
    public e0 h0(U u) {
        return Rk.g.r(u);
    }

    @Override // Rk.b
    public Tk.c i(Tk.c cVar) {
        return Rk.g.a0(this, cVar);
    }

    @Override // L6.n
    public void i0(F6.a aVar, Bitmap bitmap) {
        IOException iOException = ((Y6.f) this.f18535b).f18673b;
        if (iOException != null) {
            if (bitmap == null) {
                throw iOException;
            }
            aVar.d(bitmap);
            throw iOException;
        }
    }

    @Override // Rk.b
    public int j(Tk.b bVar) {
        return Rk.g.k(bVar);
    }

    @Override // Km.g
    public void j0(float f6, float f10) {
        ((MediaPlayer) this.f18535b).setVolume(f6, f10);
    }

    @Override // Rk.b
    public boolean k(Tk.f fVar) {
        return Rk.g.D(fVar);
    }

    @Override // Rk.b
    public boolean k0(Tk.d dVar) {
        return Rk.g.F(dVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Rk.b
    public U l(Tk.e eVar, int i10) {
        Intrinsics.d(eVar, "<this>");
        if (eVar instanceof Tk.d) {
            return Rk.g.p((Tk.c) eVar, i10);
        }
        if (eVar instanceof Tk.a) {
            E e10 = ((Tk.a) eVar).get(i10);
            Intrinsics.c(e10, "get(index)");
            return (U) e10;
        }
        throw new IllegalStateException(("unknown type argument list type: " + eVar + ", " + kotlin.jvm.internal.w.f50902a.b(eVar.getClass())).toString());
    }

    @Override // Rk.b
    public AbstractC0738t l0(Tk.c cVar) {
        return Rk.g.g(cVar);
    }

    @Override // Rk.b
    public boolean m(U u) {
        return Rk.g.K(u);
    }

    @Override // L6.n
    public void m0() {
        L6.x xVar = (L6.x) this.f18534a;
        synchronized (xVar) {
            xVar.f9789c = xVar.f9787a.length;
        }
    }

    @Override // Rk.b
    public F n(AbstractC0738t abstractC0738t) {
        return Rk.g.N(abstractC0738t);
    }

    @Override // Rk.b
    public Collection n0(Tk.d dVar) {
        return Rk.g.S(this, dVar);
    }

    @Override // Rk.b
    public Tk.d o(Tk.d dVar) {
        F Q7;
        Intrinsics.d(dVar, "<this>");
        C0735p f6 = Rk.g.f(dVar);
        return (f6 == null || (Q7 = Rk.g.Q(f6)) == null) ? dVar : Q7;
    }

    @Override // Rk.b
    public boolean o0(e0 e0Var) {
        Intrinsics.d(e0Var, "<this>");
        return Rk.g.F(R(e0Var)) != Rk.g.F(H(e0Var));
    }

    @Override // Rk.b
    public e0 p(Tk.b bVar) {
        return Rk.g.O(bVar);
    }

    @Override // Km.g
    public void p0(Lm.c source) {
        Intrinsics.d(source, "source");
        reset();
        source.a((MediaPlayer) this.f18535b);
    }

    @Override // Km.g
    public void pause() {
        ((MediaPlayer) this.f18535b).pause();
    }

    @Override // Rk.b
    public int q(U u) {
        return Rk.g.t(u);
    }

    @Override // Rk.b
    public boolean q0(Tk.f c12, Tk.f c2) {
        Intrinsics.d(c12, "c1");
        Intrinsics.d(c2, "c2");
        if (!(c12 instanceof Q)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (!(c2 instanceof Q)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (Rk.g.b(c12, c2)) {
            return true;
        }
        Q q5 = (Q) c12;
        Q q10 = (Q) c2;
        Map map = (Map) this.f18534a;
        if (((Rk.c) this.f18535b).b(q5, q10)) {
            return true;
        }
        if (map == null) {
            return false;
        }
        Q q11 = (Q) map.get(q5);
        Q q12 = (Q) map.get(q10);
        if (q11 == null || !Intrinsics.areEqual(q11, q10)) {
            return q12 != null && Intrinsics.areEqual(q12, q5);
        }
        return true;
    }

    @Override // tc.InterfaceC4873i
    public Task r(Object obj) {
        Wd.c cVar = (Wd.c) obj;
        Od.j jVar = (Od.j) this.f18535b;
        Od.l lVar = (Od.l) jVar.f11321g;
        if (cVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return I.Y0(null);
        }
        return I.W1(Arrays.asList(Od.l.a(lVar), lVar.m.v(jVar.f11316b ? (String) this.f18534a : null, lVar.f11329e.f12446a)));
    }

    @Override // Rk.b
    public F r0(AbstractC0738t abstractC0738t) {
        return Rk.g.Y(abstractC0738t);
    }

    @Override // Km.g
    public void release() {
        MediaPlayer mediaPlayer = (MediaPlayer) this.f18535b;
        mediaPlayer.reset();
        mediaPlayer.release();
    }

    @Override // Km.g
    public void reset() {
        ((MediaPlayer) this.f18535b).reset();
    }

    @Override // Rk.b
    public int s(Tk.e eVar) {
        Intrinsics.d(eVar, "<this>");
        if (eVar instanceof Tk.d) {
            return Rk.g.c((Tk.c) eVar);
        }
        if (eVar instanceof Tk.a) {
            return ((Tk.a) eVar).size();
        }
        throw new IllegalStateException(("unknown type argument list type: " + eVar + ", " + kotlin.jvm.internal.w.f50902a.b(eVar.getClass())).toString());
    }

    @Override // Rk.b
    public e0 s0(Tk.c cVar) {
        return Rk.g.P(cVar);
    }

    @Override // Km.g
    public void seekTo(int i10) {
        ((MediaPlayer) this.f18535b).seekTo(i10);
    }

    @Override // Km.g
    public void start() {
        y0(((Km.m) this.f18534a).f9393i);
    }

    @Override // Km.g
    public void stop() {
        ((MediaPlayer) this.f18535b).stop();
    }

    @Override // Rk.b
    public boolean t(Tk.d dVar) {
        return Rk.g.B(dVar);
    }

    @Override // Rk.b
    public boolean t0(Tk.d dVar) {
        Intrinsics.d(dVar, "<this>");
        F h6 = Rk.g.h(dVar);
        return (h6 != null ? Rk.g.e(this, h6) : null) != null;
    }

    @Override // Rk.b
    public F u(Tk.c cVar) {
        return Rk.g.h(cVar);
    }

    @Override // Km.g
    public void u0(Jm.a aVar) {
        MediaPlayer player = (MediaPlayer) this.f18535b;
        Intrinsics.d(player, "player");
        player.setAudioAttributes(aVar.a());
        if (aVar.f8627b) {
            Context context = ((Km.m) this.f18534a).f9385a.f8635b;
            if (context == null) {
                Intrinsics.k("context");
                throw null;
            }
            Context applicationContext = context.getApplicationContext();
            Intrinsics.c(applicationContext, "getApplicationContext(...)");
            player.setWakeMode(applicationContext, 1);
        }
    }

    @Override // Rk.b
    public InterfaceC1173Q v(Tk.f fVar, int i10) {
        return Rk.g.q(fVar, i10);
    }

    @Override // Rk.b
    public e0 v0(Tk.d dVar, Tk.d dVar2) {
        return Rk.g.m(this, dVar, dVar2);
    }

    @Override // Rk.b
    public boolean w(Tk.c cVar) {
        Intrinsics.d(cVar, "<this>");
        F h6 = Rk.g.h(cVar);
        return (h6 != null ? Rk.g.f(h6) : null) != null;
    }

    @Override // R2.s
    public r w0(R2.o oVar, R2.l lVar) {
        return new V2.r(0, ((s) this.f18534a).w0(oVar, lVar), (List) this.f18535b);
    }

    @Override // Rk.b
    public F x(C0735p c0735p) {
        return Rk.g.Q(c0735p);
    }

    @Override // Km.g
    public boolean x0() {
        Integer duration = getDuration();
        return duration == null || duration.intValue() == 0;
    }

    @Override // Rk.b
    public int y(InterfaceC1173Q receiver) {
        Intrinsics.d(receiver, "$receiver");
        int X10 = receiver.X();
        AbstractC3533l.z(X10, "this.variance");
        return AbstractC2093y.l(X10);
    }

    @Override // Km.g
    public void y0(float f6) {
        MediaPlayer mediaPlayer = (MediaPlayer) this.f18535b;
        mediaPlayer.setPlaybackParams(mediaPlayer.getPlaybackParams().setSpeed(f6));
    }

    @Override // Rk.b
    public e0 z(ArrayList arrayList) {
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        F f6;
        int size = arrayList.size();
        if (size == 0) {
            throw new IllegalStateException("Expected some types");
        }
        if (size == 1) {
            return (e0) CollectionsKt.r0(arrayList);
        }
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        Iterator it = arrayList.iterator();
        boolean z5 = false;
        boolean z6 = false;
        while (it.hasNext()) {
            e0 e0Var = (e0) it.next();
            z5 = z5 || AbstractC0722c.j(e0Var);
            if (e0Var instanceof F) {
                f6 = (F) e0Var;
            } else {
                if (!(e0Var instanceof AbstractC0738t)) {
                    throw new NoWhenBranchMatchedException();
                }
                f6 = ((AbstractC0738t) e0Var).f13054b;
                z6 = true;
            }
            arrayList2.add(f6);
        }
        if (z5) {
            return Sk.i.c(Sk.h.INTERSECTION_OF_ERROR_TYPES, arrayList.toString());
        }
        u uVar = u.f14615a;
        if (!z6) {
            return uVar.b(arrayList2);
        }
        collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
        ArrayList arrayList3 = new ArrayList(collectionSizeOrDefault2);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add(AbstractC0722c.z((e0) it2.next()));
        }
        return C.a(uVar.b(arrayList2), uVar.b(arrayList3));
    }

    @Override // Rk.b
    public Tk.b z0(Tk.d dVar) {
        return Rk.g.e(this, dVar);
    }

    public /* synthetic */ i(Object obj, Object obj2, boolean z5) {
        this.f18534a = obj;
        this.f18535b = obj2;
    }

    public i(HashMap hashMap, Rk.c equalityAxioms) {
        Intrinsics.d(equalityAxioms, "equalityAxioms");
        this.f18534a = hashMap;
        this.f18535b = equalityAxioms;
    }

    public i(C4430a c4430a) {
        Pk.l lVar = new Pk.l("Type parameter upper bound erasure results");
        this.f18534a = LazyKt.lazy(new D(18, this));
        this.f18535b = lVar.c(new P(13, this));
    }

    public i(InterfaceC1206y module, V0 notFoundClasses) {
        Intrinsics.d(module, "module");
        Intrinsics.d(notFoundClasses, "notFoundClasses");
        this.f18534a = module;
        this.f18535b = notFoundClasses;
    }

    public i(int i10) {
        switch (i10) {
            case 10:
                this.f18534a = new W0(1000L);
                this.f18535b = Z6.c.a(10, new E6.v(10));
                break;
            case 20:
                this.f18534a = Executors.newSingleThreadScheduledExecutor();
                this.f18535b = new HashMap();
                break;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                break;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                this.f18534a = new j0.e(new LayoutNode[16]);
                break;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                this.f18534a = new j0.e(new Reference[16]);
                this.f18535b = new ReferenceQueue();
                break;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                this.f18534a = new ArrayList();
                this.f18535b = new HashMap();
                break;
            default:
                this.f18535b = new float[64];
                break;
        }
    }

    public i(View view) {
        this.f18534a = view;
        this.f18535b = LazyKt.a(kotlin.j.f50884b, new U.m(15, this));
    }

    public i(AbstractC0117n abstractC0117n) {
        Iterator it = ((J) abstractC0117n.f934a.f929a.entrySet()).iterator();
        this.f18534a = it;
        if (it.hasNext()) {
            this.f18535b = (Map.Entry) it.next();
        }
    }

    public i(l0 l0Var, int[] iArr) {
        this.f18534a = hd.J.D(l0Var);
        this.f18535b = iArr;
    }
}
