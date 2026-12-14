package B;

import A.AbstractC0034c;
import A.C0038g;
import B.V0;
import C2.AbstractC0209b;
import D.C0230c;
import E6.C0289c;
import E6.ThreadFactoryC0288b;
import M0.C0596o;
import Mk.C0604d;
import Q0.InterfaceC0716w;
import S0.C0871h0;
import ak.C1157A;
import ak.C1159C;
import ak.InterfaceC1170N;
import ak.InterfaceC1186e;
import ak.InterfaceC1206y;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import com.checkout.components.interfaces.data.PrimitiveStateFlowRepository;
import com.google.android.gms.internal.measurement.A3;
import com.google.android.gms.internal.measurement.AbstractC2173f8;
import com.google.android.gms.internal.measurement.AbstractC2332v8;
import com.google.android.gms.internal.measurement.C2130b5;
import com.google.android.gms.internal.measurement.C2193h8;
import com.google.android.gms.internal.measurement.C2284r0;
import com.google.android.gms.internal.measurement.C2305t1;
import com.google.android.gms.internal.measurement.F2;
import com.google.android.gms.internal.measurement.G2;
import com.google.android.gms.internal.measurement.H2;
import com.google.android.gms.internal.measurement.K7;
import com.google.android.gms.internal.measurement.M2;
import com.google.android.gms.internal.measurement.N7;
import com.google.android.gms.internal.measurement.P6;
import com.google.android.gms.internal.measurement.V2;
import com.google.common.util.concurrent.ListenableFuture;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.flutter.map.constants.Param;
import com.huawei.hms.framework.common.ContainerUtils;
import dc.C2912h0;
import de.C2957h;
import de.C2959j;
import hd.AbstractC3588u;
import java.io.InputStream;
import java.lang.ref.ReferenceQueue;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import md.AbstractC4242s;
import md.C4243t;
import md.InterfaceC4223A;
import md.InterfaceC4249z;
import rh.C4724c;
import rh.InterfaceC4723b;
import rh.InterfaceC4725d;
import uk.C4991j;
import uk.C5000t;
import vk.C5070a;
import wk.InterfaceC5126e;
import z9.InterfaceC5404a;
import z9.InterfaceC5406c;
import zk.C5431b;

