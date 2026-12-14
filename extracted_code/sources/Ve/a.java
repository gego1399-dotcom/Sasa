package Ve;

import C2.O;
import C2.P;
import G6.e;
import Ig.J;
import P4.y;
import R1.RunnableC0756f0;
import Re.h;
import Rh.C;
import V2.f;
import V2.r;
import W2.n;
import W2.o;
import W2.q;
import W2.t;
import Zc.u;
import Zc.w;
import a4.C1123a;
import android.content.Context;
import android.os.Handler;
import android.os.Process;
import android.os.RemoteException;
import androidx.room.I;
import c3.d0;
import com.fingerprintjs.android.fpjs_pro.FingerprintJSFactory;
import com.fingerprintjs.android.fpjs_pro_internal.C1917a3;
import com.fingerprintjs.android.fpjs_pro_internal.fO27287.AnonymousClass2;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.internal.AbstractC2380a6;
import com.google.android.recaptcha.internal.AbstractC2550t6;
import com.google.android.recaptcha.internal.B6;
import com.google.android.recaptcha.internal.C2435g7;
import com.google.android.recaptcha.internal.C2444h7;
import com.google.android.recaptcha.internal.C2462j7;
import com.google.android.recaptcha.internal.C2480l7;
import com.google.android.recaptcha.internal.C2489m7;
import com.google.android.recaptcha.internal.C2498n7;
import com.google.android.recaptcha.internal.C2507o7;
import com.google.android.recaptcha.internal.C2516p7;
import com.google.android.recaptcha.internal.C2525q7;
import com.google.android.recaptcha.internal.C2532r6;
import com.google.android.recaptcha.internal.C2533r7;
import com.google.android.recaptcha.internal.C2534s;
import com.google.android.recaptcha.internal.E;
import com.google.android.recaptcha.internal.EnumC2426f7;
import com.google.android.recaptcha.internal.I7;
import com.google.android.recaptcha.internal.L6;
import com.google.android.recaptcha.internal.M6;
import com.google.android.recaptcha.internal.N0;
import com.google.android.recaptcha.internal.Q6;
import com.google.android.recaptcha.internal.S6;
import com.google.android.recaptcha.internal.T6;
import com.google.android.recaptcha.internal.U5;
import com.google.android.recaptcha.internal.V5;
import com.google.android.recaptcha.internal.Z5;
import com.google.firebase.auth.internal.InternalAuthProvider;
import com.huawei.hms.adapter.internal.AvailableCode;
import de.C2957h;
import de.C2963n;
import de.H;
import e8.C3188a;
import ed.l;
import ed.m;
import ed.x;
import ge.k;
import he.AbstractC3595b;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import k3.F;
import k3.p;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import le.j;
import md.K;
import nl.AbstractC4453d;
import rh.InterfaceC4723b;
import rh.InterfaceC4725d;
import tc.AbstractC4875k;
import tc.C4874j;
import tc.C4881q;
import tc.InterfaceC4870f;
import tc.InterfaceC4871g;
import tc.InterfaceC4873i;
import vi.C5066c;
import x8.AbstractC5192a;

/* loaded from: classes3.dex */
public final class a implements b, p, InterfaceC4873i, m, H, InterfaceC4723b, InterfaceC4870f, RemoteCall, InterfaceC4871g {

    /* renamed from: d, reason: collision with root package name */
    public static int f17030d;

    /* renamed from: e, reason: collision with root package name */
    public static int f17031e;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17032a;

    /* renamed from: b, reason: collision with root package name */
    public Object f17033b;

    /* renamed from: c, reason: collision with root package name */
    public Object f17034c;

    public /* synthetic */ a(int i10, Object obj, Object obj2) {
        this.f17032a = i10;
        this.f17034c = obj;
        this.f17033b = obj2;
    }

