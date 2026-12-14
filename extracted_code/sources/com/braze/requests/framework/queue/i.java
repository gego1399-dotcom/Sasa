package com.braze.requests.framework.queue;

import Rh.C;
import com.braze.requests.framework.queue.i;
import com.braze.requests.m;
import com.braze.requests.n;
import com.braze.requests.x;
import com.braze.support.BrazeLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class i extends com.braze.requests.framework.b {

    /* renamed from: k, reason: collision with root package name */
    public final com.braze.requests.util.b f25060k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(com.braze.dispatch.h dispatchDataProvider) {
        super(m.f25070g, dispatchDataProvider);
        Intrinsics.d(dispatchDataProvider, "dispatchDataProvider");
        int k10 = dispatchDataProvider.f24408a.f24709o.k();
        this.f25060k = new com.braze.requests.util.b((int) TimeUnit.MINUTES.toMillis(1L), com.braze.requests.util.b.f25097g, k10, dispatchDataProvider.f24408a.f24709o.l());
    }

    public static final String b(com.braze.requests.framework.h hVar, long j10) {
        return C.p("Template request will not be retried. Marking as complete. ", hVar.a(j10));
    }

    public static final String c(com.braze.requests.framework.h hVar, long j10) {
        return C.p("Template request will expire before send time and is not eligible for a request retry. Not retrying or performing any fallback triggers. ", hVar.a(j10));
    }

    @Override // com.braze.requests.framework.b
    public final com.braze.requests.util.b a() {
        return this.f25060k;
    }

    @Override // com.braze.requests.framework.b
    public final void a(final long j10) {
        ArrayList arrayList = this.f25018e;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((com.braze.requests.framework.h) next).f25046d == com.braze.requests.framework.i.f25052b) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            final com.braze.requests.framework.h hVar = (com.braze.requests.framework.h) it2.next();
            final int i10 = 0;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: Z5.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i10) {
                        case 0:
                            return i.b(hVar, j10);
                        default:
                            return i.c(hVar, j10);
                    }
                }
            }, 7, (Object) null);
            hVar.a(j10, com.braze.requests.framework.i.f25055e);
        }
        ArrayList arrayList3 = this.f25018e;
        ArrayList arrayList4 = new ArrayList();
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            Object next2 = it3.next();
            if (((com.braze.requests.framework.h) next2).f25046d == com.braze.requests.framework.i.f25051a) {
                arrayList4.add(next2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it4 = arrayList4.iterator();
        while (it4.hasNext()) {
            Object next3 = it4.next();
            com.braze.requests.framework.h hVar2 = (com.braze.requests.framework.h) next3;
            n nVar = hVar2.f25043a;
            x xVar = nVar instanceof x ? (x) nVar : null;
            if ((xVar != null ? ((com.braze.triggers.events.i) xVar.f25117k).f25419b + xVar.n : -1L) < hVar2.f25044b) {
                arrayList5.add(next3);
            }
        }
        Iterator it5 = arrayList5.iterator();
        while (it5.hasNext()) {
            final com.braze.requests.framework.h hVar3 = (com.braze.requests.framework.h) it5.next();
            final int i11 = 1;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: Z5.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i11) {
                        case 0:
                            return i.b(hVar3, j10);
                        default:
                            return i.c(hVar3, j10);
                    }
                }
            }, 7, (Object) null);
            hVar3.a(j10, com.braze.requests.framework.i.f25055e);
        }
    }
}
