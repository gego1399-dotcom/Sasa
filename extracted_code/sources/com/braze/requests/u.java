package com.braze.requests;

import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.storage.k2;
import dl.J;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class u implements p {

    /* renamed from: a, reason: collision with root package name */
    public final com.braze.communication.e f25089a;

    /* renamed from: b, reason: collision with root package name */
    public final com.braze.events.e f25090b;

    /* renamed from: c, reason: collision with root package name */
    public final com.braze.events.e f25091c;

    /* renamed from: d, reason: collision with root package name */
    public final k2 f25092d;

    /* renamed from: e, reason: collision with root package name */
    public final com.braze.storage.p f25093e;

    /* renamed from: f, reason: collision with root package name */
    public final com.braze.managers.r f25094f;

    /* renamed from: g, reason: collision with root package name */
    public final com.braze.requests.util.a f25095g;

    public u(com.braze.communication.e httpConnector, com.braze.events.e internalEventPublisher, com.braze.events.e externalEventPublisher, k2 serverConfigStorageProvider, com.braze.storage.p contentCardsStorageProvider, com.braze.managers.r brazeManager, com.braze.requests.util.a endpointMetadataProvider) {
        Intrinsics.d(httpConnector, "httpConnector");
        Intrinsics.d(internalEventPublisher, "internalEventPublisher");
        Intrinsics.d(externalEventPublisher, "externalEventPublisher");
        Intrinsics.d(serverConfigStorageProvider, "serverConfigStorageProvider");
        Intrinsics.d(contentCardsStorageProvider, "contentCardsStorageProvider");
        Intrinsics.d(brazeManager, "brazeManager");
        Intrinsics.d(endpointMetadataProvider, "endpointMetadataProvider");
        this.f25089a = httpConnector;
        this.f25090b = internalEventPublisher;
        this.f25091c = externalEventPublisher;
        this.f25092d = serverConfigStorageProvider;
        this.f25093e = contentCardsStorageProvider;
        this.f25094f = brazeManager;
        this.f25095g = endpointMetadataProvider;
    }

    @Override // com.braze.requests.p
    public final void a(com.braze.requests.framework.h requestInfo, com.braze.requests.framework.c requestDispatchCallback, boolean z5) {
        Intrinsics.d(requestInfo, "requestInfo");
        Intrinsics.d(requestDispatchCallback, "requestDispatchCallback");
        if (z5) {
            new d(requestInfo, this.f25089a, this.f25090b, this.f25091c, this.f25094f, this.f25092d, this.f25093e, this.f25095g, requestDispatchCallback).c();
        } else {
            J.x(BrazeCoroutineScope.INSTANCE, null, null, new t(this, requestInfo, requestDispatchCallback, null), 3);
        }
    }
}
