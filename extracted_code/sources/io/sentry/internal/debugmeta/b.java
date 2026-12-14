package io.sentry.internal.debugmeta;

import A.AbstractC0032a;
import A.P;
import A0.F;
import Ak.AbstractC0105b;
import B.V0;
import C2.y;
import C6.l;
import E6.E;
import Eb.o;
import Eb.p;
import F6.h;
import Fi.N;
import Gl.C0405b;
import Gl.InterfaceC0408e;
import Kl.j;
import L.C0573p;
import L6.C0576b;
import L6.C0577c;
import Mk.InterfaceC0601a;
import Mk.t;
import Mk.v;
import N1.d;
import Na.T;
import P2.u;
import Q0.p0;
import Q0.q0;
import Qk.AbstractC0744z;
import Qk.M;
import R1.C0766k0;
import R3.x;
import Rh.B;
import Rj.InterfaceC0848d;
import Sh.c;
import T0.C0919o;
import T0.InterfaceC0916m0;
import Tc.e;
import Y6.g;
import ak.InterfaceC1206y;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.WindowInsetsAnimation;
import androidx.room.I;
import com.facebook.login.LoginClient;
import com.facebook.login.WebViewLoginMethodHandler;
import com.google.android.gms.tasks.Task;
import com.huawei.hms.adapter.internal.AvailableCode;
import g0.AbstractC3328c;
import h1.AbstractC3533l;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import k3.i;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import md.J;
import md.K;
import oi.C4526b;
import r2.AbstractC4687a;
import rh.C4724c;
import rh.InterfaceC4723b;
import rh.InterfaceC4725d;
import tc.C4874j;
import tc.InterfaceC4867c;
import tc.InterfaceC4873i;
import uk.C4985d;
import uk.C4988g;
import uk.C4993l;
import uk.C5000t;
import uk.C5005y;
import uk.G;
import uk.Q;
import uk.W;
import uk.Z;
import wk.InterfaceC5126e;
import y.AbstractC5256N;
import y.C5247E;
import y.C5249G;
import y.C5263f;
import yl.k;

/* loaded from: classes.dex */
public final class b implements IDebugMetaLoader, InterfaceC4723b, InterfaceC4867c, q0, l, InterfaceC0601a, InterfaceC4873i, J, i, c, InterfaceC0916m0, InterfaceC0408e, T {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49151a;

    /* renamed from: b, reason: collision with root package name */
    public Object f49152b;

    /* renamed from: c, reason: collision with root package name */
    public Object f49153c;

    public /* synthetic */ b(int i10, Object obj, Object obj2) {
        this.f49151a = i10;
        this.f49152b = obj;
        this.f49153c = obj2;
    }

    public static M E(List attributes) {
        Intrinsics.d(attributes, "attributes");
        return attributes.isEmpty() ? M.f12995c : new M(attributes);
    }

    public void A(String name, String str) {
        Intrinsics.d(name, "name");
        ((ArrayList) this.f49152b).add(C0405b.b(name, 0, 0, 91, " \"':;<=>@[]^`{}|/\\?#&!$(),~"));
        ((ArrayList) this.f49153c).add(C0405b.b(str, 0, 0, 91, " \"':;<=>@[]^`{}|/\\?#&!$(),~"));
    }

