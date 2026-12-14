package dk;

import Qk.AbstractC0729j;
import Qk.AbstractC0744z;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import zk.C5435f;

/* renamed from: dk.p, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3020p extends Jk.p {

    /* renamed from: b, reason: collision with root package name */
    public final Pk.e f42854b;

    /* renamed from: c, reason: collision with root package name */
    public final Pk.e f42855c;

    /* renamed from: d, reason: collision with root package name */
    public final Pk.i f42856d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C3021q f42857e;

    public C3020p(C3021q c3021q, Pk.o oVar) {
        if (oVar == null) {
            h(0);
            throw null;
        }
        this.f42857e = c3021q;
        Pk.l lVar = (Pk.l) oVar;
        this.f42854b = lVar.c(new C3019o(this, 0));
        int i10 = 1;
        this.f42855c = lVar.c(new C3019o(this, i10));
        this.f42856d = lVar.b(new C3010f(i10, this));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void h(int r13) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dk.C3020p.h(int):void");
    }

    @Override // Jk.p, Jk.o
    public final Set a() {
        Set set = (Set) this.f42857e.f42860i.invoke();
        if (set != null) {
            return set;
        }
        h(17);
        throw null;
    }

    @Override // Jk.p, Jk.o
    public final Collection c(C5435f c5435f, ik.b bVar) {
        if (c5435f != null) {
            return (Collection) this.f42855c.invoke(c5435f);
        }
        h(1);
        throw null;
    }

    @Override // Jk.p, Jk.o
    public final Collection d(C5435f c5435f, ik.b bVar) {
        if (c5435f != null) {
            return (Collection) this.f42854b.invoke(c5435f);
        }
        h(5);
        throw null;
    }

    @Override // Jk.p, Jk.q
    public final Collection e(Jk.f fVar, Function1 function1) {
        if (fVar == null) {
            h(13);
            throw null;
        }
        if (function1 == null) {
            h(14);
            throw null;
        }
        Collection collection = (Collection) this.f42856d.invoke();
        if (collection != null) {
            return collection;
        }
        h(15);
        throw null;
    }

    @Override // Jk.p, Jk.o
    public final Set f() {
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            return set;
        }
        h(18);
        throw null;
    }

    @Override // Jk.p, Jk.o
    public final Set g() {
        Set set = (Set) this.f42857e.f42860i.invoke();
        if (set != null) {
            return set;
        }
        h(19);
        throw null;
    }

    public final Jk.o i() {
        Jk.o n02 = ((AbstractC0744z) ((AbstractC0729j) this.f42857e.v()).k().iterator().next()).n0();
        if (n02 != null) {
            return n02;
        }
        h(9);
        throw null;
    }

    public final LinkedHashSet j(C5435f c5435f, Collection collection) {
        if (c5435f == null) {
            h(10);
            throw null;
        }
        if (collection == null) {
            h(11);
            throw null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Ck.m.f2781c.h(c5435f, collection, Collections.EMPTY_SET, this.f42857e, new Ok.f(linkedHashSet, 1));
        return linkedHashSet;
    }
}