    public static L6 A(C2489m7 c2489m7) {
        U5 u52;
        U5 u53;
        Integer valueOf = c2489m7.D() == 5 ? null : Integer.valueOf(c2489m7.y());
        String w6 = c2489m7.x().w();
        E x10 = c2489m7.x().x();
        int C9 = c2489m7.x().C() - 2;
        if (C9 == 0) {
            u52 = U5.f32065f;
        } else if (C9 == 1) {
            u52 = U5.f32066g;
        } else if (C9 == 2) {
            u52 = U5.f32067h;
        } else if (C9 == 3) {
            u52 = U5.f32068i;
        } else {
            if (C9 != 4) {
                throw new GeneralSecurityException("Unknown KeyMaterialType: ".concat(Integer.toString(C9)));
            }
            u52 = U5.f32069j;
        }
        int D10 = c2489m7.D() - 2;
        if (D10 == 0) {
            u53 = U5.f32070k;
        } else if (D10 == 1) {
            u53 = U5.f32071l;
        } else if (D10 == 2) {
            u53 = U5.m;
        } else if (D10 == 3) {
            u53 = U5.n;
        } else if (D10 == 4) {
            u53 = U5.f32072o;
        } else {
            if (D10 != 5) {
                throw new GeneralSecurityException("Unknown OutputPrefixType: ".concat(Integer.toString(D10)));
            }
            u53 = U5.f32073p;
        }
        return L6.a(w6, x10, u52, u53, valueOf);
    }

    public static boolean C(int i10) {
        int i11 = i10 - 2;
        return i11 == 1 || i11 == 2 || i11 == 3;
    }

    public static int c() {
        int i10 = f17030d;
        int i11 = i10 % 8652795;
        f17030d = i10 + 1;
        if (i11 != 0) {
            return f17031e;
        }
        int myTid = Process.myTid();
        f17031e = myTid;
        return myTid;
    }

    public static void v(a aVar, r rVar) {
        C5066c c5066c = (C5066c) rVar.f16520b;
        C5066c c5066c2 = (C5066c) aVar.f17033b;
        long[] jArr = (long[]) c5066c2.f56856b;
        long[] jArr2 = (long[]) c5066c.f56856b;
        long[] jArr3 = (long[]) rVar.f16521c;
        AbstractC2550t6.B(jArr, jArr2, jArr3);
        long[] jArr4 = (long[]) c5066c2.f56857c;
        long[] jArr5 = (long[]) c5066c.f56857c;
        long[] jArr6 = (long[]) c5066c.f56858d;
        AbstractC2550t6.B(jArr4, jArr5, jArr6);
        AbstractC2550t6.B((long[]) c5066c2.f56858d, jArr6, jArr3);
        AbstractC2550t6.B((long[]) aVar.f17034c, jArr2, jArr5);
    }

