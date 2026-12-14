package com.braze.storage;

import com.braze.support.BrazeLogger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class y0 {

    /* renamed from: a, reason: collision with root package name */
    public final q2 f25320a;

    /* renamed from: b, reason: collision with root package name */
    public final com.braze.events.d f25321b;

    public y0(q2 sessionStorageManager, com.braze.events.d eventPublisher) {
        Intrinsics.d(sessionStorageManager, "sessionStorageManager");
        Intrinsics.d(eventPublisher, "eventPublisher");
        this.f25320a = sessionStorageManager;
        this.f25321b = eventPublisher;
    }

    public static final String a() {
        return "Failed to get the active session from the storage.";
    }

    public static final String b() {
        return "Failed to delete the sealed session from the storage.";
    }

    public static final String d() {
        return "Error occured while publishing exception.";
    }

    public static final String e() {
        return "Failed to upsert active session in the storage.";
    }

    public final com.braze.models.p c() {
        try {
            return this.f25320a.c();
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new b6.l(18), 4, (Object) null);
            a(this.f25321b, e10);
            return null;
        }
    }

    public final void a(com.braze.models.p session) {
        Intrinsics.d(session, "session");
        try {
            this.f25320a.a(session);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new b6.n(12), 4, (Object) null);
            a(this.f25321b, e10);
        }
    }

    public final void a(String sessionId) {
        Intrinsics.d(sessionId, "sessionId");
        try {
            this.f25320a.a(sessionId);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new b6.n(13), 4, (Object) null);
            a(this.f25321b, e10);
        }
    }

    public final void a(com.braze.events.d eventPublisher, Exception throwable) {
        Intrinsics.d(eventPublisher, "eventPublisher");
        Intrinsics.d(throwable, "throwable");
        try {
            eventPublisher.b(new com.braze.exceptions.b("A storage exception has occurred. Please view the stack trace for more details.", throwable), com.braze.exceptions.b.class);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new b6.n(14), 4, (Object) null);
        }
    }
}
