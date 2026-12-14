package com.braze.storage;

import B5.C0182h;
import B5.C0197x;
import Rh.C;
import b6.C1479c;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.support.BrazeLogger;
import dl.J;
import java.util.Collection;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class f1 {

    /* renamed from: a, reason: collision with root package name */
    public final j f25176a;

    /* renamed from: b, reason: collision with root package name */
    public final com.braze.events.d f25177b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f25178c;

    public f1(j storage, com.braze.events.d eventPublisher) {
        Intrinsics.d(storage, "storage");
        Intrinsics.d(eventPublisher, "eventPublisher");
        this.f25176a = storage;
        this.f25177b = eventPublisher;
    }

    public static final String a() {
        return "Storage provider is closed. Not getting all events.";
    }

    public static final String b() {
        return "Failed to get all events from storage.";
    }

    public static final String d() {
        return "Failed to log storage exception";
    }

    public final Collection c() {
        boolean z5 = this.f25178c;
        kotlin.collections.u uVar = kotlin.collections.u.f50854a;
        if (z5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new defpackage.c(20), 6, (Object) null);
            return uVar;
        }
        try {
            return this.f25176a.b();
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new defpackage.c(21), 4, (Object) null);
            a(e10);
            return uVar;
        }
    }

    public final void a(com.braze.models.k event) {
        Intrinsics.d(event, "event");
        a("add event " + event, new C0197x(20, this, event));
    }

    public static final Unit a(f1 f1Var, com.braze.models.k kVar) {
        f1Var.f25176a.a(kVar);
        return Unit.INSTANCE;
    }

    public final void a(Set events) {
        Intrinsics.d(events, "events");
        a("delete events " + events, new C0197x(19, this, events));
    }

    public static final Unit a(f1 f1Var, Set set) {
        f1Var.f25176a.a(set);
        return Unit.INSTANCE;
    }

    public final void a(Exception exc) {
        try {
            this.f25177b.b(new com.braze.exceptions.b("A storage exception has occurred!", exc), com.braze.exceptions.b.class);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new C1479c(24), 4, (Object) null);
        }
    }

    public final void a(String str, Function0 function0) {
        if (this.f25178c) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new C0182h(str, 19), 6, (Object) null);
        } else {
            J.x(BrazeCoroutineScope.INSTANCE, null, null, new e1(function0, this, str, null), 3);
        }
    }

    public static final String a(String str) {
        return C.p("Storage provider is closed. Failed to ", str);
    }
}
