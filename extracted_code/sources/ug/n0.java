package ug;

import V7.C1006k;
import f.C3226b;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import o2.C4479d;
import oi.C4528d;
import pi.C4595f;
import ui.AbstractC4968k;
import ui.C4955A;
import ui.C4958a;
import ui.C4965h;
import ui.C4969l;
import ui.C4971n;
import ui.C4977u;
import ul.C5007a;
import vi.C5065b;
import vi.C5066c;
import vi.C5067d;
import wi.C5115b;
import wi.C5116c;
import wi.C5118e;
import wi.C5119f;
import x6.C5189a;
import xi.EnumC5214e;
import xi.InterfaceC5216g;
import yi.C5350b;
import yi.C5351c;

/* loaded from: classes4.dex */
public final /* synthetic */ class n0 implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55723a;

    public /* synthetic */ n0(int i10) {
        this.f55723a = i10;
    }

    /* JADX WARN: Type inference failed for: r1v30, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i10 = 3;
        int i11 = 0;
        int i12 = 1;
        Continuation continuation = null;
        switch (this.f55723a) {
            case 0:
                int i13 = v0.f55782F;
                return Unit.INSTANCE;
            case 1:
                int i14 = v0.f55782F;
                return Unit.INSTANCE;
            case 2:
                int i15 = v0.f55782F;
                return Unit.INSTANCE;
            case 3:
                int i16 = v0.f55782F;
                return Unit.INSTANCE;
            case 4:
                int i17 = v0.f55782F;
                return Unit.INSTANCE;
            case 5:
                int i18 = v0.f55782F;
                return Unit.INSTANCE;
            case 6:
                return Unit.INSTANCE;
            case 7:
                return Unit.INSTANCE;
            case 8:
                C5065b createClientPlugin = (C5065b) obj;
                Intrinsics.d(createClientPlugin, "$this$createClientPlugin");
                createClientPlugin.a(C4958a.f55883c, new C3226b(i10, continuation));
                createClientPlugin.a(C4958a.f55882b, new Ki.h(2, continuation, 4));
                return Unit.INSTANCE;
            case 9:
                C5065b createClientPlugin2 = (C5065b) obj;
                Intrinsics.d(createClientPlugin2, "$this$createClientPlugin");
                createClientPlugin2.f56851a.f53547g.g(Ci.b.f2742g, new C1006k(i10, continuation));
                return Unit.INSTANCE;
            case 10:
                C5065b createClientPlugin3 = (C5065b) obj;
                Intrinsics.d(createClientPlugin3, "$this$createClientPlugin");
                ((ui.S) createClientPlugin3.f56852b).getClass();
                AbstractC4968k.a().q("The SaveBodyPlugin plugin is deprecated and can be safely removed. Request bodies are now saved in memory by default for all non-streaming responses.");
                return Unit.INSTANCE;
            case 11:
                C5065b createClientPlugin4 = (C5065b) obj;
                Intrinsics.d(createClientPlugin4, "$this$createClientPlugin");
                C4969l c4969l = (C4969l) createClientPlugin4.f56852b;
                List p02 = CollectionsKt.p0(c4969l.f55916a);
                List p03 = CollectionsKt.p0(c4969l.f55917b);
                createClientPlugin4.a(vi.g.f56868c, new com.shakebugs.shake.internal.O(c4969l.f55918c, null));
                createClientPlugin4.a(vi.g.f56867b, new C1006k(p02, continuation, 7));
                createClientPlugin4.a(C4958a.f55886f, new C4971n(p03, continuation, i11));
                createClientPlugin4.a(C4958a.f55884d, new C4971n(p03, continuation, i12));
                return Unit.INSTANCE;
            case 12:
                C5065b createClientPlugin5 = (C5065b) obj;
                Intrinsics.d(createClientPlugin5, "$this$createClientPlugin");
                C4977u c4977u = (C4977u) createClientPlugin5.f56852b;
                List<Pair> w02 = CollectionsKt.w0(kotlin.collections.y.w(c4977u.f55937b), new ui.y(i12));
                Charset charset = c4977u.f55938c;
                LinkedHashSet linkedHashSet = c4977u.f55936a;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : linkedHashSet) {
                    if (!c4977u.f55937b.containsKey((Charset) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                List<Charset> w03 = CollectionsKt.w0(arrayList, new ui.y(i11));
                StringBuilder sb2 = new StringBuilder();
                for (Charset charset2 : w03) {
                    if (sb2.length() > 0) {
                        sb2.append(",");
                    }
                    sb2.append(com.bumptech.glide.c.x(charset2));
                }
                for (Pair pair : w02) {
                    Charset charset3 = (Charset) pair.f50799a;
                    float floatValue = ((Number) pair.f50800b).floatValue();
                    if (sb2.length() > 0) {
                        sb2.append(",");
                    }
                    double d7 = floatValue;
                    if (0.0d > d7 || d7 > 1.0d) {
                        throw new IllegalStateException("Check failed.");
                    }
                    sb2.append(com.bumptech.glide.c.x(charset3) + ";q=" + (Mj.a.R(100 * floatValue) / 100.0d));
                }
                if (sb2.length() == 0) {
                    sb2.append(com.bumptech.glide.c.x(charset));
                }
                String sb3 = sb2.toString();
                Charset charset4 = (Charset) CollectionsKt.L(w03);
                if (charset4 == null) {
                    Pair pair2 = (Pair) CollectionsKt.L(w02);
                    charset4 = pair2 != null ? (Charset) pair2.getFirst() : null;
                    if (charset4 == null) {
                        charset4 = kotlin.text.a.f50919a;
                    }
                }
                createClientPlugin5.a(C4958a.f55885e, new ui.w(sb3, charset4, null));
                createClientPlugin5.a(vi.g.f56870e, new ui.x(charset, null));
                return Unit.INSTANCE;
            case 13:
                C5065b createClientPlugin6 = (C5065b) obj;
                Intrinsics.d(createClientPlugin6, "$this$createClientPlugin");
                ((C4955A) createClientPlugin6.f56852b).getClass();
                createClientPlugin6.a(vi.g.f56867b, new C1006k(createClientPlugin6, continuation, 8));
                return Unit.INSTANCE;
            case 14:
                C5065b createClientPlugin7 = (C5065b) obj;
                Intrinsics.d(createClientPlugin7, "$this$createClientPlugin");
                createClientPlugin7.a(C4958a.f55887g, new C1006k(createClientPlugin7, continuation, 9));
                return Unit.INSTANCE;
            case 15:
                C5065b createClientPlugin8 = (C5065b) obj;
                Intrinsics.d(createClientPlugin8, "$this$createClientPlugin");
                ui.L l10 = (ui.L) createClientPlugin8.f56852b;
                createClientPlugin8.a(vi.g.f56867b, new C4965h(l10.f55871a, l10.f55872b, l10.f55873c, null));
                return Unit.INSTANCE;
            case 16:
                F9.c cVar = (F9.c) obj;
                if (cVar != null) {
                    return F9.c.a(cVar);
                }
                return null;
            case 17:
                C5065b createClientPlugin9 = (C5065b) obj;
                Intrinsics.d(createClientPlugin9, "$this$createClientPlugin");
                C5116c c5116c = (C5116c) createClientPlugin9.f56852b;
                ArrayList arrayList2 = c5116c.f57058b;
                LinkedHashSet linkedHashSet2 = c5116c.f57057a;
                createClientPlugin9.a(vi.g.f56869d, new C5118e(arrayList2, linkedHashSet2, null, createClientPlugin9));
                createClientPlugin9.a(vi.g.f56870e, new C5119f(arrayList2, linkedHashSet2, null, createClientPlugin9));
                return Unit.INSTANCE;
            case 18:
                C5115b it = (C5115b) obj;
                Intrinsics.d(it, "it");
                return it.f57054a.toString();
            case 19:
                C4595f it2 = (C4595f) obj;
                Intrinsics.d(it2, "it");
                return Boolean.valueOf(!AbstractC4968k.b(it2.d()));
            case 20:
                C5065b createClientPlugin10 = (C5065b) obj;
                Intrinsics.d(createClientPlugin10, "$this$createClientPlugin");
                xi.i iVar = (xi.i) createClientPlugin10.f56852b;
                InterfaceC5216g interfaceC5216g = iVar.f57592c;
                if (interfaceC5216g == null) {
                    Lazy lazy = xi.h.f57589a;
                    interfaceC5216g = new C4479d(28);
                }
                InterfaceC5216g interfaceC5216g2 = interfaceC5216g;
                EnumC5214e enumC5214e = iVar.f57594e;
                ArrayList arrayList3 = iVar.f57590a;
                ArrayList arrayList4 = iVar.f57591b;
                boolean z5 = iVar.f57593d == xi.j.f57596b;
                createClientPlugin10.a(xi.D.f57554e, new xi.m(z5, interfaceC5216g2, arrayList3, arrayList4, enumC5214e, createClientPlugin10, null));
                createClientPlugin10.a(xi.D.f57552c, new xi.m(z5, interfaceC5216g2, arrayList4, enumC5214e, createClientPlugin10, null));
                createClientPlugin10.a(xi.D.f57553d, new xi.n(z5, enumC5214e, arrayList4, null));
                createClientPlugin10.a(xi.D.f57551b, new xi.o(z5, enumC5214e, null));
                if (!z5 && enumC5214e.f57583c) {
                    C5066c c5066c = yi.g.f58547a;
                    c5066c.e((C5067d) c5066c.o(new C4528d(14, enumC5214e)), createClientPlugin10.f56851a);
                    return Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            case 21:
                C5007a buildSerialDescriptor = (C5007a) obj;
                Intrinsics.d(buildSerialDescriptor, "$this$buildSerialDescriptor");
                C5007a.a(buildSerialDescriptor, "JsonPrimitive", new xl.q(new C5189a(15)));
                C5007a.a(buildSerialDescriptor, "JsonNull", new xl.q(new C5189a(16)));
                C5007a.a(buildSerialDescriptor, "JsonLiteral", new xl.q(new C5189a(17)));
                C5007a.a(buildSerialDescriptor, "JsonObject", new xl.q(new C5189a(18)));
                C5007a.a(buildSerialDescriptor, "JsonArray", new xl.q(new C5189a(19)));
                return Unit.INSTANCE;
            case 22:
                Map.Entry entry = (Map.Entry) obj;
                Intrinsics.d(entry, "<destruct>");
                String str = (String) entry.getKey();
                xl.n nVar = (xl.n) entry.getValue();
                StringBuilder sb4 = new StringBuilder();
                yl.F.a(sb4, str);
                sb4.append(':');
                sb4.append(nVar);
                return sb4.toString();
            default:
                C5065b createClientPlugin11 = (C5065b) obj;
                Intrinsics.d(createClientPlugin11, "$this$createClientPlugin");
                C5351c c5351c = (C5351c) createClientPlugin11.f56852b;
                createClientPlugin11.a(C5350b.f58534a, new yi.f(c5351c.f58536b, createClientPlugin11, c5351c.f58535a, null));
                return Unit.INSTANCE;
        }
    }
}
