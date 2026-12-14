package Mk;

import Qk.AbstractC0744z;
import Qk.C0730k;
import Qk.C0734o;
import Qk.F;
import Qk.M;
import Qk.U;
import ak.InterfaceC1173Q;
import ak.InterfaceC1186e;
import ak.InterfaceC1191j;
import bk.InterfaceC1536h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import r3.AbstractC4694c;
import uk.Q;
import uk.W;
import wk.InterfaceC5126e;
import zk.C5431b;

/* loaded from: classes4.dex */
public final class C {

    /* renamed from: a, reason: collision with root package name */
    public final B9.g f10353a;

    /* renamed from: b, reason: collision with root package name */
    public final C f10354b;

    /* renamed from: c, reason: collision with root package name */
    public final String f10355c;

    /* renamed from: d, reason: collision with root package name */
    public final String f10356d;

    /* renamed from: e, reason: collision with root package name */
    public final Pk.j f10357e;

    /* renamed from: f, reason: collision with root package name */
    public final Pk.j f10358f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f10359g;

    public C(B9.g gVar, C c2, List typeParameterProtos, String debugName, String str) {
        Map linkedHashMap;
        Intrinsics.d(typeParameterProtos, "typeParameterProtos");
        Intrinsics.d(debugName, "debugName");
        this.f10353a = gVar;
        this.f10354b = c2;
        this.f10355c = debugName;
        this.f10356d = str;
        Pk.l lVar = ((i) gVar.f1728b).f10372a;
        this.f10357e = lVar.d(new z(this, 0));
        this.f10358f = lVar.d(new z(this, 1));
        if (typeParameterProtos.isEmpty()) {
            linkedHashMap = kotlin.collections.t.f50853a;
        } else {
            linkedHashMap = new LinkedHashMap();
            Iterator it = typeParameterProtos.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                W w6 = (W) it.next();
                linkedHashMap.put(Integer.valueOf(w6.f56134d), new Ok.u(this.f10353a, w6, i10));
                i10++;
            }
        }
        this.f10359g = linkedHashMap;
    }

    public static F a(F f6, AbstractC0744z abstractC0744z) {
        int collectionSizeOrDefault;
        Xj.h D10 = Ol.l.D(f6);
        InterfaceC1536h annotations = f6.getAnnotations();
        AbstractC0744z P5 = za.i.P(f6);
        List A9 = za.i.A(f6);
        List F5 = CollectionsKt.F(za.i.S(f6));
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(F5, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = F5.iterator();
        while (it.hasNext()) {
            arrayList.add(((U) it.next()).b());
        }
        return za.i.n(D10, annotations, P5, A9, arrayList, abstractC0744z, true).B(f6.y());
    }

    public static final ArrayList e(Q q5, C c2) {
        List argumentList = q5.f56084d;
        Intrinsics.c(argumentList, "argumentList");
        List list = argumentList;
        Q j10 = AbstractC4694c.j(q5, (I3.k) c2.f10353a.f1731e);
        List e10 = j10 != null ? e(j10, c2) : null;
        if (e10 == null) {
            e10 = CollectionsKt.emptyList();
        }
        return CollectionsKt.h0(list, e10);
    }

    public static M f(List list, InterfaceC1536h interfaceC1536h, Qk.Q q5, InterfaceC1191j interfaceC1191j) {
        int collectionSizeOrDefault;
        M E10;
        List list2 = list;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            ((C0734o) it.next()).getClass();
            if (interfaceC1536h.isEmpty()) {
                M.f12994b.getClass();
                E10 = M.f12995c;
            } else {
                io.sentry.internal.debugmeta.b bVar = M.f12994b;
                List h6 = kotlin.collections.o.h(new C0730k(interfaceC1536h));
                bVar.getClass();
                E10 = io.sentry.internal.debugmeta.b.E(h6);
            }
            arrayList.add(E10);
        }
        ArrayList M8 = CollectionsKt.M(arrayList);
        M.f12994b.getClass();
        return io.sentry.internal.debugmeta.b.E(M8);
    }

    public static final InterfaceC1186e h(C c2, Q q5, int i10) {
        B9.g gVar = c2.f10353a;
        C5431b w6 = jc.g.w((InterfaceC5126e) gVar.f1729c, i10);
        al.x n22 = al.m.n2(al.m.k2(new z(c2, 2), q5), B.f10352c);
        ArrayList arrayList = new ArrayList();
        Iterator it = n22.f20104a.iterator();
        while (it.hasNext()) {
            arrayList.add(n22.f20105b.invoke(it.next()));
        }
        int c22 = al.m.c2(al.m.k2(A.f10351a, w6));
        while (arrayList.size() < c22) {
            arrayList.add(0);
        }
        return ((i) gVar.f1728b).f10383l.t(w6, arrayList);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    public final List b() {
        return CollectionsKt.G0(this.f10359g.values());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    public final InterfaceC1173Q c(int i10) {
        InterfaceC1173Q interfaceC1173Q = (InterfaceC1173Q) this.f10359g.get(Integer.valueOf(i10));
        if (interfaceC1173Q != null) {
            return interfaceC1173Q;
        }
        C c2 = this.f10354b;
        if (c2 != null) {
            return c2.c(i10);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x035e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Qk.F d(uk.Q r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 993
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Mk.C.d(uk.Q, boolean):Qk.F");
    }

    public final AbstractC0744z g(Q proto) {
        Intrinsics.d(proto, "proto");
        if ((proto.f56083c & 2) != 2) {
            return d(proto, true);
        }
        B9.g gVar = this.f10353a;
        String string = ((InterfaceC5126e) gVar.f1729c).getString(proto.f56086f);
        F d7 = d(proto, true);
        I3.k typeTable = (I3.k) gVar.f1731e;
        Intrinsics.d(typeTable, "typeTable");
        int i10 = proto.f56083c;
        Q b7 = (i10 & 4) == 4 ? proto.f56087g : (i10 & 8) == 8 ? typeTable.b(proto.f56088h) : null;
        Intrinsics.checkNotNull(b7);
        return ((i) gVar.f1728b).f10381j.c(proto, string, d7, d(b7, true));
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f10355c);
        C c2 = this.f10354b;
        if (c2 == null) {
            str = "";
        } else {
            str = ". Child of " + c2.f10355c;
        }
        sb2.append(str);
        return sb2.toString();
    }
}
