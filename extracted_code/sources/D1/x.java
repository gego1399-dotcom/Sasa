package d1;

import A0.C0076u;
import A0.P;
import Rj.InterfaceC0848d;
import android.app.Activity;
import android.content.Intent;
import com.checkout.components.redirecthandler.customtab.RedirectAuthTabActivity;
import com.google.android.recaptcha.internal.I7;
import h0.C3474b;
import h0.InterfaceC3500o;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import k1.C4000a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import nc.C4417u;
import o1.C4467d;
import o1.C4468e;
import o1.C4469f;
import o1.C4470g;
import o1.C4471h;
import o1.C4472i;
import o1.C4474k;
import q0.C4619b;
import q0.C4621d;
import q0.InterfaceC4623f;
import x8.AbstractC5192a;
import y.C5252J;
import z0.C5364b;
import zl.AbstractC5440a;

/* loaded from: classes3.dex */
public final /* synthetic */ class x implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41725a;

    public /* synthetic */ x(int i10) {
        this.f41725a = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        EnumC2838i enumC2838i;
        Object a2;
        int i10 = this.f41725a;
        C4417u c4417u = AbstractC5440a.f59243a;
        switch (i10) {
            case 0:
                q1.v vVar = (q1.v) obj2;
                return vVar != null ? q1.v.a(vVar.f54265a, q1.v.f54264c) : false ? Boolean.FALSE : CollectionsKt.z(Float.valueOf(q1.v.c(vVar.f54265a)), new q1.x(q1.v.b(vVar.f54265a)));
            case 1:
                C5364b c5364b = (C5364b) obj2;
                return c5364b != null ? C5364b.b(c5364b.f58658a, 9205357640488583168L) : false ? Boolean.FALSE : CollectionsKt.z(Float.valueOf(Float.intBitsToFloat((int) (c5364b.f58658a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (c5364b.f58658a & 4294967295L))));
            case 2:
                C4619b c4619b = (C4619b) obj;
                List list = ((k1.b) obj2).f50308a;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i11 = 0; i11 < size; i11++) {
                    arrayList.add(C.a((C4000a) list.get(i11), C.f41600t, c4619b));
                }
                return arrayList;
            case 3:
                return ((C4000a) obj2).f50306a.toLanguageTag();
            case 4:
                C4472i c4472i = (C4472i) obj2;
                return CollectionsKt.z(new C4469f(c4472i.f53333a), new C4471h(c4472i.f53334b), new C4470g());
            case 5:
                C4619b c4619b2 = (C4619b) obj;
                C2834e c2834e = (C2834e) obj2;
                Object obj3 = c2834e.f41667a;
                if (obj3 instanceof s) {
                    enumC2838i = EnumC2838i.f41677a;
                } else if (obj3 instanceof E) {
                    enumC2838i = EnumC2838i.f41678b;
                } else if (obj3 instanceof O) {
                    enumC2838i = EnumC2838i.f41679c;
                } else if (obj3 instanceof N) {
                    enumC2838i = EnumC2838i.f41680d;
                } else if (obj3 instanceof C2841l) {
                    enumC2838i = EnumC2838i.f41681e;
                } else if (obj3 instanceof C2840k) {
                    enumC2838i = EnumC2838i.f41682f;
                } else {
                    if (!(obj3 instanceof G)) {
                        throw new UnsupportedOperationException();
                    }
                    enumC2838i = EnumC2838i.f41683g;
                }
                switch (enumC2838i.ordinal()) {
                    case 0:
                        Intrinsics.b(obj3, "null cannot be cast to non-null type androidx.compose.ui.text.ParagraphStyle");
                        a2 = C.a((s) obj3, C.f41589g, c4619b2);
                        break;
                    case 1:
                        Intrinsics.b(obj3, "null cannot be cast to non-null type androidx.compose.ui.text.SpanStyle");
                        a2 = C.a((E) obj3, C.f41590h, c4619b2);
                        break;
                    case 2:
                        Intrinsics.b(obj3, "null cannot be cast to non-null type androidx.compose.ui.text.VerbatimTtsAnnotation");
                        a2 = C.a((O) obj3, C.f41585c, c4619b2);
                        break;
                    case 3:
                        Intrinsics.b(obj3, "null cannot be cast to non-null type androidx.compose.ui.text.UrlAnnotation");
                        a2 = C.a((N) obj3, C.f41586d, c4619b2);
                        break;
                    case 4:
                        Intrinsics.b(obj3, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
                        a2 = C.a((C2841l) obj3, C.f41587e, c4619b2);
                        break;
                    case 5:
                        Intrinsics.b(obj3, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Clickable");
                        a2 = C.a((C2840k) obj3, C.f41588f, c4619b2);
                        break;
                    case 6:
                        Intrinsics.b(obj3, "null cannot be cast to non-null type androidx.compose.ui.text.StringAnnotation");
                        a2 = ((G) obj3).f41622a;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                return CollectionsKt.z(enumC2838i, a2, Integer.valueOf(c2834e.f41668b), Integer.valueOf(c2834e.f41669c), c2834e.f41670d);
            case 6:
                C2840k c2840k = (C2840k) obj2;
                return CollectionsKt.z(c2840k.f41685a, C.a(c2840k.f41686b, C.f41591i, (C4619b) obj));
            case 7:
                return ((O) obj2).f41653a;
            case 8:
                return ((N) obj2).f41652a;
            case 9:
                C4619b c4619b3 = (C4619b) obj;
                s sVar = (s) obj2;
                C4474k c4474k = new C4474k(sVar.f41709a);
                o1.m mVar = new o1.m(sVar.f41710b);
                Object a10 = C.a(new q1.v(sVar.f41711c), C.f41597q, c4619b3);
                o1.q qVar = sVar.f41712d;
                o1.q qVar2 = o1.q.f53348c;
                Object a11 = C.a(qVar, C.f41594l, c4619b3);
                Object a12 = C.a(sVar.f41713e, D.f41601a, c4619b3);
                C4472i c4472i2 = sVar.f41714f;
                C4472i c4472i3 = C4472i.f53332c;
                return CollectionsKt.z(c4474k, mVar, a10, a11, a12, C.a(c4472i2, C.u, c4619b3), C.a(new C4468e(sVar.f41715g), D.f41602b, c4619b3), new C4467d(sVar.f41716h), C.a(sVar.f41717i, D.f41603c, c4619b3));
            case 10:
                C4619b c4619b4 = (C4619b) obj;
                E e10 = (E) obj2;
                C0076u c0076u = new C0076u(e10.f41604a.a());
                B b7 = C.f41596p;
                Object a13 = C.a(c0076u, b7, c4619b4);
                q1.v vVar2 = new q1.v(e10.f41605b);
                B b8 = C.f41597q;
                Object a14 = C.a(vVar2, b8, c4619b4);
                h1.s sVar2 = e10.f41606c;
                h1.s sVar3 = h1.s.f46062b;
                Object a15 = C.a(sVar2, C.m, c4619b4);
                h1.o oVar = e10.f41607d;
                h1.p pVar = e10.f41608e;
                String str = e10.f41610g;
                Object a16 = C.a(new q1.v(e10.f41611h), b8, c4619b4);
                Object a17 = C.a(e10.f41612i, C.n, c4619b4);
                Object a18 = C.a(e10.f41613j, C.f41593k, c4619b4);
                k1.b bVar = e10.f41614k;
                k1.b bVar2 = k1.b.f50307c;
                Object a19 = C.a(bVar, C.f41599s, c4619b4);
                Object a20 = C.a(new C0076u(e10.f41615l), b7, c4619b4);
                Object a21 = C.a(e10.m, C.f41592j, c4619b4);
                P p10 = e10.n;
                P p11 = P.f264d;
                return CollectionsKt.z(a13, a14, a15, oVar, pVar, -1, str, a16, a17, a18, a19, a20, a21, C.a(p10, C.f41595o, c4619b4));
            case 11:
                C4619b c4619b5 = (C4619b) obj;
                K k10 = (K) obj2;
                E e11 = k10.f41641a;
                I7 i72 = C.f41590h;
                return CollectionsKt.z(C.a(e11, i72, c4619b5), C.a(k10.f41642b, i72, c4619b5), C.a(k10.f41643c, i72, c4619b5), C.a(k10.f41644d, i72, c4619b5));
            case 12:
                Boolean valueOf = Boolean.valueOf(((u) obj2).f41721a);
                I7 i73 = C.f41583a;
                return CollectionsKt.z(valueOf, new C2839j());
            case 13:
                return Integer.valueOf(((C4468e) obj2).f53326a);
            case 14:
                o1.s sVar4 = (o1.s) obj2;
                o1.r rVar = new o1.r(sVar4.f53354a);
                I7 i74 = C.f41583a;
                return CollectionsKt.z(rVar, Boolean.valueOf(sVar4.f53355b));
            case 15:
                ((Integer) obj2).getClass();
                Cm.l.c((InterfaceC3500o) obj, C3474b.t(1));
                return Unit.INSTANCE;
            case 16:
                ((Integer) obj2).getClass();
                AbstractC5192a.d((InterfaceC3500o) obj, C3474b.t(1));
                return Unit.INSTANCE;
            case 17:
                C4621d c4621d = (C4621d) obj2;
                Map map = c4621d.f54230a;
                C5252J c5252j = c4621d.f54231b;
                Object[] objArr = c5252j.f57871b;
                Object[] objArr2 = c5252j.f57872c;
                long[] jArr = c5252j.f57870a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i12 = 0;
                    while (true) {
                        long j10 = jArr[i12];
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i13 = 8 - ((~(i12 - length)) >>> 31);
                            for (int i14 = 0; i14 < i13; i14++) {
                                if ((255 & j10) < 128) {
                                    int i15 = (i12 << 3) + i14;
                                    Object obj4 = objArr[i15];
                                    Map e12 = ((InterfaceC4623f) objArr2[i15]).e();
                                    if (e12.isEmpty()) {
                                        map.remove(obj4);
                                    } else {
                                        map.put(obj4, e12);
                                    }
                                }
                                j10 >>= 8;
                            }
                            if (i13 != 8) {
                            }
                        }
                        if (i12 != length) {
                            i12++;
                        }
                    }
                }
                if (map.isEmpty()) {
                    return null;
                }
                return map;
            case 18:
                return obj2;
            case 19:
                Activity host = (Activity) obj;
                String key = (String) obj2;
                Intrinsics.d(host, "host");
                Intrinsics.d(key, "key");
                int i16 = RedirectAuthTabActivity.f26328v;
                Intent putExtra = new Intent(host, (Class<?>) RedirectAuthTabActivity.class).putExtra("com.checkout.components.redirecthandler.AUTH_TAB_REGISTRY_KEY", key);
                Intrinsics.c(putExtra, "putExtra(...)");
                host.startActivity(putExtra);
                return Unit.INSTANCE;
            case 20:
                InterfaceC0848d clazz = (InterfaceC0848d) obj;
                List types = (List) obj2;
                Intrinsics.d(clazz, "clazz");
                Intrinsics.d(types, "types");
                ArrayList l10 = r0.m.l(c4417u, types, true);
                Intrinsics.checkNotNull(l10);
                return r0.m.h(clazz, l10, new M5.e(6, types));
            default:
                InterfaceC0848d clazz2 = (InterfaceC0848d) obj;
                List types2 = (List) obj2;
                Intrinsics.d(clazz2, "clazz");
                Intrinsics.d(types2, "types");
                ArrayList l11 = r0.m.l(c4417u, types2, true);
                Intrinsics.checkNotNull(l11);
                KSerializer h6 = r0.m.h(clazz2, l11, new M5.e(7, types2));
                if (h6 != null) {
                    return za.f.Z(h6);
                }
                return null;
        }
    }

    public /* synthetic */ x(int i10, int i11) {
        this.f41725a = i11;
    }
}