/* loaded from: classes3.dex */
public final class V0 implements U0, InterfaceC4723b, H3.m, Mk.e, ge.c, InterfaceC4249z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1076a;

    /* renamed from: b, reason: collision with root package name */
    public Object f1077b;

    /* renamed from: c, reason: collision with root package name */
    public Object f1078c;

    /* renamed from: d, reason: collision with root package name */
    public Object f1079d;

    /* renamed from: e, reason: collision with root package name */
    public Object f1080e;

    public /* synthetic */ V0(A.s0 s0Var, int i10) {
        this.f1076a = i10;
        this.f1080e = s0Var;
    }

    public static V0 G(Throwable th2, Rh.J j10) {
        Stack stack = new Stack();
        while (th2 != null) {
            stack.push(th2);
            th2 = th2.getCause();
        }
        V0 v02 = null;
        while (!stack.isEmpty()) {
            Throwable th3 = (Throwable) stack.pop();
            v02 = new V0(th3.getLocalizedMessage(), th3.getClass().getName(), j10.x(th3.getStackTrace()), v02, 19);
        }
        return v02;
    }

    public static void I(long j10, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : hashMap.entrySet()) {
            if (((Long) entry.getValue()).longValue() <= j10) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            hashMap.remove(arrayList.get(i10));
        }
    }

    public static ae.l m(List list, Map map, Comparator comparator) {
        V0 v02 = new V0(list, map);
        Collections.sort(list, comparator);
        ae.k kVar = new ae.k(list.size());
        int i10 = kVar.f19930b - 1;
        int size = list.size();
        while (i10 >= 0) {
            boolean z5 = (((long) (1 << i10)) & kVar.f19929a) == 0;
            int pow = (int) Math.pow(2.0d, i10);
            i10--;
            size -= pow;
            if (z5) {
                v02.n(2, pow, size);
            } else {
                v02.n(2, pow, size);
                size -= pow;
                v02.n(1, pow, size);
            }
        }
        ae.g gVar = (ae.i) v02.f1078c;
        if (gVar == null) {
            gVar = ae.f.f19921a;
        }
        return new ae.l(gVar, comparator);
    }

    public Ve.b A(String str) {
        if (!((ConcurrentHashMap) this.f1079d).containsKey(str)) {
            synchronized (this) {
                try {
                    if (!((ConcurrentHashMap) this.f1079d).containsKey(str)) {
                        try {
                            InputStream a2 = ((Ue.a) ((Re.b) this.f1080e)).a(str);
                            ((Ue.b) this.f1077b).getClass();
                            for (Re.h hVar : Ue.b.a(a2)) {
                                V2.r rVar = (V2.r) this.f1078c;
                                Ve.a aVar = (Ve.a) rVar.f16521c;
                                if (((String) ((V2.f) aVar.f17034c).m(hVar)).equals("001")) {
                                    ((Ve.a) rVar.f16520b).d(hVar);
                                } else {
                                    aVar.d(hVar);
                                }
                            }
                            ((ConcurrentHashMap) this.f1079d).put(str, str);
                        } catch (IllegalArgumentException | IllegalStateException e10) {
                            throw new IllegalStateException("Failed to read file " + str, e10);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return (V2.r) this.f1078c;
    }

    public String B() {
        return (String) this.f1080e;
    }

    public String C() {
        return (String) this.f1077b;
    }

    public AbstractC0159s E(long j10, AbstractC0159s abstractC0159s, AbstractC0159s abstractC0159s2) {
        if (((AbstractC0159s) this.f1078c) == null) {
            this.f1078c = abstractC0159s.c();
        }
        AbstractC0159s abstractC0159s3 = (AbstractC0159s) this.f1078c;
        if (abstractC0159s3 == null) {
            Intrinsics.k("velocityVector");
            throw null;
        }
        int b7 = abstractC0159s3.b();
        for (int i10 = 0; i10 < b7; i10++) {
            AbstractC0159s abstractC0159s4 = (AbstractC0159s) this.f1078c;
            if (abstractC0159s4 == null) {
                Intrinsics.k("velocityVector");
                throw null;
            }
            A.s0 s0Var = (A.s0) this.f1080e;
            abstractC0159s.getClass();
            long j11 = j10 / 1000000;
            A.h0 a2 = ((A.i0) s0Var.f200b).a(abstractC0159s2.a(i10));
            long j12 = a2.f138c;
            abstractC0159s4.e((((Math.signum(a2.f136a) * AbstractC0034c.a(j12 > 0 ? j11 / j12 : 1.0f).f98b) * a2.f137b) / j12) * 1000.0f, i10);
        }
        AbstractC0159s abstractC0159s5 = (AbstractC0159s) this.f1078c;
        if (abstractC0159s5 != null) {
            return abstractC0159s5;
        }
        Intrinsics.k("velocityVector");
        throw null;
    }

    public boolean F(Ok.t tVar) {
        if (Intrinsics.areEqual((Ok.t) this.f1077b, tVar)) {
            return true;
        }
        V0 v02 = (V0) this.f1080e;
        return v02 != null ? v02.F(tVar) : false;
    }

    @Override // H3.m
    public int H() {
        switch (this.f1076a) {
        }
        return 2;
    }

    public M2.b J(List list) {
        M2.b bVar;
        HashMap hashMap = (HashMap) this.f1078c;
        ArrayList e10 = e(list);
        if (e10.size() < 2) {
            Iterator it = e10.iterator();
            return (M2.b) (it.hasNext() ? it.next() : null);
        }
        Collections.sort(e10, new I3.d(3));
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        int i11 = ((M2.b) e10.get(0)).f10061c;
        int i12 = 0;
        while (true) {
            if (i12 >= e10.size()) {
                break;
            }
            M2.b bVar2 = (M2.b) e10.get(i12);
            if (i11 == bVar2.f10061c) {
                arrayList.add(new Pair(bVar2.f10060b, Integer.valueOf(bVar2.f10062d)));
                i12++;
            } else if (arrayList.size() == 1) {
                return (M2.b) e10.get(0);
            }
        }
        M2.b bVar3 = (M2.b) hashMap.get(arrayList);
        if (bVar3 != null) {
            return bVar3;
        }
        List subList = e10.subList(0, arrayList.size());
        int i13 = 0;
        for (int i14 = 0; i14 < subList.size(); i14++) {
            i13 += ((M2.b) subList.get(i14)).f10062d;
        }
        int nextInt = ((Random) this.f1079d).nextInt(i13);
        int i15 = 0;
        while (true) {
            if (i10 >= subList.size()) {
                bVar = (M2.b) AbstractC3588u.i(subList);
                break;
            }
            bVar = (M2.b) subList.get(i10);
            i15 += bVar.f10062d;
            if (nextInt < i15) {
                break;
            }
            i10++;
        }
        hashMap.put(arrayList, bVar);
        return bVar;
    }

    public void K(C0596o c0596o) {
        if (((M0.B) this.f1077b) == M0.B.f9933b) {
            InterfaceC0716w interfaceC0716w = (InterfaceC0716w) this.f1080e;
            if (interfaceC0716w == null) {
                throw new IllegalStateException("layoutCoordinates not set");
            }
            M0.v.h(c0596o, interfaceC0716w.O(0L), new M0.C((M0.D) this.f1079d, 1), true);
        }
        this.f1077b = M0.B.f9934c;
    }

    public G2 L(V0 v02, C2130b5... c2130b5Arr) {
        G2 g22 = G2.f29674n0;
        for (C2130b5 c2130b5 : c2130b5Arr) {
            g22 = Mj.a.a0(c2130b5);
            K0.c.c0((V0) this.f1078c);
            if ((g22 instanceof H2) || (g22 instanceof F2)) {
                g22 = ((M2) this.f1080e).d(v02, g22);
            }
        }
        return g22;
    }

    public G2 M(G2 g22) {
        return ((M2) this.f1077b).d(this, g22);
    }

    public G2 N(C2284r0 c2284r0) {
        G2 g22 = G2.f29674n0;
        Iterator A9 = c2284r0.A();
        while (A9.hasNext()) {
            g22 = ((M2) this.f1077b).d(this, c2284r0.D(((Integer) A9.next()).intValue()));
            if (g22 instanceof com.google.android.gms.internal.measurement.Y0) {
                break;
            }
        }
        return g22;
    }

    public V0 O() {
        return new V0(this, (M2) this.f1077b);
    }

    public boolean P(String str) {
        if (((HashMap) this.f1078c).containsKey(str)) {
            return true;
        }
        V0 v02 = (V0) this.f1080e;
        if (v02 != null) {
            return v02.P(str);
        }
        return false;
    }

    public void Q(String str, G2 g22) {
        V0 v02;
        HashMap hashMap = (HashMap) this.f1078c;
        if (!hashMap.containsKey(str) && (v02 = (V0) this.f1080e) != null && v02.P(str)) {
            v02.Q(str, g22);
        } else {
            if (((HashMap) this.f1079d).containsKey(str)) {
                return;
            }
            if (g22 == null) {
                hashMap.remove(str);
            } else {
                hashMap.put(str, g22);
            }
        }
    }

    public void R(String str, G2 g22) {
        HashMap hashMap = (HashMap) this.f1078c;
        if (((HashMap) this.f1079d).containsKey(str)) {
            return;
        }
        if (g22 == null) {
            hashMap.remove(str);
        } else {
            hashMap.put(str, g22);
        }
    }

    public G2 S(String str) {
        HashMap hashMap = (HashMap) this.f1078c;
        if (hashMap.containsKey(str)) {
            return (G2) hashMap.get(str);
        }
        V0 v02 = (V0) this.f1080e;
        if (v02 != null) {
            return v02.S(str);
        }
        throw new IllegalArgumentException(j0.f.h(str, " is not defined"));
    }

    @Override // B.R0
    public long b(AbstractC0159s abstractC0159s, AbstractC0159s abstractC0159s2, AbstractC0159s abstractC0159s3) {
        int b7 = abstractC0159s.b();
        long j10 = 0;
        for (int i10 = 0; i10 < b7; i10++) {
            j10 = Math.max(j10, ((A.s0) this.f1080e).D(i10).e(abstractC0159s.a(i10), abstractC0159s2.a(i10), abstractC0159s3.a(i10)));
        }
        return j10;
    }

    public synchronized void c(C6.f fVar, E6.x xVar) {
        C0289c c0289c = (C0289c) ((HashMap) this.f1077b).put(fVar, new C0289c(fVar, xVar, (ReferenceQueue) this.f1078c));
        if (c0289c != null) {
            c0289c.f4005c = null;
            c0289c.clear();
        }
    }

    @Override // md.InterfaceC4249z
    public ListenableFuture call() {
        int i10 = this.f1076a;
        md.D d7 = md.D.f51784a;
        int i11 = 4;
        switch (i10) {
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                final C0871h0 c0871h0 = (C0871h0) this.f1080e;
                final int i12 = 0;
                final C4243t e10 = md.M.e((ListenableFuture) this.f1077b, new N7(c0871h0, i12), d7);
                final C4243t e11 = md.M.e(e10, (P6) this.f1078c, (Executor) this.f1079d);
                InterfaceC4223A interfaceC4223A = new InterfaceC4223A() { // from class: com.google.android.gms.internal.measurement.P7
                    @Override // md.InterfaceC4223A
                    public final ListenableFuture apply(Object obj) {
                        switch (i12) {
                            case 0:
                                C0871h0 c0871h02 = (C0871h0) c0871h0;
                                C4243t c4243t = (C4243t) e10;
                                C4243t c4243t2 = (C4243t) e11;
                                if (md.M.a(c4243t).equals(md.M.a(c4243t2))) {
                                    return md.M.b(obj);
                                }
                                P6 p62 = new P6(2, c0871h02, c4243t2);
                                int i13 = AbstractC2332v8.f30472a;
                                C4243t e12 = md.M.e(c4243t2, new P6(4, AbstractC2173f8.a(), p62), (md.Y) c0871h02.f14818e);
                                synchronized (c0871h02.f14822i) {
                                }
                                return e12;
                            default:
                                K7 k72 = (K7) c0871h0;
                                return k72.f29788c.s((P6) e10, (Executor) e11);
                        }
                    }
                };
                int i13 = AbstractC2332v8.f30472a;
                return md.M.e(e11, new P6(i11, AbstractC2173f8.a(), interfaceC4223A), d7);
            default:
                final K7 k72 = (K7) this.f1080e;
                final P6 p62 = (P6) this.f1078c;
                final Executor executor = (Executor) this.f1079d;
                final int i14 = 1;
                InterfaceC4223A interfaceC4223A2 = new InterfaceC4223A() { // from class: com.google.android.gms.internal.measurement.P7
                    @Override // md.InterfaceC4223A
                    public final ListenableFuture apply(Object obj) {
                        switch (i14) {
                            case 0:
                                C0871h0 c0871h02 = (C0871h0) k72;
                                C4243t c4243t = (C4243t) p62;
                                C4243t c4243t2 = (C4243t) executor;
                                if (md.M.a(c4243t).equals(md.M.a(c4243t2))) {
                                    return md.M.b(obj);
                                }
                                P6 p622 = new P6(2, c0871h02, c4243t2);
                                int i132 = AbstractC2332v8.f30472a;
                                C4243t e12 = md.M.e(c4243t2, new P6(4, AbstractC2173f8.a(), p622), (md.Y) c0871h02.f14818e);
                                synchronized (c0871h02.f14822i) {
                                }
                                return e12;
                            default:
                                K7 k722 = (K7) k72;
                                return k722.f29788c.s((P6) p62, (Executor) executor);
                        }
                    }
                };
                int i15 = AbstractC2332v8.f30472a;
                return md.M.e((AbstractC4242s) this.f1077b, new P6(i11, AbstractC2173f8.a(), interfaceC4223A2), d7);
        }
    }

    public void d(String str, String str2) {
        this.f1079d = ((String) this.f1079d) + (((String) this.f1079d).length() == 0 ? "?" : ContainerUtils.FIELD_DELIMITER) + str + '=' + str2;
    }

    public ArrayList e(List list) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = (HashMap) this.f1080e;
        I(elapsedRealtime, hashMap);
        HashMap hashMap2 = (HashMap) this.f1077b;
        I(elapsedRealtime, hashMap2);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            M2.b bVar = (M2.b) list.get(i10);
            if (!hashMap.containsKey(bVar.f10060b) && !hashMap2.containsKey(Integer.valueOf(bVar.f10061c))) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    @Override // ge.c
    public Object f(C2957h c2957h, Object obj, Object obj2) {
        if (((ge.d) this.f1080e).s(c2957h) != null) {
            return null;
        }
        ((ArrayList) this.f1077b).add(new ge.e(((C2957h) this.f1078c).n(c2957h), ((le.r) this.f1079d).p0(c2957h)));
        return null;
    }

    @Override // wj.InterfaceC5121a
    public Object get() {
        switch (this.f1076a) {
            case 2:
                Tc.e eVar = (Tc.e) this.f1080e;
                L8.a containerMapper = (L8.a) ((InterfaceC4725d) this.f1077b).get();
                L8.a textLabelStyleMapper = (L8.a) ((InterfaceC4725d) this.f1078c).get();
                L8.a inputFieldStyleMapper = (L8.a) ((InterfaceC4725d) this.f1079d).get();
                eVar.getClass();
                Intrinsics.d(containerMapper, "containerMapper");
                Intrinsics.d(textLabelStyleMapper, "textLabelStyleMapper");
                Intrinsics.d(inputFieldStyleMapper, "inputFieldStyleMapper");
                return new V9.e(containerMapper, textLabelStyleMapper, inputFieldStyleMapper);
            case 3:
                yl.k kVar = (yl.k) ((A8.d) this.f1080e).get();
                InterfaceC5406c challengeRepository = (InterfaceC5406c) ((InterfaceC4725d) this.f1077b).get();
                InterfaceC5404a authInfoRepository = (InterfaceC5404a) ((InterfaceC4725d) this.f1078c).get();
                K8.c logger = (K8.c) ((C4724c) this.f1079d).f54621a;
                Intrinsics.d(challengeRepository, "challengeRepository");
                Intrinsics.d(authInfoRepository, "authInfoRepository");
                Intrinsics.d(logger, "logger");
                return new O9.d(kVar, challengeRepository, authInfoRepository, logger);
            default:
                L6.E e10 = new L6.E(14);
                yl.k kVar2 = (yl.k) ((A8.d) this.f1080e).get();
                PrimitiveStateFlowRepository jwtTokenRepository = (PrimitiveStateFlowRepository) ((InterfaceC4725d) this.f1077b).get();
                K8.a logDetails = (K8.a) ((C4724c) this.f1078c).f54621a;
                K8.c logger2 = (K8.c) ((C4724c) this.f1079d).f54621a;
                Intrinsics.d(jwtTokenRepository, "jwtTokenRepository");
                Intrinsics.d(logDetails, "logDetails");
                Intrinsics.d(logger2, "logger");
                return new O9.n(e10, kVar2, jwtTokenRepository, logger2, logDetails);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x028b  */
    @Override // H3.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void h(byte[] r41, int r42, int r43, H3.l r44, C2.InterfaceC0214g r45) {
        /*
            Method dump skipped, instructions count: 1332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: B.V0.h(byte[], int, int, H3.l, C2.g):void");
    }

    public ae.g i(int i10, int i11) {
        Map map = (Map) this.f1077b;
        List list = (List) this.f1080e;
        if (i11 == 0) {
            return ae.f.f19921a;
        }
        if (i11 == 1) {
            Object obj = list.get(i10);
            return new ae.e(obj, map.get(obj), null, null);
        }
        int i12 = i11 / 2;
        int i13 = i10 + i12;
        ae.g i14 = i(i10, i12);
        ae.g i15 = i(i13 + 1, i12);
        Object obj2 = list.get(i13);
        return new ae.e(obj2, map.get(obj2), i14, i15);
    }

    @Override // B.R0
    public AbstractC0159s j(AbstractC0159s abstractC0159s, AbstractC0159s abstractC0159s2, AbstractC0159s abstractC0159s3) {
        if (((AbstractC0159s) this.f1079d) == null) {
            this.f1079d = abstractC0159s3.c();
        }
        AbstractC0159s abstractC0159s4 = (AbstractC0159s) this.f1079d;
        if (abstractC0159s4 == null) {
            Intrinsics.k("endVelocityVector");
            throw null;
        }
        int b7 = abstractC0159s4.b();
        for (int i10 = 0; i10 < b7; i10++) {
            AbstractC0159s abstractC0159s5 = (AbstractC0159s) this.f1079d;
            if (abstractC0159s5 == null) {
                Intrinsics.k("endVelocityVector");
                throw null;
            }
            abstractC0159s5.e(((A.s0) this.f1080e).D(i10).b(abstractC0159s.a(i10), abstractC0159s2.a(i10), abstractC0159s3.a(i10)), i10);
        }
        AbstractC0159s abstractC0159s6 = (AbstractC0159s) this.f1079d;
        if (abstractC0159s6 != null) {
            return abstractC0159s6;
        }
        Intrinsics.k("endVelocityVector");
        throw null;
    }

    @Override // Mk.e
    public C0604d k(C5431b classId) {
        Intrinsics.d(classId, "classId");
        C4991j c4991j = (C4991j) ((LinkedHashMap) this.f1079d).get(classId);
        if (c4991j == null) {
            return null;
        }
        C2912h0 c2912h0 = (C2912h0) this.f1080e;
        C5070a c5070a = (C5070a) this.f1077b;
        ((Mk.k) this.f1078c).invoke(classId);
        return new C0604d(c2912h0, c4991j, c5070a, InterfaceC1170N.f20014i0);
    }

    public void n(int i10, int i11, int i12) {
        Map map = (Map) this.f1077b;
        ae.g i13 = i(i12 + 1, i11 - 1);
        Object obj = ((List) this.f1080e).get(i12);
        ae.i hVar = i10 == 1 ? new ae.h(obj, map.get(obj), null, i13) : new ae.e(obj, map.get(obj), null, i13);
        if (((ae.i) this.f1078c) == null) {
            this.f1078c = hVar;
            this.f1079d = hVar;
        } else {
            ((ae.i) this.f1079d).r(hVar);
            this.f1079d = hVar;
        }
    }

    public void o(C0289c c0289c) {
        E6.E e10;
        synchronized (this) {
            ((HashMap) this.f1077b).remove(c0289c.f4003a);
            if (c0289c.f4004b && (e10 = c0289c.f4005c) != null) {
                ((E6.o) this.f1079d).d(c0289c.f4003a, new E6.x(e10, true, false, c0289c.f4003a, (E6.o) this.f1079d));
            }
        }
    }

    @Override // B.R0
    public AbstractC0159s p(long j10, AbstractC0159s abstractC0159s, AbstractC0159s abstractC0159s2, AbstractC0159s abstractC0159s3) {
        if (((AbstractC0159s) this.f1078c) == null) {
            this.f1078c = abstractC0159s3.c();
        }
        AbstractC0159s abstractC0159s4 = (AbstractC0159s) this.f1078c;
        if (abstractC0159s4 == null) {
            Intrinsics.k("velocityVector");
            throw null;
        }
        int b7 = abstractC0159s4.b();
        for (int i10 = 0; i10 < b7; i10++) {
            AbstractC0159s abstractC0159s5 = (AbstractC0159s) this.f1078c;
            if (abstractC0159s5 == null) {
                Intrinsics.k("velocityVector");
                throw null;
            }
            abstractC0159s5.e(((A.s0) this.f1080e).D(i10).d(j10, abstractC0159s.a(i10), abstractC0159s2.a(i10), abstractC0159s3.a(i10)), i10);
        }
        AbstractC0159s abstractC0159s6 = (AbstractC0159s) this.f1078c;
        if (abstractC0159s6 != null) {
            return abstractC0159s6;
        }
        Intrinsics.k("velocityVector");
        throw null;
    }

    public void q(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) ((y.U) this.f1077b).get(obj);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i10 = 0; i10 < size; i10++) {
                q(arrayList2.get(i10), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    public void r(C0596o c0596o, boolean z5) {
        M0.D d7 = (M0.D) this.f1079d;
        List list = c0596o.f10011a;
        List list2 = list;
        int size = list2.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((M0.w) list.get(i10)).b()) {
                K(c0596o);
                return;
            }
        }
        InterfaceC0716w interfaceC0716w = (InterfaceC0716w) this.f1080e;
        if (interfaceC0716w == null) {
            throw new IllegalStateException("layoutCoordinates not set");
        }
        M0.v.h(c0596o, interfaceC0716w.O(0L), new C0038g(3, this, d7), false);
        if (((M0.B) this.f1077b) == M0.B.f9933b) {
            if (z5) {
                int size2 = list2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    ((M0.w) list.get(i11)).a();
                }
            }
            R6.p pVar = c0596o.f10012b;
            if (pVar != null) {
                pVar.f13780b = !d7.f9940c;
            }
        }
    }

    @Override // B.R0
    public AbstractC0159s s(long j10, AbstractC0159s abstractC0159s, AbstractC0159s abstractC0159s2, AbstractC0159s abstractC0159s3) {
        if (((AbstractC0159s) this.f1077b) == null) {
            this.f1077b = abstractC0159s.c();
        }
        AbstractC0159s abstractC0159s4 = (AbstractC0159s) this.f1077b;
        if (abstractC0159s4 == null) {
            Intrinsics.k("valueVector");
            throw null;
        }
        int b7 = abstractC0159s4.b();
        for (int i10 = 0; i10 < b7; i10++) {
            AbstractC0159s abstractC0159s5 = (AbstractC0159s) this.f1077b;
            if (abstractC0159s5 == null) {
                Intrinsics.k("valueVector");
                throw null;
            }
            abstractC0159s5.e(((A.s0) this.f1080e).D(i10).c(j10, abstractC0159s.a(i10), abstractC0159s2.a(i10), abstractC0159s3.a(i10)), i10);
        }
        AbstractC0159s abstractC0159s6 = (AbstractC0159s) this.f1077b;
        if (abstractC0159s6 != null) {
            return abstractC0159s6;
        }
        Intrinsics.k("valueVector");
        throw null;
    }

    public InterfaceC1186e t(C5431b classId, List typeParametersCount) {
        Intrinsics.d(classId, "classId");
        Intrinsics.d(typeParametersCount, "typeParametersCount");
        return (InterfaceC1186e) ((Pk.e) this.f1079d).invoke(new C1157A(classId, typeParametersCount));
    }

    public Integer u() {
        return (Integer) this.f1080e;
    }

    public C2959j v() {
        return (C2959j) this.f1078c;
    }

    public C2959j w() {
        return (C2959j) this.f1079d;
    }

    public String x() {
        return (String) this.f1078c;
    }

    public String y() {
        return (String) this.f1079d;
    }

    public C2959j z() {
        return (C2959j) this.f1077b;
    }

    public /* synthetic */ V0(Tc.e eVar, InterfaceC4723b interfaceC4723b, InterfaceC4725d interfaceC4725d, InterfaceC4725d interfaceC4725d2, C4724c c4724c, int i10) {
        this.f1076a = i10;
        this.f1080e = interfaceC4723b;
        this.f1077b = interfaceC4725d;
        this.f1078c = interfaceC4725d2;
        this.f1079d = c4724c;
    }

    public /* synthetic */ V0(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.f1076a = i10;
        this.f1080e = obj;
        this.f1077b = obj2;
        this.f1078c = obj3;
        this.f1079d = obj4;
    }

    public V0(V0 v02, M2 m22) {
        this.f1076a = 27;
        this.f1078c = new HashMap();
        this.f1079d = new HashMap();
        this.f1080e = v02;
        this.f1077b = m22;
    }

    public V0(Handler handler, C0230c c0230c) {
        this.f1076a = 20;
        this.f1080e = handler;
        this.f1077b = c0230c;
        this.f1078c = new LinkedHashMap();
        this.f1079d = new LinkedHashMap();
    }

    public V0(Pk.l lVar, InterfaceC1206y module) {
        this.f1076a = 23;
        Intrinsics.d(module, "module");
        this.f1080e = lVar;
        this.f1077b = module;
        this.f1078c = lVar.c(new C1159C(this, 1));
        this.f1079d = lVar.c(new C1159C(this, 0));
    }

    public V0(uk.E e10, C2912h0 c2912h0, C5070a c5070a, Mk.k kVar) {
        int collectionSizeOrDefault;
        this.f1076a = 12;
        this.f1080e = c2912h0;
        this.f1077b = c5070a;
        this.f1078c = kVar;
        List list = e10.f55985g;
        Intrinsics.c(list, "proto.class_List");
        List list2 = list;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
        int l10 = kotlin.collections.z.l(collectionSizeOrDefault);
        LinkedHashMap linkedHashMap = new LinkedHashMap(l10 < 16 ? 16 : l10);
        for (Object obj : list2) {
            linkedHashMap.put(jc.g.w((C2912h0) this.f1080e, ((C4991j) obj).f56309e), obj);
        }
        this.f1079d = linkedHashMap;
    }

    public V0(int i10) {
        this.f1076a = i10;
        switch (i10) {
            case 7:
                ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactoryC0288b(0));
                this.f1077b = new HashMap();
                this.f1078c = new ReferenceQueue();
                this.f1080e = newSingleThreadExecutor;
                newSingleThreadExecutor.execute(new Dc.f(1, this));
                break;
            case 9:
                this.f1080e = new C2.y();
                this.f1077b = new C2.y();
                this.f1078c = new K3.a();
                break;
            case 10:
                Random random = new Random();
                this.f1078c = new HashMap();
                this.f1079d = random;
                this.f1080e = new HashMap();
                this.f1077b = new HashMap();
                break;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                M2 m22 = new M2(0);
                this.f1080e = m22;
                V0 v02 = new V0((V0) null, m22);
                this.f1078c = v02;
                this.f1077b = v02.O();
                V2 v22 = new V2(2);
                this.f1079d = v22;
                v02.Q("require", new C2193h8(v22));
                ((HashMap) v22.f30021b).put("internal.platform", A3.f29590a);
                v02.Q("runtime.counter", new C2305t1(Double.valueOf(0.0d)));
                break;
            default:
                this.f1080e = new Q1.e(10);
                this.f1077b = new y.U(0);
                this.f1078c = new ArrayList();
                this.f1079d = new HashSet();
                break;
        }
    }

    public V0(KSerializer kSerializer) {
        this.f1076a = 18;
        this.f1078c = "";
        this.f1079d = "";
        this.f1080e = kSerializer;
        this.f1077b = kSerializer.getDescriptor().h();
    }

    public V0(Re.b bVar, Ue.b bVar2, V2.r rVar) {
        this.f1076a = 17;
        this.f1080e = bVar;
        this.f1077b = bVar2;
        this.f1078c = rVar;
        this.f1079d = new ConcurrentHashMap();
    }

    public V0(M0.D d7) {
        this.f1076a = 11;
        this.f1079d = d7;
        this.f1077b = M0.B.f9932a;
    }

    public V0(List list) {
        int i10;
        this.f1076a = 14;
        this.f1080e = new C2.y();
        this.f1077b = new C2.y();
        P3.a aVar = new P3.a();
        this.f1078c = aVar;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = C2.P.f2293a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split = str2.substring(9).split(",", -1);
                aVar.f12210d = new int[split.length];
                for (int i11 = 0; i11 < split.length; i11++) {
                    int[] iArr = aVar.f12210d;
                    try {
                        i10 = Integer.parseInt(split[i11].trim(), 16);
                    } catch (RuntimeException e10) {
                        AbstractC0209b.h("VobsubParser", "Parsing color failed", e10);
                        i10 = 0;
                    }
                    iArr[i11] = i10;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split2 = str2.substring(6).trim().split(Param.f34045X, -1);
                if (split2.length != 2) {
                    AbstractC0209b.g("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        aVar.f12211e = Integer.parseInt(split2[0]);
                        aVar.f12212f = Integer.parseInt(split2[1]);
                        aVar.f12208b = true;
                    } catch (RuntimeException e11) {
                        AbstractC0209b.h("VobsubParser", "Parsing IDX failed", e11);
                    }
                }
            }
        }
    }

    public V0(List list, Map map) {
        this.f1076a = 22;
        this.f1080e = list;
        this.f1077b = map;
    }

    public V0(hd.l0 l0Var, D2.l lVar, Y.i iVar, D2.l lVar2) {
        Object obj;
        this.f1076a = 6;
        if (l0Var != null) {
            obj = hd.J.D(l0Var);
        } else {
            hd.F f6 = hd.J.f46228b;
            obj = hd.l0.f46302e;
        }
        this.f1080e = obj;
        this.f1077b = lVar;
        this.f1078c = iVar;
        this.f1079d = lVar2;
    }

    public V0(Ok.j jVar) {
        int collectionSizeOrDefault;
        this.f1076a = 13;
        this.f1079d = jVar;
        List list = jVar.f11502e.f56322t;
        Intrinsics.c(list, "classProto.enumEntryList");
        List list2 = list;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
        int l10 = kotlin.collections.z.l(collectionSizeOrDefault);
        LinkedHashMap linkedHashMap = new LinkedHashMap(l10 < 16 ? 16 : l10);
        for (Object obj : list2) {
            linkedHashMap.put(jc.g.y((InterfaceC5126e) jVar.f11509l.f1729c, ((C5000t) obj).f56381d), obj);
        }
        this.f1080e = linkedHashMap;
        Ok.j jVar2 = (Ok.j) this.f1079d;
        this.f1077b = ((Mk.i) jVar2.f11509l.f1728b).f10372a.d(new C0038g(4, this, jVar2));
        this.f1078c = ((Mk.i) ((Ok.j) this.f1079d).f11509l.f1728b).f10372a.b(new A.D(11, this));
    }

    public V0(AudioTrack audioTrack, C3.c cVar) {
        this.f1076a = 8;
        this.f1080e = audioTrack;
        this.f1077b = cVar;
        Handler q5 = C2.P.q(null);
        this.f1078c = q5;
        AudioRouting.OnRoutingChangedListener onRoutingChangedListener = new AudioRouting.OnRoutingChangedListener() { // from class: K2.E
            @Override // android.media.AudioRouting.OnRoutingChangedListener
            public final void onRoutingChanged(AudioRouting audioRouting) {
                V0 v02 = V0.this;
                if (((E) v02.f1079d) == null) {
                    return;
                }
                AbstractC0209b.e().execute(new Aa.c(18, v02, audioRouting));
            }
        };
        this.f1079d = onRoutingChangedListener;
        audioTrack.addOnRoutingChangedListener(onRoutingChangedListener, q5);
    }

    public V0(String str, String[] strArr, String str2, Rh.I i10) {
        this.f1076a = 16;
        this.f1080e = str;
        this.f1077b = strArr;
        this.f1079d = str2;
        this.f1078c = i10;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public V0(B b7) {
        this(new A.s0(8, b7), 0);
        this.f1076a = 0;
    }
}
