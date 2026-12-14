package com.braze.requests;

import Rh.C;
import com.braze.support.BrazeLogger;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class h implements p {

    /* renamed from: a, reason: collision with root package name */
    public final com.braze.events.e f25062a;

    /* renamed from: b, reason: collision with root package name */
    public final com.braze.managers.r f25063b;

    public h(com.braze.events.e internalEventPublisher, com.braze.managers.r brazeManager) {
        Intrinsics.d(internalEventPublisher, "internalEventPublisher");
        Intrinsics.d(brazeManager, "brazeManager");
        this.f25062a = internalEventPublisher;
        this.f25063b = brazeManager;
        new ArrayList();
    }

    @Override // com.braze.requests.p
    public final void a(com.braze.requests.framework.h requestInfo, com.braze.requests.framework.c requestDispatchCallback, boolean z5) {
        Intrinsics.d(requestInfo, "requestInfo");
        Intrinsics.d(requestDispatchCallback, "requestDispatchCallback");
        n nVar = requestInfo.f25043a;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new U.m(14, nVar), 7, (Object) null);
        com.braze.models.response.g gVar = new com.braze.models.response.g(nVar, new com.braze.communication.d(201, kotlin.collections.t.f50853a, 4), this.f25063b);
        com.braze.events.e eVar = this.f25062a;
        nVar.a(eVar, eVar, gVar);
        nVar.a(this.f25062a);
        requestDispatchCallback.a(gVar);
        ((com.braze.events.d) this.f25062a).b(new com.braze.events.internal.g(nVar), com.braze.events.internal.g.class);
    }

    public static final String a(n nVar) {
        return C.j(nVar.hashCode(), "Short circuiting execution of network request (", ") and immediately marking it as succeeded.");
    }
}