    public void B(String name, String str) {
        Intrinsics.d(name, "name");
        ((ArrayList) this.f49152b).add(C0405b.b(name, 0, 0, 83, " \"':;<=>@[]^`{}|/\\?#&!$(),~"));
        ((ArrayList) this.f49153c).add(C0405b.b(str, 0, 0, 83, " \"':;<=>@[]^`{}|/\\?#&!$(),~"));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object C(Ci.c r5, Cj.c r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof Ci.f
            if (r0 == 0) goto L13
            r0 = r6
            Ci.f r0 = (Ci.f) r0
            int r1 = r0.f2757l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2757l = r1
            goto L18
        L13:
            Ci.f r0 = new Ci.f
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f2755j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f2757l
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r6)
            goto L58
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.a(r6)
            Aj.k r6 = r5.getCoroutineContext()
            dl.o0 r2 = dl.C3059o0.f43021a
            Aj.i r6 = r6.get(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            dl.u r6 = (dl.InterfaceC3068u) r6
            dl.r0 r6 = (dl.C3064r0) r6
            r6.h0()
            io.ktor.utils.io.t r5 = r5.c()     // Catch: java.lang.Throwable -> L4f
            io.ktor.utils.io.J.b(r5)     // Catch: java.lang.Throwable -> L4f
        L4f:
            r0.f2757l = r3
            java.lang.Object r5 = r6.p(r0)
            if (r5 != r1) goto L58
            return r1
        L58:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.internal.debugmeta.b.C(Ci.c, Cj.c):java.lang.Object");
    }

    public void D() {
        this.f49152b = null;
        this.f49153c = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0087 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0088 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object F(Cj.c r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof Ci.g
            if (r0 == 0) goto L13
            r0 = r7
            Ci.g r0 = (Ci.g) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            Ci.g r0 = new Ci.g
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f2759k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L49
            if (r2 == r5) goto L45
            if (r2 == r4) goto L3d
            if (r2 != r3) goto L35
            dl.G r0 = r0.f2758j
            Ci.c r0 = (Ci.c) r0
            kotlin.ResultKt.a(r7)     // Catch: java.util.concurrent.CancellationException -> L33
            return r0
        L33:
            r7 = move-exception
            goto L89
        L35:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L3d:
            dl.G r2 = r0.f2758j
            pi.f r2 = (pi.C4595f) r2
            kotlin.ResultKt.a(r7)     // Catch: java.util.concurrent.CancellationException -> L33
            goto L73
        L45:
            kotlin.ResultKt.a(r7)     // Catch: java.util.concurrent.CancellationException -> L33
            goto L65
        L49:
            kotlin.ResultKt.a(r7)
            Bi.c r7 = new Bi.c     // Catch: java.util.concurrent.CancellationException -> L33
            r7.<init>()     // Catch: java.util.concurrent.CancellationException -> L33
            java.lang.Object r2 = r6.f49152b     // Catch: java.util.concurrent.CancellationException -> L33
            Bi.c r2 = (Bi.c) r2     // Catch: java.util.concurrent.CancellationException -> L33
            r7.b(r2)     // Catch: java.util.concurrent.CancellationException -> L33
            java.lang.Object r2 = r6.f49153c     // Catch: java.util.concurrent.CancellationException -> L33
            oi.b r2 = (oi.C4526b) r2     // Catch: java.util.concurrent.CancellationException -> L33
            r0.m = r5     // Catch: java.util.concurrent.CancellationException -> L33
            java.lang.Object r7 = r2.a(r7, r0)     // Catch: java.util.concurrent.CancellationException -> L33
            if (r7 != r1) goto L65
            goto L87
        L65:
            r2 = r7
            pi.f r2 = (pi.C4595f) r2     // Catch: java.util.concurrent.CancellationException -> L33
            r0.f2758j = r2     // Catch: java.util.concurrent.CancellationException -> L33
            r0.m = r4     // Catch: java.util.concurrent.CancellationException -> L33
            java.lang.Object r7 = za.i.n0(r2, r0)     // Catch: java.util.concurrent.CancellationException -> L33
            if (r7 != r1) goto L73
            goto L87
        L73:
            pi.f r7 = (pi.C4595f) r7     // Catch: java.util.concurrent.CancellationException -> L33
            Ci.c r7 = r7.d()     // Catch: java.util.concurrent.CancellationException -> L33
            Ci.c r2 = r2.d()     // Catch: java.util.concurrent.CancellationException -> L33
            r0.f2758j = r7     // Catch: java.util.concurrent.CancellationException -> L33
            r0.m = r3     // Catch: java.util.concurrent.CancellationException -> L33
            java.lang.Object r0 = r6.C(r2, r0)     // Catch: java.util.concurrent.CancellationException -> L33
            if (r0 != r1) goto L88
        L87:
            return r1
        L88:
            return r7
        L89:
            java.lang.Throwable r7 = Di.a.a(r7)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.internal.debugmeta.b.F(Cj.c):java.lang.Object");
    }

    public Object G(h hVar) {
        HashMap hashMap = (HashMap) this.f49153c;
        F6.c cVar = (F6.c) hashMap.get(hVar);
        if (cVar == null) {
            cVar = new F6.c(hVar);
            hashMap.put(hVar, cVar);
        } else {
            hVar.a();
        }
        F6.c cVar2 = cVar.f4969d;
        cVar2.f4968c = cVar.f4968c;
        cVar.f4968c.f4969d = cVar2;
        F6.c cVar3 = (F6.c) this.f49152b;
        cVar.f4969d = cVar3;
        F6.c cVar4 = cVar3.f4968c;
        cVar.f4968c = cVar4;
        cVar4.f4969d = cVar;
        cVar.f4969d.f4968c = cVar;
        ArrayList arrayList = cVar.f4967b;
        int size = arrayList != null ? arrayList.size() : 0;
        if (size > 0) {
            return cVar.f4967b.remove(size - 1);
        }
        return null;
    }

    public int H(InterfaceC0848d kClass) {
        int intValue;
        Intrinsics.d(kClass, "kClass");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f49152b;
        String key = kClass.u();
        Intrinsics.checkNotNull(key);
        P p10 = new P(23, this);
        Intrinsics.d(concurrentHashMap, "<this>");
        Intrinsics.d(key, "key");
        Integer num = (Integer) concurrentHashMap.get(key);
        if (num != null) {
            return num.intValue();
        }
        synchronized (concurrentHashMap) {
            try {
                Integer num2 = (Integer) concurrentHashMap.get(key);
                if (num2 == null) {
                    Object invoke = p10.invoke(key);
                    concurrentHashMap.putIfAbsent(key, Integer.valueOf(((Number) invoke).intValue()));
                    num2 = (Integer) invoke;
                }
                intValue = num2.intValue();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return intValue;
    }

    public void I(O1.h hVar) {
        d dVar = (d) this.f49153c;
        N n = (N) this.f49152b;
        int i10 = hVar.f11030b;
        if (i10 != 0) {
            dVar.execute(new O1.a(i10, 0, n));
        } else {
            dVar.execute(new K(11, n, hVar.f11029a));
        }
    }

    public void J(h hVar, Object obj) {
        HashMap hashMap = (HashMap) this.f49153c;
        F6.c cVar = (F6.c) hashMap.get(hVar);
        if (cVar == null) {
            cVar = new F6.c(hVar);
            cVar.f4969d = cVar;
            F6.c cVar2 = (F6.c) this.f49152b;
            cVar.f4969d = cVar2.f4969d;
            cVar.f4968c = cVar2;
            cVar2.f4969d = cVar;
            cVar.f4969d.f4968c = cVar;
            hashMap.put(hVar, cVar);
        } else {
            hVar.a();
        }
        if (cVar.f4967b == null) {
            cVar.f4967b = new ArrayList();
        }
        cVar.f4967b.add(obj);
    }

    public void K(String str) {
        G6.b bVar;
        synchronized (this) {
            try {
                Object obj = ((HashMap) this.f49152b).get(str);
                g.c(obj, "Argument must not be null");
                bVar = (G6.b) obj;
                int i10 = bVar.f5558b;
                if (i10 < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + bVar.f5558b);
                }
                int i11 = i10 - 1;
                bVar.f5558b = i11;
                if (i11 == 0) {
                    G6.b bVar2 = (G6.b) ((HashMap) this.f49152b).remove(str);
                    if (!bVar2.equals(bVar)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + bVar + ", but actually removed: " + bVar2 + ", safeKey: " + str);
                    }
                    G6.c cVar = (G6.c) this.f49153c;
                    synchronized (cVar.f5559a) {
                        try {
                            if (cVar.f5559a.size() < 10) {
                                cVar.f5559a.offer(bVar2);
                            }
                        } finally {
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        bVar.f5557a.unlock();
    }

    public Object L() {
        F6.c cVar = (F6.c) this.f49152b;
        F6.c cVar2 = cVar.f4969d;
        while (true) {
            boolean equals = cVar2.equals(cVar);
            Object obj = cVar2.f4966a;
            if (equals) {
                return null;
            }
            ArrayList arrayList = cVar2.f4967b;
            int size = arrayList != null ? arrayList.size() : 0;
            Object remove = size > 0 ? cVar2.f4967b.remove(size - 1) : null;
            if (remove != null) {
                return remove;
            }
            F6.c cVar3 = cVar2.f4969d;
            cVar3.f4968c = cVar2.f4968c;
            cVar2.f4968c.f4969d = cVar3;
            ((HashMap) this.f49153c).remove(obj);
            ((h) obj).a();
            cVar2 = cVar2.f4969d;
        }
    }

    public void M(View view, float[] fArr) {
        float[] fArr2 = (float[]) this.f49152b;
        Object parent = view.getParent();
        if (parent instanceof View) {
            M((View) parent, fArr);
            C0919o c0919o = T0.N.f15266a;
            F.d(fArr2);
            F.f(fArr2, -view.getScrollX(), -view.getScrollY());
            T0.N.b(fArr, fArr2);
            float left = view.getLeft();
            float top = view.getTop();
            F.d(fArr2);
            F.f(fArr2, left, top);
            T0.N.b(fArr, fArr2);
        } else {
            int[] iArr = (int[]) this.f49153c;
            view.getLocationInWindow(iArr);
            C0919o c0919o2 = T0.N.f15266a;
            F.d(fArr2);
            F.f(fArr2, -view.getScrollX(), -view.getScrollY());
            T0.N.b(fArr, fArr2);
            float f6 = iArr[0];
            float f10 = iArr[1];
            F.d(fArr2);
            F.f(fArr2, f6, f10);
            T0.N.b(fArr, fArr2);
        }
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            return;
        }
        A0.M.t(matrix, fArr2);
        T0.N.b(fArr, fArr2);
    }

    @Override // Mk.InterfaceC0603c
    public ArrayList a(W proto, InterfaceC5126e nameResolver) {
        int collectionSizeOrDefault;
        Intrinsics.d(proto, "proto");
        Intrinsics.d(nameResolver, "nameResolver");
        List list = (List) proto.i(((Lk.a) this.f49152b).f9892l);
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        List list2 = list;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((Y.i) this.f49153c).E0((C4988g) it.next(), nameResolver));
        }
        return arrayList;
    }

    @Override // C6.l
    public int b(C6.i iVar) {
        return 2;
    }

    @Override // Mk.InterfaceC0601a
    public Object c(v container, G proto, AbstractC0744z abstractC0744z) {
        Intrinsics.d(container, "container");
        Intrinsics.d(proto, "proto");
        return null;
    }

    @Override // Mk.InterfaceC0603c
    public List d(v vVar, G proto) {
        int collectionSizeOrDefault;
        Intrinsics.d(proto, "proto");
        ((Lk.a) this.f49152b).getClass();
        List emptyList = CollectionsKt.emptyList();
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(emptyList, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = emptyList.iterator();
        while (it.hasNext()) {
            arrayList.add(((Y.i) this.f49153c).E0((C4988g) it.next(), (InterfaceC5126e) vVar.f10428b));
        }
        return arrayList;
    }

    @Override // tc.InterfaceC4867c
    public Object e(Task task) {
        Bundle bundle;
        Eb.a aVar = (Eb.a) this.f49152b;
        Bundle bundle2 = (Bundle) this.f49153c;
        aVar.getClass();
        return (task.m() && (bundle = (Bundle) task.j()) != null && bundle.containsKey("google.messenger")) ? aVar.a(bundle2).n(p.f4204a, o.f4203a) : task;
    }

    @Override // C6.b
    public boolean f(Object obj, File file, C6.i iVar) {
        return ((C0576b) this.f49153c).f(new C0577c((F6.a) this.f49152b, ((BitmapDrawable) ((E) obj).get()).getBitmap()), file, iVar);
    }

    @Override // Q0.q0
    public void g(p0 p0Var) {
        C5247E c5247e = (C5247E) this.f49153c;
        c5247e.a();
        C5249G c5249g = (C5249G) p0Var.f12653b;
        Object[] objArr = c5249g.f57855b;
        long[] jArr = c5249g.f57856c;
        int i10 = c5249g.f57858e;
        while (i10 != Integer.MAX_VALUE) {
            int i11 = (int) ((jArr[i10] >> 31) & 2147483647L);
            Object obj = objArr[i10];
            Object b7 = ((C0573p) this.f49152b).b(obj);
            int d7 = c5247e.d(b7);
            int i12 = d7 >= 0 ? c5247e.f57849c[d7] : 0;
            if (i12 == 7) {
                p0Var.remove(obj);
            } else {
                c5247e.h(i12 + 1, b7);
            }
            i10 = i11;
        }
    }

    @Override // wj.InterfaceC5121a
    public Object get() {
        switch (this.f49151a) {
            case 2:
                e eVar = (e) this.f49152b;
                L8.a textLabelStyleMapper = (L8.a) ((InterfaceC4725d) this.f49153c).get();
                eVar.getClass();
                Intrinsics.d(textLabelStyleMapper, "textLabelStyleMapper");
                return new V9.g(textLabelStyleMapper);
            default:
                k kVar = (k) ((A8.d) this.f49152b).get();
                K8.c logger = (K8.c) ((C4724c) this.f49153c).f54621a;
                Intrinsics.d(logger, "logger");
                return new O9.p(kVar, logger);
        }
    }

    @Override // Mk.InterfaceC0603c
    public List h(v vVar, G proto) {
        int collectionSizeOrDefault;
        Intrinsics.d(proto, "proto");
        ((Lk.a) this.f49152b).getClass();
        List emptyList = CollectionsKt.emptyList();
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(emptyList, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = emptyList.iterator();
        while (it.hasNext()) {
            arrayList.add(((Y.i) this.f49153c).E0((C4988g) it.next(), (InterfaceC5126e) vVar.f10428b));
        }
        return arrayList;
    }

    @Override // Gl.InterfaceC0408e
    public void i(j jVar, IOException iOException) {
        ((Tl.g) this.f49152b).d(iOException, null);
    }

    @Override // Mk.InterfaceC0603c
    public List j(v container, C5000t c5000t) {
        int collectionSizeOrDefault;
        Intrinsics.d(container, "container");
        List list = (List) c5000t.i(((Lk.a) this.f49152b).f9888h);
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        List list2 = list;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((Y.i) this.f49153c).E0((C4988g) it.next(), (InterfaceC5126e) container.f10428b));
        }
        return arrayList;
    }

    @Override // Sh.c
    public void k(Object obj) {
        Bd.o oVar = (Bd.o) this.f49153c;
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) oVar.f1973b;
        B b7 = (B) this.f49152b;
        concurrentLinkedQueue.remove(b7);
        if (((ConcurrentLinkedQueue) oVar.f1973b).isEmpty()) {
            return;
        }
        Log.e("SettingsChannel", "The queue becomes empty after removing config generation " + b7.f14464a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ca, code lost:
    
        if (r11 == null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00d5, code lost:
    
        r9 = r5;
        r3 = r18;
        r4 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0104, code lost:
    
        if (r13 == null) goto L38;
     */
    @Override // Gl.InterfaceC0408e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void l(Kl.j r21, Gl.I r22) {
        /*
            Method dump skipped, instructions count: 452
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.internal.debugmeta.b.l(Kl.j, Gl.I):void");
    }

    @Override // io.sentry.internal.debugmeta.IDebugMetaLoader
    public List m() {
        ILogger iLogger = (ILogger) this.f49152b;
        ArrayList arrayList = new ArrayList();
        try {
            Enumeration<URL> resources = ((ClassLoader) this.f49153c).getResources("sentry-debug-meta.properties");
            while (resources.hasMoreElements()) {
                URL nextElement = resources.nextElement();
                try {
                    InputStream openStream = nextElement.openStream();
                    try {
                        Properties properties = new Properties();
                        properties.load(openStream);
                        arrayList.add(properties);
                        iLogger.n(SentryLevel.INFO, "Debug Meta Data Properties loaded from %s", nextElement);
                        if (openStream != null) {
                            openStream.close();
                        }
                    } catch (Throwable th2) {
                        if (openStream != null) {
                            try {
                                openStream.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                } catch (RuntimeException e10) {
                    iLogger.h(SentryLevel.ERROR, e10, "%s file is malformed.", nextElement);
                }
            }
        } catch (IOException e11) {
            iLogger.h(SentryLevel.ERROR, e11, "Failed to load %s", "sentry-debug-meta.properties");
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        iLogger.n(SentryLevel.INFO, "No %s file was found.", "sentry-debug-meta.properties");
        return null;
    }

    @Override // Na.T
    public void n(Bundle bundle, ya.i iVar) {
        WebViewLoginMethodHandler webViewLoginMethodHandler = (WebViewLoginMethodHandler) this.f49152b;
        LoginClient.Request request = (LoginClient.Request) this.f49153c;
        webViewLoginMethodHandler.getClass();
        Intrinsics.d(request, "request");
        webViewLoginMethodHandler.n(request, bundle, iVar);
    }

    @Override // Mk.InterfaceC0603c
    public List o(v vVar, AbstractC0105b callableProto, int i10, int i11, Z z5) {
        int collectionSizeOrDefault;
        Intrinsics.d(callableProto, "callableProto");
        AbstractC3533l.p(i10, "kind");
        List list = (List) z5.i(((Lk.a) this.f49152b).f9890j);
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        List list2 = list;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((Y.i) this.f49153c).E0((C4988g) it.next(), (InterfaceC5126e) vVar.f10428b));
        }
        return arrayList;
    }

    @Override // md.J
    public void onSuccess(Object obj) {
        String str = (String) obj;
        Q1.a aVar = (Q1.a) this.f49152b;
        if (aVar != null) {
            aVar.accept(str);
        }
    }

    @Override // Mk.InterfaceC0603c
    public List p(v vVar, AbstractC0105b proto, int i10) {
        List list;
        int collectionSizeOrDefault;
        Lk.a aVar = (Lk.a) this.f49152b;
        Intrinsics.d(proto, "proto");
        AbstractC3533l.p(i10, "kind");
        if (proto instanceof C4993l) {
            list = (List) ((C4993l) proto).i(aVar.f9882b);
        } else if (proto instanceof C5005y) {
            list = (List) ((C5005y) proto).i(aVar.f9884d);
        } else {
            if (!(proto instanceof G)) {
                throw new IllegalStateException(("Unknown message: " + proto).toString());
            }
            int d7 = AbstractC3328c.d(i10);
            if (d7 == 1) {
                list = (List) ((G) proto).i(aVar.f9885e);
            } else if (d7 == 2) {
                list = (List) ((G) proto).i(aVar.f9886f);
            } else {
                if (d7 != 3) {
                    throw new IllegalStateException("Unsupported callable kind with property proto");
                }
                list = (List) ((G) proto).i(aVar.f9887g);
            }
        }
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        List list2 = list;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((Y.i) this.f49153c).E0((C4988g) it.next(), (InterfaceC5126e) vVar.f10428b));
        }
        return arrayList;
    }

    @Override // Mk.InterfaceC0603c
    public ArrayList q(Q proto, InterfaceC5126e nameResolver) {
        int collectionSizeOrDefault;
        Intrinsics.d(proto, "proto");
        Intrinsics.d(nameResolver, "nameResolver");
        List list = (List) proto.i(((Lk.a) this.f49152b).f9891k);
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        List list2 = list;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((Y.i) this.f49153c).E0((C4988g) it.next(), nameResolver));
        }
        return arrayList;
    }

    @Override // tc.InterfaceC4873i
    public Task r(Object obj) {
        Boolean bool = (Boolean) obj;
        Od.l lVar = (Od.l) this.f49153c;
        if (bool.booleanValue()) {
            Log.isLoggable("FirebaseCrashlytics", 3);
            boolean booleanValue = bool.booleanValue();
            Ih.d dVar = lVar.f11326b;
            if (booleanValue) {
                ((C4874j) dVar.f8114g).d(null);
                return ((Task) this.f49152b).n(lVar.f11329e.f12446a, new N(25, this));
            }
            dVar.getClass();
            throw new IllegalStateException("An invalid data collection token was used.");
        }
        Log.isLoggable("FirebaseCrashlytics", 2);
        Ud.c cVar = lVar.f11331g;
        Iterator it = Ud.c.u(((File) cVar.f16225d).listFiles(Od.l.f11324t)).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
        Ud.c cVar2 = ((Ud.a) lVar.m.f16224c).f16217b;
        Ud.a.a(Ud.c.u(((File) cVar2.f16227f).listFiles()));
        Ud.a.a(Ud.c.u(((File) cVar2.f16228g).listFiles()));
        Ud.a.a(Ud.c.u(((File) cVar2.f16229h).listFiles()));
        lVar.f11340r.d(null);
        return I.Y0(null);
    }

    @Override // Q0.q0
    public boolean s(Object obj, Object obj2) {
        C0573p c0573p = (C0573p) this.f49152b;
        return Intrinsics.areEqual(c0573p.b(obj), c0573p.b(obj2));
    }

    @Override // Mk.InterfaceC0603c
    public List t(v vVar, AbstractC0105b proto, int i10) {
        int collectionSizeOrDefault;
        Lk.a aVar = (Lk.a) this.f49152b;
        Intrinsics.d(proto, "proto");
        AbstractC3533l.p(i10, "kind");
        if (proto instanceof C5005y) {
            aVar.getClass();
        } else {
            if (!(proto instanceof G)) {
                throw new IllegalStateException(("Unknown message: " + proto).toString());
            }
            int d7 = AbstractC3328c.d(i10);
            if (d7 != 1 && d7 != 2 && d7 != 3) {
                throw new IllegalStateException("Unsupported callable kind with property proto for receiver annotations: ".concat(AbstractC0032a.u(i10)).toString());
            }
            aVar.getClass();
        }
        List emptyList = CollectionsKt.emptyList();
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(emptyList, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = emptyList.iterator();
        while (it.hasNext()) {
            arrayList.add(((Y.i) this.f49153c).E0((C4988g) it.next(), (InterfaceC5126e) vVar.f10428b));
        }
        return arrayList;
    }

    public String toString() {
        switch (this.f49151a) {
            case 4:
                return "HttpStatement[" + ((Bi.c) this.f49152b).f2037a + ']';
            case 7:
                StringBuilder sb2 = new StringBuilder("GroupedLinkedMap( ");
                F6.c cVar = (F6.c) this.f49152b;
                F6.c cVar2 = cVar.f4968c;
                boolean z5 = false;
                while (!cVar2.equals(cVar)) {
                    sb2.append('{');
                    sb2.append(cVar2.f4966a);
                    sb2.append(':');
                    ArrayList arrayList = cVar2.f4967b;
                    sb2.append(arrayList != null ? arrayList.size() : 0);
                    sb2.append("}, ");
                    cVar2 = cVar2.f4968c;
                    z5 = true;
                }
                if (z5) {
                    sb2.delete(sb2.length() - 2, sb2.length());
                }
                sb2.append(" )");
                return sb2.toString();
            case 21:
                return "Bounds{lower=" + ((I1.b) this.f49152b) + " upper=" + ((I1.b) this.f49153c) + "}";
            default:
                return super.toString();
        }
    }

    @Override // T0.InterfaceC0916m0
    public void u(View view, float[] fArr) {
        F.d(fArr);
        M(view, fArr);
    }

    @Override // Mk.InterfaceC0603c
    public ArrayList v(t container) {
        int collectionSizeOrDefault;
        Intrinsics.d(container, "container");
        List list = (List) container.f10421e.i(((Lk.a) this.f49152b).f9883c);
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        List list2 = list;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((Y.i) this.f49153c).E0((C4988g) it.next(), (InterfaceC5126e) container.f10428b));
        }
        return arrayList;
    }

    @Override // Mk.InterfaceC0601a
    public Object w(v container, G proto, AbstractC0744z abstractC0744z) {
        Intrinsics.d(container, "container");
        Intrinsics.d(proto, "proto");
        C4985d c4985d = (C4985d) AbstractC4687a.f(proto, ((Lk.a) this.f49152b).f9889i);
        if (c4985d == null) {
            return null;
        }
        return ((Y.i) this.f49153c).R0(abstractC0744z, c4985d, (InterfaceC5126e) container.f10428b);
    }

    @Override // md.J
    public void x(Throwable th2) {
        Q1.a aVar = (Q1.a) this.f49153c;
        if (aVar != null) {
            aVar.accept(th2);
        }
    }

    @Override // k3.i
    public k3.h y(k3.o oVar, long j10) {
        long position = oVar.getPosition();
        int min = (int) Math.min(20000L, oVar.getLength() - position);
        y yVar = (y) this.f49153c;
        yVar.J(min);
        oVar.b(0, min, yVar.f2399a);
        int i10 = -1;
        int i11 = -1;
        long j11 = -9223372036854775807L;
        while (yVar.a() >= 4) {
            if (x.a(yVar.f2400b, yVar.f2399a) != 442) {
                yVar.N(1);
            } else {
                yVar.N(4);
                long c2 = R3.y.c(yVar);
                if (c2 != -9223372036854775807L) {
                    long b7 = ((C2.M) this.f49152b).b(c2);
                    if (b7 > j10) {
                        return j11 == -9223372036854775807L ? new k3.h(-1, b7, position) : new k3.h(0, -9223372036854775807L, position + i11);
                    }
                    if (b7 + 100000 > j10) {
                        return new k3.h(0, -9223372036854775807L, position + yVar.f2400b);
                    }
                    j11 = b7;
                    i11 = yVar.f2400b;
                }
                int i12 = yVar.f2401c;
                if (yVar.a() >= 10) {
                    yVar.N(9);
                    int z5 = yVar.z() & 7;
                    if (yVar.a() >= z5) {
                        yVar.N(z5);
                        if (yVar.a() >= 4) {
                            if (x.a(yVar.f2400b, yVar.f2399a) == 443) {
                                yVar.N(4);
                                int G5 = yVar.G();
                                if (yVar.a() < G5) {
                                    yVar.M(i12);
                                } else {
                                    yVar.N(G5);
                                }
                            }
                            while (true) {
                                if (yVar.a() < 4) {
                                    break;
                                }
                                int a2 = x.a(yVar.f2400b, yVar.f2399a);
                                if (a2 == 442 || a2 == 441 || (a2 >>> 8) != 1) {
                                    break;
                                }
                                yVar.N(4);
                                if (yVar.a() < 2) {
                                    yVar.M(i12);
                                    break;
                                }
                                yVar.M(Math.min(yVar.f2401c, yVar.f2400b + yVar.G()));
                            }
                        } else {
                            yVar.M(i12);
                        }
                    } else {
                        yVar.M(i12);
                    }
                } else {
                    yVar.M(i12);
                }
                i10 = yVar.f2400b;
            }
        }
        return j11 != -9223372036854775807L ? new k3.h(-2, j11, position + i10) : k3.h.f50459d;
    }

    @Override // k3.i
    public void z() {
        y yVar = (y) this.f49153c;
        byte[] bArr = C2.P.f2294b;
        yVar.getClass();
        yVar.K(bArr.length, bArr);
    }

    public /* synthetic */ b(int i10, Object obj, Object obj2, boolean z5) {
        this.f49151a = i10;
        this.f49153c = obj;
        this.f49152b = obj2;
    }

    public b(e eVar, A8.d dVar, C4724c c4724c) {
        this.f49151a = 3;
        this.f49152b = dVar;
        this.f49153c = c4724c;
    }

    public b(Object obj) {
        this.f49151a = 18;
        this.f49152b = obj;
        this.f49153c = Thread.currentThread();
    }

    public b(ILogger iLogger) {
        this.f49151a = 0;
        ClassLoader classLoader = b.class.getClassLoader();
        this.f49152b = iLogger;
        this.f49153c = za.i.j(classLoader);
    }

    public b(Bi.c cVar, C4526b client) {
        this.f49151a = 4;
        Intrinsics.d(client, "client");
        this.f49152b = cVar;
        this.f49153c = client;
    }

    public b(InterfaceC1206y module, V0 v02, Lk.a protocol) {
        this.f49151a = 14;
        Intrinsics.d(module, "module");
        Intrinsics.d(protocol, "protocol");
        this.f49152b = protocol;
        this.f49153c = new Y.i(module, v02);
    }

    public b(C2.M m) {
        this.f49151a = 22;
        this.f49152b = m;
        this.f49153c = new y();
    }

    public b(C0573p c0573p) {
        this.f49151a = 11;
        this.f49152b = c0573p;
        C5247E c5247e = AbstractC5256N.f57892a;
        this.f49153c = new C5247E();
    }

    public b(WindowInsetsAnimation.Bounds bounds) {
        this.f49151a = 21;
        this.f49152b = C0766k0.g(bounds);
        this.f49153c = C0766k0.f(bounds);
    }

    public b(int i10) {
        this.f49151a = i10;
        switch (i10) {
            case 6:
                this.f49152b = new N0.c(0);
                this.f49153c = new N0.c(0);
                break;
            case 7:
                this.f49152b = new F6.c(null);
                this.f49153c = new HashMap();
                break;
            case 8:
                this.f49152b = new HashMap();
                this.f49153c = new G6.c(0);
                break;
            case 9:
                this.f49152b = new ArrayList();
                this.f49153c = new ArrayList();
                break;
            case 10:
                break;
            case 20:
                this.f49152b = new ConcurrentHashMap();
                this.f49153c = new AtomicInteger(0);
                break;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                this.f49152b = new AtomicReference();
                this.f49153c = new C5263f(0);
                break;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                u uVar = new u(21, (byte) 0);
                this.f49152b = uVar;
                this.f49153c = new u(20, uVar);
                break;
            default:
                this.f49152b = new Rect();
                this.f49153c = new Rect();
                break;
        }
    }

    public b(float[] fArr) {
        this.f49151a = 25;
        this.f49152b = fArr;
        this.f49153c = new int[2];
    }
}
