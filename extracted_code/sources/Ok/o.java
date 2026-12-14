package Ok;

import Ak.AbstractC0105b;
import Ak.C0111h;
import Rj.x;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.w;
import uk.C5005y;
import uk.G;
import uk.T;
import wk.InterfaceC5126e;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class o {

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ x[] f11524j;

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f11525a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f11526b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f11527c;

    /* renamed from: d, reason: collision with root package name */
    public final Pk.e f11528d;

    /* renamed from: e, reason: collision with root package name */
    public final Pk.e f11529e;

    /* renamed from: f, reason: collision with root package name */
    public final Pk.j f11530f;

    /* renamed from: g, reason: collision with root package name */
    public final Pk.i f11531g;

    /* renamed from: h, reason: collision with root package name */
    public final Pk.i f11532h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p f11533i;

    static {
        kotlin.jvm.internal.x xVar = w.f50902a;
        f11524j = new x[]{xVar.h(new kotlin.jvm.internal.p(xVar.b(o.class), "functionNames", "getFunctionNames()Ljava/util/Set;")), xVar.h(new kotlin.jvm.internal.p(xVar.b(o.class), "variableNames", "getVariableNames()Ljava/util/Set;"))};
    }

    public o(p pVar, List functionList, List propertyList, List typeAliasList) {
        Intrinsics.d(functionList, "functionList");
        Intrinsics.d(propertyList, "propertyList");
        Intrinsics.d(typeAliasList, "typeAliasList");
        this.f11533i = pVar;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : functionList) {
            C5435f y6 = jc.g.y((InterfaceC5126e) pVar.f11535b.f1729c, ((C5005y) ((AbstractC0105b) obj)).f56427f);
            Object obj2 = linkedHashMap.get(y6);
            if (obj2 == null) {
                obj2 = new ArrayList();
                linkedHashMap.put(y6, obj2);
            }
            ((List) obj2).add(obj);
        }
        this.f11525a = c(linkedHashMap);
        p pVar2 = this.f11533i;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj3 : propertyList) {
            C5435f y10 = jc.g.y((InterfaceC5126e) pVar2.f11535b.f1729c, ((G) ((AbstractC0105b) obj3)).f56006f);
            Object obj4 = linkedHashMap2.get(y10);
            if (obj4 == null) {
                obj4 = new ArrayList();
                linkedHashMap2.put(y10, obj4);
            }
            ((List) obj4).add(obj3);
        }
        this.f11526b = c(linkedHashMap2);
        ((Mk.i) this.f11533i.f11535b.f1728b).f10374c.getClass();
        p pVar3 = this.f11533i;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Object obj5 : typeAliasList) {
            C5435f y11 = jc.g.y((InterfaceC5126e) pVar3.f11535b.f1729c, ((T) ((AbstractC0105b) obj5)).f56112e);
            Object obj6 = linkedHashMap3.get(y11);
            if (obj6 == null) {
                obj6 = new ArrayList();
                linkedHashMap3.put(y11, obj6);
            }
            ((List) obj6).add(obj5);
        }
        this.f11527c = c(linkedHashMap3);
        this.f11528d = ((Mk.i) this.f11533i.f11535b.f1728b).f10372a.c(new n(this, 0));
        this.f11529e = ((Mk.i) this.f11533i.f11535b.f1728b).f10372a.c(new n(this, 1));
        this.f11530f = ((Mk.i) this.f11533i.f11535b.f1728b).f10372a.d(new n(this, 2));
        p pVar4 = this.f11533i;
        this.f11531g = ((Mk.i) pVar4.f11535b.f1728b).f10372a.b(new m(this, pVar4, 0));
        p pVar5 = this.f11533i;
        this.f11532h = ((Mk.i) pVar5.f11535b.f1728b).f10372a.b(new m(this, pVar5, 1));
    }

    public static LinkedHashMap c(LinkedHashMap linkedHashMap) {
        int collectionSizeOrDefault;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(z.l(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Iterable<AbstractC0105b> iterable = (Iterable) entry.getValue();
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10);
            ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
            for (AbstractC0105b abstractC0105b : iterable) {
                int a2 = abstractC0105b.a();
                int h6 = C0111h.h(a2) + a2;
                if (h6 > 4096) {
                    h6 = 4096;
                }
                C0111h t9 = C0111h.t(byteArrayOutputStream, h6);
                t9.L(a2);
                abstractC0105b.d(t9);
                t9.k();
                arrayList.add(Unit.INSTANCE);
            }
            linkedHashMap2.put(key, byteArrayOutputStream.toByteArray());
        }
        return linkedHashMap2;
    }

    public final Collection a(C5435f name, ik.b bVar) {
        Intrinsics.d(name, "name");
        return !((Set) io.sentry.config.a.M(this.f11531g, f11524j[0])).contains(name) ? CollectionsKt.emptyList() : (Collection) this.f11528d.invoke(name);
    }

    public final Collection b(C5435f name, ik.b bVar) {
        Intrinsics.d(name, "name");
        return !((Set) io.sentry.config.a.M(this.f11532h, f11524j[1])).contains(name) ? CollectionsKt.emptyList() : (Collection) this.f11529e.invoke(name);
    }
}
