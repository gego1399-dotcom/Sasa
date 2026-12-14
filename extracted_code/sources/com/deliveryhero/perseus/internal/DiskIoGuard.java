package com.deliveryhero.perseus.internal;

import A.B;
import android.os.Looper;
import android.os.Trace;
import com.deliveryhero.perseus.PerseusParamsConfig;
import com.deliveryhero.perseus.di.CoreModule;
import com.deliveryhero.perseus.di.LoggerModule;
import com.deliveryhero.perseus.logger.PerseusLogger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t6.C4860c;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0002H\f\"\u0004\b\u0000\u0010\f2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\f0\u0010H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u000eH\u0001J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0015"}, d2 = {"Lcom/deliveryhero/perseus/internal/DiskIoGuard;", "", "<init>", "()V", "UNKNOWN_THREAD_ID", "", "mainThreadId", "getMainThreadId", "()J", "mainThreadId$delegate", "Lkotlin/Lazy;", "trace", "T", "operationName", "", "block", "Lkotlin/Function0;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "assertNotMainThread", "", "reportMainThreadViolation", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class DiskIoGuard {
    private static final long UNKNOWN_THREAD_ID = -1;
    public static final DiskIoGuard INSTANCE = new DiskIoGuard();

    /* renamed from: mainThreadId$delegate, reason: from kotlin metadata */
    private static final Lazy mainThreadId = LazyKt.a(j.f50883a, new C4860c(16));

    private DiskIoGuard() {
    }

    private final long getMainThreadId() {
        return ((Number) mainThreadId.getValue()).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long mainThreadId_delegate$lambda$0() {
        Thread thread;
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper == null || (thread = mainLooper.getThread()) == null) {
            return -1L;
        }
        return thread.getId();
    }

    private final void reportMainThreadViolation(String operationName) {
        String m = B.m("Disk I/O operation '", operationName, "' must not run on the main thread");
        PerseusParamsConfig configOrNull = CoreModule.INSTANCE.getPerseusConfigProvider().getConfigOrNull();
        if (configOrNull != null && configOrNull.getDebuggable()) {
            throw new IllegalStateException(m);
        }
        PerseusLogger.e$default(LoggerModule.INSTANCE.getPerseusLogger(), m, null, false, 6, null);
    }

    public final void assertNotMainThread(String operationName) {
        Intrinsics.d(operationName, "operationName");
        if (Thread.currentThread().getId() != getMainThreadId()) {
            return;
        }
        reportMainThreadViolation(operationName);
    }

    public final <T> T trace(String operationName, Function0<? extends T> block) {
        Intrinsics.d(operationName, "operationName");
        Intrinsics.d(block, "block");
        assertNotMainThread(operationName);
        Trace.beginSection(operationName);
        try {
            return block.invoke();
        } finally {
            Trace.endSection();
        }
    }
}
