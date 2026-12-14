package Xj;

import Qk.AbstractC0744z;
import Qk.c0;
import ak.InterfaceC1160D;
import ak.InterfaceC1188g;
import ak.InterfaceC1191j;
import dk.AbstractC3003C;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.y;
import kotlin.jvm.internal.Intrinsics;
import zk.C5431b;
import zk.C5435f;

/* loaded from: classes4.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    public static final Set f18499a;

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f18500b;

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f18501c;

    /* renamed from: d, reason: collision with root package name */
    public static final LinkedHashSet f18502d;

    static {
        q[] values = q.values();
        ArrayList arrayList = new ArrayList(values.length);
        for (q qVar : values) {
            arrayList.add(qVar.f18497b);
        }
        f18499a = CollectionsKt.K0(arrayList);
        p[] values2 = p.values();
        ArrayList arrayList2 = new ArrayList(values2.length);
        for (p pVar : values2) {
            arrayList2.add(pVar.f18494a);
        }
        CollectionsKt.K0(arrayList2);
        f18500b = new HashMap();
        f18501c = new HashMap();
        y.p(new Pair(p.UBYTEARRAY, C5435f.e("ubyteArrayOf")), new Pair(p.USHORTARRAY, C5435f.e("ushortArrayOf")), new Pair(p.UINTARRAY, C5435f.e("uintArrayOf")), new Pair(p.ULONGARRAY, C5435f.e("ulongArrayOf")));
        q[] values3 = q.values();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (q qVar2 : values3) {
            linkedHashSet.add(qVar2.f18498c.i());
        }
        f18502d = linkedHashSet;
        for (q qVar3 : q.values()) {
            HashMap hashMap = f18500b;
            C5431b c5431b = qVar3.f18498c;
            C5431b c5431b2 = qVar3.f18496a;
            hashMap.put(c5431b, c5431b2);
            f18501c.put(c5431b2, qVar3.f18498c);
        }
    }

    public static final boolean a(AbstractC0744z abstractC0744z) {
        InterfaceC1188g j10;
        if (c0.m(abstractC0744z) || (j10 = abstractC0744z.x().j()) == null) {
            return false;
        }
        InterfaceC1191j j11 = j10.j();
        return (j11 instanceof InterfaceC1160D) && Intrinsics.areEqual(((AbstractC3003C) ((InterfaceC1160D) j11)).f42759e, n.f18484j) && f18499a.contains(j10.getName());
    }
}
