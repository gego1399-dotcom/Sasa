package com.braze.coroutine;

import Aj.k;
import com.braze.support.BrazeLogger;
import dl.C3027D;
import dl.C3047i0;
import dl.G;
import dl.J;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class f implements G {

    /* renamed from: a, reason: collision with root package name */
    public static final f f24376a = new f();

    /* renamed from: b, reason: collision with root package name */
    public static com.braze.events.d f24377b;

    /* renamed from: c, reason: collision with root package name */
    public static final k f24378c;

    static {
        e eVar = new e(C3027D.f42929a);
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.c(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
        f24378c = new C3047i0(newSingleThreadExecutor).plus(eVar).plus(J.d());
    }

    public static final String b() {
        return "Cancelling children of SerialCoroutineScope";
    }

    public final void a() {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new E5.c(24), 6, (Object) null);
        J.j(f24378c);
    }

    @Override // dl.G
    public final k getCoroutineContext() {
        return f24378c;
    }
}
