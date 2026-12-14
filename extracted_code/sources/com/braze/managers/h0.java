package com.braze.managers;

import B5.Y;
import com.braze.support.BrazeLogger;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class h0 {

    /* renamed from: a, reason: collision with root package name */
    public final com.braze.storage.f1 f24660a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f24661b;

    public h0(com.braze.storage.f1 brazeEventStorageProvider) {
        Intrinsics.d(brazeEventStorageProvider, "brazeEventStorageProvider");
        this.f24660a = brazeEventStorageProvider;
    }

    public static final String b(com.braze.models.k kVar) {
        return "Storage manager is closed. Not adding event: " + kVar;
    }

    public final void a(com.braze.models.k event) {
        Intrinsics.d(event, "event");
        if (this.f24661b) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new H5.g(event, 1), 6, (Object) null);
        } else {
            this.f24660a.a(event);
        }
    }

    public static final String b() {
        return "Started offline event recovery task.";
    }

    public final void a(LinkedHashSet events) {
        Intrinsics.d(events, "events");
        if (this.f24661b) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new Y(5, events), 6, (Object) null);
        } else {
            this.f24660a.a(events);
        }
    }

    public static final String a(Set set) {
        return "Storage manager is closed. Not deleting events: " + set;
    }

    public final void a(com.braze.events.d internalEventPublisher) {
        Intrinsics.d(internalEventPublisher, "internalEventPublisher");
        if (this.f24661b) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new H5.f(22), 6, (Object) null);
            return;
        }
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new H5.f(23), 7, (Object) null);
        List events = CollectionsKt.G0(this.f24660a.c());
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new Y(4, events), 6, (Object) null);
        Intrinsics.d(events, "events");
        internalEventPublisher.b(new com.braze.events.internal.dispatchmanager.c(com.braze.events.internal.dispatchmanager.b.f24505b, events, null, null, 12), com.braze.events.internal.dispatchmanager.c.class);
    }

    public static final String a() {
        return "Storage manager is closed. Not starting offline recovery.";
    }

    public static final String a(List list) {
        return "Adding events to dispatch from storage: " + list;
    }
}
