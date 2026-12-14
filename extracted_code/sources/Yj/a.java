package Yj;

import Pk.l;
import ak.InterfaceC1186e;
import ak.InterfaceC1206y;
import ck.InterfaceC1664c;
import dk.C3001A;
import dk.w;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.p;
import xe.C5200d;
import zk.C5431b;
import zk.C5432c;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class a implements InterfaceC1664c {

    /* renamed from: a, reason: collision with root package name */
    public final l f18945a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1206y f18946b;

    public a(l lVar, C3001A module) {
        Intrinsics.d(module, "module");
        this.f18945a = lVar;
        this.f18946b = module;
    }

    @Override // ck.InterfaceC1664c
    public final boolean a(C5432c packageFqName, C5435f name) {
        Intrinsics.d(packageFqName, "packageFqName");
        Intrinsics.d(name, "name");
        String b7 = name.b();
        Intrinsics.c(b7, "name.asString()");
        if (p.m1(b7, "Function", false) || p.m1(b7, "KFunction", false) || p.m1(b7, "SuspendFunction", false) || p.m1(b7, "KSuspendFunction", false)) {
            e.f18958c.getClass();
            if (C5200d.n(b7, packageFqName) != null) {
                return true;
            }
        }
        return false;
    }

    @Override // ck.InterfaceC1664c
    public final InterfaceC1186e b(C5431b classId) {
        Intrinsics.d(classId, "classId");
        if (classId.f59204c || !classId.f59203b.e().d()) {
            return null;
        }
        String b7 = classId.h().b();
        if (!StringsKt.w1(b7, "Function", false)) {
            return null;
        }
        C5432c g8 = classId.g();
        Intrinsics.c(g8, "classId.packageFqName");
        e.f18958c.getClass();
        d n = C5200d.n(b7, g8);
        if (n == null) {
            return null;
        }
        e eVar = n.f18956a;
        int i10 = n.f18957b;
        List list = (List) io.sentry.config.a.M(((w) this.f18946b.Q1(g8)).f42913e, w.f42910h[0]);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof Nk.d) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            it.next();
        }
        if (CollectionsKt.L(arrayList2) != null) {
            throw new ClassCastException();
        }
        return new c(this.f18945a, (Nk.d) CollectionsKt.J(arrayList), eVar, i10);
    }

    @Override // ck.InterfaceC1664c
    public final Collection c(C5432c packageFqName) {
        Intrinsics.d(packageFqName, "packageFqName");
        return u.f50854a;
    }
}
