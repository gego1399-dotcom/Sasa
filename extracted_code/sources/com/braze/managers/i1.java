package com.braze.managers;

import Aj.l;
import com.braze.storage.w2;
import com.braze.support.BrazeLogger;
import dl.G;
import dl.J;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import nl.C4457h;

/* loaded from: classes3.dex */
public final class i1 extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f24675a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j1 f24676b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(j1 j1Var, Continuation continuation) {
        super(2, continuation);
        this.f24676b = j1Var;
    }

    public static final String a() {
        return "User cache was locked, waiting.";
    }

    public static final String b() {
        return "User cache notified. Continuing UserDependencyManager shutdown";
    }

    public static final String c() {
        return "Device cache was locked, waiting.";
    }

    public static final String d() {
        return "Device cache notified. Continuing UserDependencyManager shutdown";
    }

    public static final String e() {
        return "Exception while shutting down dispatch manager. Continuing.";
    }

    public static final String f() {
        return "Exception while stopping data sync. Continuing.";
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        i1 i1Var = new i1(this.f24676b, continuation);
        i1Var.f24675a = obj;
        return i1Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        i1 i1Var = new i1(this.f24676b, (Continuation) obj2);
        i1Var.f24675a = (G) obj;
        return i1Var.invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        com.braze.storage.w0 w0Var;
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        G g8 = (G) this.f24675a;
        try {
            C4457h c4457h = (C4457h) this.f24676b.d().f25136a;
            c4457h.getClass();
            atomicIntegerFieldUpdater = C4457h.f53301g;
            if (Math.max(atomicIntegerFieldUpdater.get(c4457h), 0) == 0) {
                BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
                BrazeLogger.brazelog$default(brazeLogger, (Object) g8, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new M5.h(7), 6, (Object) null);
                w2 d7 = this.f24676b.d();
                d7.getClass();
                J.y(l.f841a, new com.braze.storage.a(d7, null));
                BrazeLogger.brazelog$default(brazeLogger, (Object) g8, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.h(8), 7, (Object) null);
            }
            w0Var = this.f24676b.m;
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) g8, BrazeLogger.Priority.f25329W, (Throwable) e10, false, (Function0) new M5.h(11), 4, (Object) null);
        }
        if (w0Var == null) {
            Intrinsics.k("deviceCache");
            throw null;
        }
        C4457h c4457h2 = (C4457h) w0Var.f25136a;
        c4457h2.getClass();
        if (Math.max(atomicIntegerFieldUpdater.get(c4457h2), 0) == 0) {
            BrazeLogger brazeLogger2 = BrazeLogger.INSTANCE;
            BrazeLogger.brazelog$default(brazeLogger2, (Object) g8, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new M5.h(9), 6, (Object) null);
            com.braze.storage.w0 w0Var2 = this.f24676b.m;
            if (w0Var2 == null) {
                Intrinsics.k("deviceCache");
                throw null;
            }
            J.y(l.f841a, new com.braze.storage.a(w0Var2, null));
            BrazeLogger.brazelog$default(brazeLogger2, (Object) g8, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.h(10), 7, (Object) null);
        }
        this.f24676b.f24695F.g();
        this.f24676b.n.c();
        this.f24676b.f24713s.m();
        try {
            this.f24676b.f24712r.f();
        } catch (Exception e11) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) g8, BrazeLogger.Priority.f25329W, (Throwable) e11, false, (Function0) new M5.h(12), 4, (Object) null);
        }
        return Unit.INSTANCE;
    }
}
