package Uj;

import Ak.C0113j;
import ak.C1195n;
import ak.InterfaceC1168L;
import ak.InterfaceC1186e;
import ak.InterfaceC1191j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.regex.Matcher;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Regex;
import zk.C5431b;
import zk.C5435f;

/* loaded from: classes.dex */
public final class k0 extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f16334c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f16335d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k0(l0 l0Var, int i10) {
        super(0);
        this.f16334c = i10;
        this.f16335d = l0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        yk.d b7;
        Class<?> enclosingClass;
        int i10 = this.f16334c;
        l0 l0Var = this.f16335d;
        switch (i10) {
            case 0:
                F f6 = l0Var.f16338f;
                String name = l0Var.f16339g;
                String signature = l0Var.f16340h;
                f6.getClass();
                Intrinsics.d(name, "name");
                Intrinsics.d(signature, "signature");
                Regex regex = F.f16249a;
                regex.getClass();
                Matcher matcher = regex.f50918a.matcher(signature);
                Intrinsics.c(matcher, "matcher(...)");
                kotlin.text.i k10 = K0.c.k(matcher, signature);
                if (k10 != null) {
                    String str = k10.getDestructured().getMatch().getGroupValues().get(1);
                    InterfaceC1168L m = f6.m(Integer.parseInt(str));
                    if (m != null) {
                        return m;
                    }
                    StringBuilder v10 = Rh.C.v("Local property #", str, " not found in ");
                    v10.append(f6.d());
                    throw new r0(v10.toString());
                }
                Collection p10 = f6.p(C5435f.e(name));
                ArrayList arrayList = new ArrayList();
                for (Object obj : p10) {
                    if (Intrinsics.areEqual(y0.b((InterfaceC1168L) obj).o(), signature)) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.isEmpty()) {
                    StringBuilder p11 = j0.f.p("Property '", name, "' (JVM signature: ", signature, ") not resolved in ");
                    p11.append(f6);
                    throw new r0(p11.toString());
                }
                if (arrayList.size() == 1) {
                    return (InterfaceC1168L) CollectionsKt.r0(arrayList);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    C1195n visibility = ((InterfaceC1168L) next).getVisibility();
                    Object obj2 = linkedHashMap.get(visibility);
                    if (obj2 == null) {
                        obj2 = new ArrayList();
                        linkedHashMap.put(visibility, obj2);
                    }
                    ((List) obj2).add(next);
                }
                TreeMap treeMap = new TreeMap(new Ec.d(2, D.f16248c));
                treeMap.putAll(linkedHashMap);
                Collection values = treeMap.values();
                Intrinsics.c(values, "properties\n             …\n                }.values");
                List list = (List) CollectionsKt.U(values);
                if (list.size() == 1) {
                    return (InterfaceC1168L) CollectionsKt.J(list);
                }
                String T7 = CollectionsKt.T(f6.p(C5435f.e(name)), "\n", null, null, C0949f.f16312g, 30);
                StringBuilder p12 = j0.f.p("Property '", name, "' (JVM signature: ", signature, ") not resolved in ");
                p12.append(f6);
                p12.append(':');
                p12.append(T7.length() == 0 ? " no members found" : "\n".concat(T7));
                throw new r0(p12.toString());
            default:
                C5431b c5431b = y0.f16405a;
                InterfaceC1168L n = l0Var.n();
                F f10 = l0Var.f16338f;
                Hf.c b8 = y0.b(n);
                if (b8 instanceof C0957n) {
                    C0957n c0957n = (C0957n) b8;
                    InterfaceC1168L Y10 = c0957n.Y();
                    C0113j c0113j = yk.h.f58562a;
                    b7 = yk.h.b(c0957n.a0(), c0957n.Z(), c0957n.c0(), true);
                    if (b7 != null) {
                        if (K0.c.I(Y10) || yk.h.e(c0957n.a0())) {
                            enclosingClass = f10.d().getEnclosingClass();
                        } else {
                            InterfaceC1191j j10 = Y10.j();
                            enclosingClass = j10 instanceof InterfaceC1186e ? A0.l((InterfaceC1186e) j10) : f10.d();
                        }
                        if (enclosingClass != null) {
                            try {
                                return enclosingClass.getDeclaredField(b7.h());
                            } catch (NoSuchFieldException unused) {
                            }
                        }
                    }
                } else {
                    if (b8 instanceof C0955l) {
                        return ((C0955l) b8).Y();
                    }
                    if (!(b8 instanceof C0956m) && !(b8 instanceof C0958o)) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                return null;
        }
    }
}
