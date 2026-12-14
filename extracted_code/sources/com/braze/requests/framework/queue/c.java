package com.braze.requests.framework.queue;

import A.B;
import B5.C0177c;
import U.l;
import com.braze.models.outgoing.k;
import com.braze.requests.m;
import com.braze.requests.n;
import com.braze.support.BrazeLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class c extends com.braze.requests.framework.b {

    /* renamed from: k, reason: collision with root package name */
    public static final String f25057k = BrazeLogger.getBrazeLogTag((Class<?>) c.class);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(com.braze.dispatch.h dispatchDataProvider) {
        super(m.f25069f, dispatchDataProvider);
        Intrinsics.d(dispatchDataProvider, "dispatchDataProvider");
    }

    public final void a(long j10, com.braze.requests.framework.h hVar, List list) {
        com.braze.models.b bVar;
        com.braze.models.b bVar2;
        com.braze.requests.framework.h hVar2 = hVar;
        n nVar = hVar2 != null ? hVar2.f25043a : null;
        com.braze.requests.f fVar = nVar instanceof com.braze.requests.f ? (com.braze.requests.f) nVar : null;
        if (fVar == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.braze.requests.framework.h hVar3 = (com.braze.requests.framework.h) it.next();
            n nVar2 = hVar3.f25043a;
            com.braze.requests.f fVar2 = nVar2 instanceof com.braze.requests.f ? (com.braze.requests.f) nVar2 : null;
            if (fVar2 != null && ((fVar.f25009l == null || fVar2.f25009l == null) && (((bVar = fVar.m) == null || bVar.f24813b) && ((bVar2 = fVar2.m) == null || bVar2.f24813b)))) {
                k kVar = fVar2.f25007j;
                Boolean bool = (fVar.f25007j.c() || kVar.c()) ? Boolean.TRUE : null;
                k kVar2 = fVar.f25007j;
                com.braze.models.outgoing.i iVar = kVar2.f24880c;
                if (iVar == null) {
                    iVar = null;
                }
                com.braze.models.outgoing.i iVar2 = kVar.f24880c;
                if (iVar2 != null) {
                    iVar = iVar2;
                }
                String str = kVar2.f24878a;
                if (str == null) {
                    str = null;
                }
                String str2 = kVar.f24878a;
                if (str2 != null) {
                    str = str2;
                }
                fVar.f25007j = new k(str, bool, iVar);
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f25057k, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C0177c(hVar3, j10, hVar2, 3), 14, (Object) null);
                hVar3.a(j10, com.braze.requests.framework.i.f25054d);
                hVar2 = hVar;
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new l(7, fVar2, hVar2), 7, (Object) null);
            }
        }
    }

    @Override // com.braze.requests.framework.b
    public final void a(long j10) {
        ArrayList arrayList = this.f25018e;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((com.braze.requests.framework.h) next).f25046d.a()) {
                arrayList2.add(next);
            }
        }
        List w02 = CollectionsKt.w0(arrayList2, new b());
        int size = w02.size();
        if (size < 2) {
            return;
        }
        a(j10, (com.braze.requests.framework.h) CollectionsKt.J(w02), w02.subList(1, size));
    }

    public static final String a(com.braze.requests.framework.h hVar, long j10, com.braze.requests.framework.h hVar2) {
        return B.B("Batched request ", hVar.a(j10), " and combined into ", hVar2.a(j10));
    }

    public static final String a(com.braze.requests.f fVar, com.braze.requests.framework.h hVar) {
        return "Could not merge other request: " + fVar + " into parent: " + hVar;
    }
}
