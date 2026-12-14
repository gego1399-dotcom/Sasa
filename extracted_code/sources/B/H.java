package B;

import F.C0326c0;
import F.C0336h0;
import F.C0343l;
import L.C0573p;
import Vl.InterfaceC1021l;
import android.bluetooth.BluetoothDevice;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import d1.C2834e;
import d1.C2836g;
import h0.InterfaceC3475b0;
import i1.C3640C;
import i1.C3652h;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
public final /* synthetic */ class H implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1007a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1008b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1009c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1010d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1011e;

    public /* synthetic */ H(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.f1007a = i10;
        this.f1008b = obj;
        this.f1009c = obj2;
        this.f1010d = obj3;
        this.f1011e = obj4;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i10 = this.f1007a;
        r2 = false;
        r2 = false;
        boolean z5 = false;
        Object obj2 = this.f1011e;
        Object obj3 = this.f1010d;
        Object obj4 = this.f1009c;
        Object obj5 = this.f1008b;
        switch (i10) {
            case 0:
                K k10 = (K) obj4;
                kotlin.jvm.internal.t tVar = (kotlin.jvm.internal.t) obj3;
                dl.G g8 = (dl.G) obj2;
                long longValue = ((Long) obj).longValue();
                h0.O0 o02 = (h0.O0) ((InterfaceC3475b0) obj5).getValue();
                long longValue2 = o02 != null ? ((Number) o02.getValue()).longValue() : longValue;
                long j10 = k10.f1032c;
                j0.e eVar = k10.f1030a;
                if (j10 == Long.MIN_VALUE || tVar.f50899a != AbstractC0168w0.g(g8.getCoroutineContext())) {
                    k10.f1032c = longValue;
                    Object[] objArr = eVar.f49735a;
                    int i11 = eVar.f49737c;
                    for (int i12 = 0; i12 < i11; i12++) {
                        ((G) objArr[i12]).f1001g = true;
                    }
                    tVar.f50899a = AbstractC0168w0.g(g8.getCoroutineContext());
                }
                float f6 = tVar.f50899a;
                if (f6 == BitmapDescriptorFactory.HUE_RED) {
                    Object[] objArr2 = eVar.f49735a;
                    int i13 = eVar.f49737c;
                    for (int i14 = 0; i14 < i13; i14++) {
                        G g9 = (G) objArr2[i14];
                        ((h0.H0) g9.f998d).setValue(g9.f999e.f1310c);
                        g9.f1001g = true;
                    }
                } else {
                    long j11 = (long) ((longValue2 - k10.f1032c) / f6);
                    Object[] objArr3 = eVar.f49735a;
                    int i15 = eVar.f49737c;
                    boolean z6 = true;
                    for (int i16 = 0; i16 < i15; i16++) {
                        G g10 = (G) objArr3[i16];
                        if (!g10.f1000f) {
                            ((h0.H0) g10.f1003i.f1031b).setValue(Boolean.FALSE);
                            if (g10.f1001g) {
                                g10.f1001g = false;
                                g10.f1002h = j11;
                            }
                            long j12 = j11 - g10.f1002h;
                            ((h0.H0) g10.f998d).setValue(g10.f999e.f(j12));
                            g10.f1000f = g10.f999e.c(j12);
                        }
                        if (!g10.f1000f) {
                            z6 = false;
                        }
                    }
                    ((h0.H0) k10.f1033d).setValue(Boolean.valueOf(!z6));
                }
                return Unit.INSTANCE;
            case 1:
                C2836g c2836g = (C2836g) obj5;
                Function0 function0 = (Function0) obj4;
                Function0 function02 = (Function0) obj3;
                Function0 function03 = (Function0) obj2;
                int intValue = ((Integer) obj).intValue();
                if (((C2834e) CollectionsKt.L(c2836g.b(intValue, intValue, "terms"))) != null) {
                    function0.invoke();
                }
                if (((C2834e) CollectionsKt.L(c2836g.b(intValue, intValue, "privacy"))) != null) {
                    function02.invoke();
                }
                if (((C2834e) CollectionsKt.L(c2836g.b(intValue, intValue, "optout"))) != null && function03 != null) {
                    function03.invoke();
                }
                return Unit.INSTANCE;
            case 2:
                kotlin.jvm.internal.t tVar2 = (kotlin.jvm.internal.t) obj3;
                C0343l c0343l = (C0343l) obj2;
                C0146l c0146l = (C0146l) obj;
                float floatValue = ((Number) ((h0.H0) c0146l.f1223e).getValue()).floatValue() - tVar2.f50899a;
                float a2 = ((F.B0) obj5).a(floatValue);
                tVar2.f50899a = ((Number) ((h0.H0) c0146l.f1223e).getValue()).floatValue();
                ((kotlin.jvm.internal.t) obj4).f50899a = ((Number) c0146l.f1219a.f1067b.invoke(c0146l.f1224f)).floatValue();
                if (Math.abs(floatValue - a2) > 0.5f) {
                    ((h0.H0) c0146l.f1227i).setValue(Boolean.FALSE);
                    c0146l.f1222d.invoke();
                }
                c0343l.getClass();
                return Unit.INSTANCE;
            case 3:
                kotlin.jvm.internal.t tVar3 = (kotlin.jvm.internal.t) obj3;
                C0336h0 c0336h0 = (C0336h0) obj5;
                F.D0 d02 = (F.D0) obj4;
                C0326c0 c0326c0 = (C0326c0) obj2;
                C0146l c0146l2 = (C0146l) obj;
                InterfaceC3475b0 interfaceC3475b0 = c0146l2.f1223e;
                Function0 function04 = c0146l2.f1222d;
                InterfaceC3475b0 interfaceC3475b02 = c0146l2.f1227i;
                float floatValue2 = ((Number) ((h0.H0) interfaceC3475b0).getValue()).floatValue() - tVar3.f50899a;
                if (!F.X.a(floatValue2)) {
                    if (!F.X.a(floatValue2 - c0336h0.c(d02, floatValue2))) {
                        ((h0.H0) interfaceC3475b02).setValue(Boolean.FALSE);
                        function04.invoke();
                        return Unit.INSTANCE;
                    }
                    tVar3.f50899a += floatValue2;
                }
                if (((Boolean) c0326c0.invoke(Float.valueOf(tVar3.f50899a))).booleanValue()) {
                    ((h0.H0) interfaceC3475b02).setValue(Boolean.FALSE);
                    function04.invoke();
                }
                return Unit.INSTANCE;
            case 4:
                L.z zVar = (L.z) obj5;
                A6.c cVar = new A6.c();
                cVar.f655b = (C0573p) obj4;
                cVar.f656c = (Q0.n0) obj3;
                cVar.f657d = (L.L) obj2;
                cVar.f654a = true;
                zVar.f9510c = cVar;
                return new H9.k(2, zVar);
            case 5:
                P.Z z10 = (P.Z) obj5;
                i1.x xVar = (i1.x) obj4;
                i1.w wVar = (i1.w) obj3;
                i1.k kVar = (i1.k) obj2;
                if (z10.b()) {
                    C3652h c3652h = z10.f11753d;
                    P.A a10 = z10.f11768v;
                    P.A a11 = z10.f11769w;
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    C0124a c0124a = new C0124a(c3652h, a10, objectRef, 9);
                    i1.r rVar = xVar.f46640a;
                    rVar.f(wVar, kVar, c0124a, a11);
                    C3640C c3640c = new C3640C(xVar, rVar);
                    xVar.f46641b.set(c3640c);
                    objectRef.f50892a = c3640c;
                    z10.f11754e = c3640c;
                }
                return new P.I();
            case 6:
                Bi.d dVar = (Bi.d) obj3;
                Aj.k kVar2 = (Aj.k) obj2;
                try {
                    ((kotlin.jvm.internal.u) obj5).f50900a = ((InterfaceC1021l) obj4).read((ByteBuffer) obj);
                    return Unit.INSTANCE;
                } finally {
                }
            default:
                LinkedHashMap linkedHashMap = (LinkedHashMap) obj5;
                CountDownLatch countDownLatch = (CountDownLatch) obj3;
                List list = (List) obj2;
                List list2 = (List) obj;
                int i17 = ug.v0.f55782F;
                String address = ((BluetoothDevice) obj4).getAddress();
                if (list2 != null) {
                    List list3 = list2;
                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                        Iterator it = list3.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (list.contains((String) it.next())) {
                                    z5 = true;
                                }
                            }
                        }
                    }
                }
                linkedHashMap.put(address, Boolean.valueOf(z5));
                countDownLatch.countDown();
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ H(kotlin.jvm.internal.t tVar, Object obj, Object obj2, Object obj3, int i10) {
        this.f1007a = i10;
        this.f1010d = tVar;
        this.f1008b = obj;
        this.f1009c = obj2;
        this.f1011e = obj3;
    }
}