    public static List z(C2498n7 c2498n7) {
        M6 c2532r6;
        boolean z5;
        ArrayList arrayList = new ArrayList(c2498n7.y());
        for (C2489m7 c2489m7 : c2498n7.x()) {
            int y6 = c2489m7.y();
            try {
                L6 A9 = A(c2489m7);
                B6 b62 = B6.f31554b;
                S6 s6 = (S6) b62.f31555a.get();
                s6.getClass();
                c2532r6 = !s6.f32005b.containsKey(new Q6(L6.class, (C2534s) A9.f31830b)) ? new C2532r6(A9) : b62.e(A9);
                z5 = false;
            } catch (GeneralSecurityException e10) {
                if (((AtomicBoolean) AbstractC2380a6.f32174a.f32377a).get()) {
                    throw e10;
                }
                c2532r6 = new C2532r6(A(c2489m7));
                z5 = true;
            }
            if (((AtomicBoolean) AbstractC2380a6.f32174a.f32377a).get() && !C(c2489m7.C())) {
                throw new GeneralSecurityException("Parsing of a single key failed (wrong status) and Tink is configured via validateKeysetsOnParsing to reject such keysets.");
            }
            arrayList.add(new V5(c2532r6, c2489m7.C(), y6, y6 == c2498n7.w(), z5));
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Override // k3.p
    public F B(int i10, int i11) {
        return (d0) this.f17033b;
    }

    @Override // ed.n
    public Object a() {
        return new Zc.r(((e) this.f17033b).f5566b, (x) ((l) this.f17034c).a(), new f(27));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ac A[Catch: all -> 0x00c3, TryCatch #0 {all -> 0x00c3, blocks: (B:13:0x008a, B:17:0x0097, B:19:0x00ac, B:20:0x00e7, B:23:0x00c5, B:24:0x009f), top: B:12:0x008a }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c5 A[Catch: all -> 0x00c3, TryCatch #0 {all -> 0x00c3, blocks: (B:13:0x008a, B:17:0x0097, B:19:0x00ac, B:20:0x00e7, B:23:0x00c5, B:24:0x009f), top: B:12:0x008a }] */
    @Override // com.google.android.gms.common.api.internal.RemoteCall
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void accept(java.lang.Object r21, java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 630
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ve.a.accept(java.lang.Object, java.lang.Object):void");
    }

    @Override // tc.InterfaceC4871g
    public /* synthetic */ void b() {
        try {
            ((com.google.android.gms.internal.identity.F) this.f17033b).l((ListenerHolder.ListenerKey) this.f17034c, true, new C4874j());
        } catch (RemoteException unused) {
        }
    }

    public void d(h hVar) {
        ((ConcurrentHashMap) this.f17033b).put(((f) this.f17034c).m(hVar), hVar);
    }

    public o e() {
        return new o((Boolean) this.f17033b, (Set) this.f17034c);
    }

    @Override // de.H
    public void f(boolean z5, I7 i72) {
        InternalAuthProvider internalAuthProvider = (InternalAuthProvider) ((AtomicReference) this.f17034c).get();
        if (internalAuthProvider == null) {
            i72.D(null);
            return;
        }
        Task accessToken = internalAuthProvider.getAccessToken(z5);
        Zd.b bVar = new Zd.b(i72);
        C4881q c4881q = (C4881q) accessToken;
        c4881q.getClass();
        c4881q.f(AbstractC4875k.f55148a, bVar);
        c4881q.d(new Zd.b(i72));
    }

    public void g() {
        ge.e h6 = k.h();
        ((de.p) this.f17033b).q(new K(16, this, h6, false));
    }

    @Override // wj.InterfaceC5121a
    public Object get() {
        C1123a c1123a = (C1123a) this.f17033b;
        C3188a gate = (C3188a) ((InterfaceC4725d) this.f17034c).get();
        c1123a.getClass();
        Intrinsics.d(gate, "gate");
        return gate;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x011d, code lost:
    
        if (r10.equals("L8") == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void h(V2.r r15) {
        /*
            Method dump skipped, instructions count: 554
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ve.a.h(V2.r):void");
    }

    public Task i(Object obj, le.r rVar) {
        C2957h c2957h = (C2957h) this.f17034c;
        ge.l.f(c2957h);
        new J(c2957h).i(obj);
        Object a2 = AbstractC3595b.a(obj);
        ge.l.e(a2);
        le.r f6 = kotlin.jvm.internal.k.f(a2, rVar);
        ge.e h6 = k.h();
        ((de.p) this.f17033b).q(new Ac.d(this, f6, h6, 4));
        return (Task) h6.f45323a;
    }

    public void j() {
        n nVar = (n) this.f17034c;
        y.x(nVar.f17394o == 2);
        nVar.f17394o = 1;
        nVar.f17397r = false;
        long j10 = nVar.f17398s;
        if (j10 != -9223372036854775807L) {
            nVar.e(P.e0(j10));
        }
    }

    public void k(lc.f fVar) {
        HashMap hashMap = (HashMap) this.f17034c;
        Object obj = hashMap.get(fVar);
        hashMap.remove(fVar);
        ((HashMap) this.f17033b).remove(obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0025, code lost:
    
        if (r0 == null) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String l(java.lang.String r4) {
        /*
            r3 = this;
            if (r4 == 0) goto L27
            Dj.b r0 = l8.EnumC4145a.f51343d
            r0.getClass()
            kotlin.collections.c r1 = new kotlin.collections.c
            r1.<init>(r0)
        Lc:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L22
            java.lang.Object r0 = r1.next()
            r2 = r0
            l8.a r2 = (l8.EnumC4145a) r2
            java.lang.String r2 = r2.f51344a
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)
            if (r2 == 0) goto Lc
            goto L23
        L22:
            r0 = 0
        L23:
            l8.a r0 = (l8.EnumC4145a) r0
            if (r0 != 0) goto L29
        L27:
            l8.a r0 = l8.EnumC4145a.f51341b
        L29:
            java.lang.Object r4 = r3.f17033b
            android.content.Context r4 = (android.content.Context) r4
            java.lang.Object r1 = r3.f17034c
            java.util.Map r1 = (java.util.Map) r1
            java.lang.String r4 = t8.AbstractC4864c.c(r0, r4, r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Ve.a.l(java.lang.String):java.lang.String");
    }

    public void m(Map map) {
        if (map == null) {
            return;
        }
        this.f17033b = (Boolean) map.get("prefersDefaultBrowser");
        List list = (List) map.get("fallbackCustomTabs");
        this.f17034c = list != null ? CollectionsKt.K0(list) : null;
    }

    public void n(Object obj) {
        i(obj, j.f51404e);
    }

    public void o(Object obj, String str) {
        i(obj, AbstractC5192a.J((C2957h) this.f17034c, str));
    }

    @Override // tc.InterfaceC4870f
    public void onComplete(Task task) {
        cd.h hVar = (cd.h) this.f17033b;
        C4874j c4874j = (C4874j) this.f17034c;
        synchronized (hVar.f23705f) {
            hVar.f23704e.remove(c4874j);
        }
    }

    public void p(Map map) {
        TreeMap a2 = ge.l.a((C2957h) this.f17034c, map);
        ge.e h6 = k.h();
        ((de.p) this.f17033b).q(new RunnableC0756f0(this, a2, h6, map, 2, false));
    }

    @Override // k3.p
    public void q(k3.y yVar) {
    }

    @Override // tc.InterfaceC4873i
    public Task r(Object obj) {
        Zc.l lVar = (Zc.l) this.f17033b;
        w wVar = (w) this.f17034c;
        lVar.getClass();
        return I.Y0(new u(lVar.f19261b, wVar.f19290a, ((Long) obj).longValue()));
    }

    public C2498n7 s() {
        int i10;
        try {
            C2462j7 B10 = C2498n7.B();
            try {
                for (V5 v52 : (List) this.f17033b) {
                    M6 m6 = v52.f32102a;
                    int i11 = v52.f32104c;
                    int i12 = v52.f32107f;
                    L6 l62 = (L6) B6.f31554b.f(m6);
                    Integer m = m6.m();
                    if (m != null && m.intValue() != i11) {
                        throw new GeneralSecurityException("Wrong ID set for key with ID requirement");
                    }
                    C2480l7 z5 = C2489m7.z();
                    C2435g7 y6 = C2444h7.y();
                    String str = (String) l62.f31829a;
                    y6.b();
                    ((C2444h7) y6.f31925b).A(str);
                    E e10 = (E) l62.f31831c;
                    y6.b();
                    ((C2444h7) y6.f31925b).B(e10);
                    U5 u52 = (U5) l62.f31832d;
                    int i13 = 6;
                    if (u52.equals(U5.f32065f)) {
                        i10 = 2;
                    } else if (u52.equals(U5.f32066g)) {
                        i10 = 3;
                    } else if (u52.equals(U5.f32067h)) {
                        i10 = 4;
                    } else if (u52.equals(U5.f32068i)) {
                        i10 = 5;
                    } else {
                        if (!u52.equals(U5.f32069j)) {
                            throw new GeneralSecurityException("Unknown KeyMaterialType: ".concat(u52.f32084b));
                        }
                        i10 = 6;
                    }
                    y6.b();
                    ((C2444h7) y6.f31925b).D(i10);
                    z5.b();
                    ((C2489m7) z5.f31925b).A((C2444h7) y6.e());
                    z5.b();
                    ((C2489m7) z5.f31925b).E(i12);
                    z5.b();
                    ((C2489m7) z5.f31925b).B(i11);
                    U5 u53 = (U5) l62.f31833e;
                    if (u53.equals(U5.f32070k)) {
                        i13 = 2;
                    } else if (u53.equals(U5.f32071l)) {
                        i13 = 3;
                    } else if (u53.equals(U5.m)) {
                        i13 = 4;
                    } else if (u53.equals(U5.n)) {
                        i13 = 5;
                    } else if (!u53.equals(U5.f32072o)) {
                        if (!u53.equals(U5.f32073p)) {
                            throw new GeneralSecurityException("Unknown OutputPrefixType: ".concat(u53.f32084b));
                        }
                        i13 = 7;
                    }
                    z5.b();
                    ((C2489m7) z5.f31925b).F(i13);
                    C2489m7 c2489m7 = (C2489m7) z5.e();
                    B10.b();
                    ((C2498n7) B10.f31925b).D(c2489m7);
                    if (v52.f32105d) {
                        B10.b();
                        ((C2498n7) B10.f31925b).C(i11);
                    }
                }
                return (C2498n7) B10.e();
            } catch (GeneralSecurityException e11) {
                e = e11;
                throw new T6(e);
            }
        } catch (GeneralSecurityException e12) {
            e = e12;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object t(com.google.android.recaptcha.internal.Q1 r5, Cj.c r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.google.android.recaptcha.internal.A4
            if (r0 == 0) goto L13
            r0 = r6
            com.google.android.recaptcha.internal.A4 r0 = (com.google.android.recaptcha.internal.A4) r0
            int r1 = r0.f31521l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f31521l = r1
            goto L18
        L13:
            com.google.android.recaptcha.internal.A4 r0 = new com.google.android.recaptcha.internal.A4
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f31519j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f31521l
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.a(r6)     // Catch: java.lang.Exception -> L29 com.google.android.recaptcha.internal.C2592y3 -> L2b
            goto L51
        L29:
            r5 = move-exception
            goto L5c
        L2b:
            r5 = move-exception
            goto L6c
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.a(r6)
            java.lang.Object r6 = r4.f17034c     // Catch: java.lang.Exception -> L29 com.google.android.recaptcha.internal.C2592y3 -> L2b
            com.google.android.recaptcha.internal.G4 r6 = (com.google.android.recaptcha.internal.G4) r6     // Catch: java.lang.Exception -> L29 com.google.android.recaptcha.internal.C2592y3 -> L2b
            java.lang.Object r2 = r4.f17033b     // Catch: java.lang.Exception -> L29 com.google.android.recaptcha.internal.C2592y3 -> L2b
            com.google.android.recaptcha.internal.D3 r2 = (com.google.android.recaptcha.internal.D3) r2     // Catch: java.lang.Exception -> L29 com.google.android.recaptcha.internal.C2592y3 -> L2b
            java.lang.Object r2 = r2.f31588d     // Catch: java.lang.Exception -> L29 com.google.android.recaptcha.internal.C2592y3 -> L2b
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> L29 com.google.android.recaptcha.internal.C2592y3 -> L2b
            byte[] r5 = r5.d()     // Catch: java.lang.Exception -> L29 com.google.android.recaptcha.internal.C2592y3 -> L2b
            r0.f31521l = r3     // Catch: java.lang.Exception -> L29 com.google.android.recaptcha.internal.C2592y3 -> L2b
            java.lang.Object r6 = r6.a(r2, r5, r0)     // Catch: java.lang.Exception -> L29 com.google.android.recaptcha.internal.C2592y3 -> L2b
            if (r6 != r1) goto L51
            return r1
        L51:
            com.google.android.recaptcha.internal.H4 r6 = (com.google.android.recaptcha.internal.H4) r6     // Catch: java.lang.Exception -> L29 com.google.android.recaptcha.internal.C2592y3 -> L2b
            com.google.android.recaptcha.internal.R1 r5 = com.google.android.recaptcha.internal.R1.y()     // Catch: java.lang.Exception -> L29 com.google.android.recaptcha.internal.C2592y3 -> L2b
            com.google.android.recaptcha.internal.u r5 = r6.b(r5)     // Catch: java.lang.Exception -> L29 com.google.android.recaptcha.internal.C2592y3 -> L2b
            return r5
        L5c:
            com.google.android.recaptcha.internal.y3 r6 = new com.google.android.recaptcha.internal.y3
            com.google.android.recaptcha.internal.x3 r0 = com.google.android.recaptcha.internal.C2583x3.f32729C0
            com.google.android.recaptcha.internal.x3 r1 = com.google.android.recaptcha.internal.C2583x3.f32779l
            java.lang.String r5 = r5.getMessage()
            r2 = 8
            r6.<init>(r0, r1, r5, r2)
            throw r6
        L6c:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: Ve.a.t(com.google.android.recaptcha.internal.Q1, Cj.c):java.lang.Object");
    }

    public String toString() {
        switch (this.f17032a) {
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                C2498n7 s6 = s();
                int i10 = Z5.f32149a;
                C2507o7 w6 = C2533r7.w();
                int w10 = s6.w();
                w6.b();
                ((C2533r7) w6.f31925b).x(w10);
                for (C2489m7 c2489m7 : s6.x()) {
                    C2516p7 w11 = C2525q7.w();
                    String w12 = c2489m7.x().w();
                    w11.b();
                    ((C2525q7) w11.f31925b).x(w12);
                    int C9 = c2489m7.C();
                    w11.b();
                    ((C2525q7) w11.f31925b).z(C9);
                    int D10 = c2489m7.D();
                    w11.b();
                    ((C2525q7) w11.f31925b).A(D10);
                    int y6 = c2489m7.y();
                    w11.b();
                    ((C2525q7) w11.f31925b).y(y6);
                    C2525q7 c2525q7 = (C2525q7) w11.e();
                    w6.b();
                    ((C2533r7) w6.f31925b).y(c2525q7);
                }
                return ((C2533r7) w6.e()).toString();
            default:
                return super.toString();
        }
    }

    public Enum u(Object obj) {
        Enum r02 = (Enum) ((Map) this.f17034c).get(obj);
        if (r02 != null) {
            return r02;
        }
        throw new GeneralSecurityException("Unable to convert object enum: ".concat(String.valueOf(obj)));
    }

    public byte[] w(int i10, byte[] bArr) {
        int i11;
        byte[] byteArray = BigInteger.valueOf(i10).toByteArray();
        int i12 = 12;
        int i13 = 0;
        byte[] U10 = ArraysKt.U(ArraysKt.copyOfRange((byte[]) this.f17034c, 0, 12 - byteArray.length), byteArray);
        byte[] L10 = ((E) this.f17033b).L();
        int i14 = N0.f31863a;
        int[] iArr = {511133343, 1277647508, 107287496, 338123662};
        if (L10.length != 32) {
            throw new IllegalArgumentException();
        }
        if (U10.length != 12) {
            throw new IllegalArgumentException();
        }
        int i15 = 16;
        int[] iArr2 = new int[16];
        int i16 = 0;
        while (true) {
            i11 = 4;
            if (i16 >= 4) {
                break;
            }
            iArr2[i16] = N0.a(iArr[i16], 2131181306);
            i16++;
        }
        for (int i17 = 4; i17 < 12; i17++) {
            iArr2[i17] = N0.d((i17 - 4) * 4, L10);
        }
        iArr2[12] = 1;
        int i18 = 13;
        for (int i19 = 13; i19 < 16; i19++) {
            iArr2[i19] = N0.d((i19 - 13) * 4, U10);
        }
        int[] iArr3 = new int[16];
        System.arraycopy(iArr2, 0, iArr3, 0, 16);
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        int i20 = 1;
        int i21 = 0;
        int i22 = length;
        while (i22 > 0) {
            System.arraycopy(iArr3, i13, iArr2, i13, i15);
            iArr2[i12] = i20;
            int i23 = i13;
            while (i23 < 10) {
                N0.c(i13, i11, 8, i12, iArr2);
                N0.c(1, 5, 9, i18, iArr2);
                N0.c(2, 6, 10, 14, iArr2);
                N0.c(3, 7, 11, 15, iArr2);
                N0.c(0, 5, 10, 15, iArr2);
                N0.c(1, 6, 11, 12, iArr2);
                i18 = 13;
                N0.c(2, 7, 8, 13, iArr2);
                i11 = 4;
                N0.c(3, 4, 9, 14, iArr2);
                i23++;
                i12 = 12;
                i13 = 0;
            }
            byte[] bArr3 = new byte[64];
            i15 = 16;
            for (int i24 = 0; i24 < 16; i24++) {
                int i25 = iArr2[i24];
                int i26 = i24 * 4;
                bArr3[i26] = (byte) (i25 & 255);
                bArr3[i26 + 1] = (byte) ((i25 >> 8) & 255);
                bArr3[i26 + 2] = (byte) ((i25 >> 16) & 255);
                bArr3[i26 + 3] = (byte) ((i25 >> 24) & 255);
            }
            int i27 = 0;
            for (int i28 = 64; i27 < Math.min(i28, i22); i28 = 64) {
                int i29 = i21 + i27;
                bArr2[i29] = (byte) N0.a(bArr3[i27], bArr[i29]);
                i27++;
            }
            i20++;
            i22 -= 64;
            i21 += 64;
            i12 = 12;
            i18 = 13;
            i13 = 0;
        }
        byte[] bArr4 = new byte[length + 12];
        System.arraycopy(U10, 0, bArr4, 0, 12);
        System.arraycopy(bArr2, 0, bArr4, 12, length);
        return CollectionsKt.toByteArray(ArraysKt.C(bArr4));
    }

    public Object x(EnumC2426f7 enumC2426f7) {
        Object obj = ((Map) this.f17033b).get(enumC2426f7);
        if (obj != null) {
            return obj;
        }
        throw new GeneralSecurityException("Unable to convert proto enum: ".concat(String.valueOf(enumC2426f7)));
    }

    @Override // k3.p
    public void y() {
        t tVar = (t) this.f17034c;
        tVar.f17422b.post(new q(tVar, 0));
    }

    public /* synthetic */ a(int i10, Object obj, Object obj2, boolean z5) {
        this.f17032a = i10;
        this.f17033b = obj;
        this.f17034c = obj2;
    }

    public /* synthetic */ a(int i10, boolean z5) {
        this.f17032a = i10;
    }

    public a(e eVar, l lVar, f fVar) {
        this.f17032a = 10;
        this.f17033b = eVar;
        this.f17034c = lVar;
    }

    public a(C5066c c5066c) {
        this.f17032a = 4;
        this.f17034c = c5066c;
    }

    public a(Context context, Map map) {
        this.f17032a = 3;
        Intrinsics.d(context, "context");
        this.f17033b = context;
        this.f17034c = map;
    }

    @Override // de.H
    public void a(ge.b bVar, C2963n c2963n) {
        ((Id.r) this.f17033b).a(new Zd.a(bVar, c2963n));
    }

    public a(E e10) {
        this.f17032a = 25;
        this.f17033b = e10;
        int i10 = N0.f31863a;
        byte[] bArr = new byte[12];
        new SecureRandom().nextBytes(bArr);
        this.f17034c = bArr;
    }

    public a(List list, HashMap hashMap) {
        this.f17032a = 27;
        this.f17033b = list;
        this.f17034c = hashMap;
        if (((AtomicBoolean) AbstractC2380a6.f32174a.f32377a).get()) {
            HashSet hashSet = new HashSet();
            Iterator it = list.iterator();
            boolean z5 = false;
            while (it.hasNext()) {
                V5 v52 = (V5) it.next();
                int i10 = v52.f32104c;
                if (!hashSet.contains(Integer.valueOf(i10))) {
                    hashSet.add(Integer.valueOf(i10));
                    z5 |= v52.f32105d;
                } else {
                    throw new GeneralSecurityException(C.t(new StringBuilder(String.valueOf(i10).length() + 121), "KeyID ", i10, " is duplicated in the keyset, and Tink is configured to reject such keysets with the flag validateKeysetsOnParsing."));
                }
            }
            if (!z5) {
                throw new GeneralSecurityException("Primary key id not found in keyset, and Tink is configured to reject such keysets with the flag validateKeysetsOnParsing.");
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(r rVar) {
        this(28);
        this.f17032a = 28;
        v(this, rVar);
    }

    public a(Context context, com.checkout.risk.E internalConfig, String fingerprintPublicKey) {
        this.f17032a = 17;
        Intrinsics.d(context, "context");
        Intrinsics.d(internalConfig, "internalConfig");
        Intrinsics.d(fingerprintPublicKey, "fingerprintPublicKey");
        this.f17033b = internalConfig;
        FingerprintJSFactory fingerprintJSFactory = new FingerprintJSFactory(context);
        String str = internalConfig.f26590e;
        com.fingerprintjs.android.fpjs_pro.f[] fVarArr = com.fingerprintjs.android.fpjs_pro.f.f26910a;
        List emptyList = CollectionsKt.emptyList();
        List emptyList2 = CollectionsKt.emptyList();
        G6.d dVar = new G6.d();
        dVar.f5561b = fingerprintPublicKey;
        dVar.f5562c = str;
        dVar.f5563d = emptyList;
        dVar.f5564e = emptyList2;
        dVar.f5560a = 5000L;
        C1917a3 c1917a3 = new C1917a3(fingerprintJSFactory.f26877a.new AnonymousClass2(dVar));
        FingerprintJSFactory.f26873d = (FingerprintJSFactory.f26874e + 73) % 128;
        this.f17034c = c1917a3;
    }

    public a(Handler handler) {
        this.f17032a = 7;
        this.f17033b = handler;
        this.f17034c = Executors.newFixedThreadPool(3, new O(1));
    }

    public a(Id.r rVar) {
        this.f17032a = 11;
        this.f17033b = rVar;
        this.f17034c = new AtomicReference();
        rVar.a(new Va.j(8, this));
    }

    public a(f fVar) {
        this.f17032a = 0;
        this.f17033b = new ConcurrentHashMap();
        this.f17034c = fVar;
    }

    public a(n nVar) {
        this.f17032a = 1;
        this.f17034c = nVar;
        this.f17033b = P.q(null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(int i10) {
        this(28, new C5066c(28), new long[10], false);
        this.f17032a = i10;
        switch (i10) {
            case 12:
                this.f17033b = AbstractC4453d.a();
                this.f17034c = new LinkedHashMap();
                break;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                break;
            default:
                this.f17033b = new HashMap();
                this.f17034c = new HashMap();
                break;
        }
    }
}
