package com.deliveryhero.perseus.logger;

import android.util.Log;
import com.deliveryhero.perseus.PerseusParamsConfig;
import com.deliveryhero.perseus.di.CoreModule;
import com.deliveryhero.perseus.di.PerseusAppComponent;
import com.deliveryhero.perseus.logging.StandardLogger;
import dl.G;
import dl.J;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ+\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0005\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0005\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u000fJ+\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0005\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u000fR$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001a\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/deliveryhero/perseus/logger/PerseusLogger;", "", "<init>", "()V", "", "refreshMetadata", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "isEnabled", "()Z", "", "message", "", "throwable", "i", "(Ljava/lang/String;Ljava/lang/Throwable;Z)V", "w", "e", "Lcom/deliveryhero/perseus/logging/StandardLogger;", "standardLogger", "Lcom/deliveryhero/perseus/logging/StandardLogger;", "getStandardLogger", "()Lcom/deliveryhero/perseus/logging/StandardLogger;", "setStandardLogger", "(Lcom/deliveryhero/perseus/logging/StandardLogger;)V", "Ldl/G;", "scope", "Ldl/G;", "getScope", "()Ldl/G;", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class PerseusLogger {
    private final G scope = J.b(J.d());
    private StandardLogger standardLogger;

    public PerseusLogger() {
        try {
            this.standardLogger = new StandardLogger(null, null, false, 7, null);
        } catch (NoClassDefFoundError unused) {
            Log.w("perseus", "no logging library is detected. revert to no-op.");
        }
    }

    public static /* synthetic */ void e$default(PerseusLogger perseusLogger, String str, Throwable th2, boolean z5, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th2 = null;
        }
        if ((i10 & 4) != 0) {
            z5 = true;
        }
        perseusLogger.e(str, th2, z5);
    }

    public static /* synthetic */ void i$default(PerseusLogger perseusLogger, String str, Throwable th2, boolean z5, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th2 = null;
        }
        if ((i10 & 4) != 0) {
            z5 = true;
        }
        perseusLogger.i(str, th2, z5);
    }

    private final boolean isEnabled() {
        StandardLogger standardLogger = this.standardLogger;
        boolean z5 = false;
        if (standardLogger == null) {
            return false;
        }
        if (standardLogger.hasCallbacks() || !PerseusAppComponent.INSTANCE.isInitialized()) {
            return true;
        }
        PerseusParamsConfig configOrNull = CoreModule.INSTANCE.getPerseusConfigProvider().getConfigOrNull();
        if (configOrNull != null && !configOrNull.getDebuggable()) {
            z5 = true;
        }
        return !z5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0091, code lost:
    
        if (r8 == r1) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0073, code lost:
    
        if (r8 == r1) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object refreshMetadata(kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.deliveryhero.perseus.logger.PerseusLogger$refreshMetadata$1
            if (r0 == 0) goto L13
            r0 = r8
            com.deliveryhero.perseus.logger.PerseusLogger$refreshMetadata$1 r0 = (com.deliveryhero.perseus.logger.PerseusLogger$refreshMetadata$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.logger.PerseusLogger$refreshMetadata$1 r0 = new com.deliveryhero.perseus.logger.PerseusLogger$refreshMetadata$1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4c
            if (r2 == r5) goto L44
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r0 = r0.L$0
            com.deliveryhero.perseus.logging.StandardLogger r0 = (com.deliveryhero.perseus.logging.StandardLogger) r0
            kotlin.ResultKt.a(r8)
            goto Lb1
        L34:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L3c:
            java.lang.Object r2 = r0.L$0
            com.deliveryhero.perseus.logging.StandardLogger r2 = (com.deliveryhero.perseus.logging.StandardLogger) r2
            kotlin.ResultKt.a(r8)
            goto L94
        L44:
            java.lang.Object r2 = r0.L$0
            com.deliveryhero.perseus.logging.StandardLogger r2 = (com.deliveryhero.perseus.logging.StandardLogger) r2
            kotlin.ResultKt.a(r8)
            goto L76
        L4c:
            kotlin.ResultKt.a(r8)
            com.deliveryhero.perseus.di.PerseusAppComponent r8 = com.deliveryhero.perseus.di.PerseusAppComponent.INSTANCE
            boolean r8 = r8.isInitialized()
            if (r8 == 0) goto Lb6
            com.deliveryhero.perseus.di.CoreModule r8 = com.deliveryhero.perseus.di.CoreModule.INSTANCE
            com.deliveryhero.perseus.core.config.PerseusConfigProvider r2 = r8.getPerseusConfigProvider()
            boolean r2 = r2.isConfigurationInitialized()
            if (r2 == 0) goto Lb6
            com.deliveryhero.perseus.logging.StandardLogger r2 = r7.standardLogger
            if (r2 == 0) goto L7f
            com.deliveryhero.perseus.core.config.PerseusConfigProvider r8 = r8.getPerseusConfigProvider()
            r0.L$0 = r2
            r0.label = r5
            java.lang.Object r8 = r8.getConfig(r0)
            if (r8 != r1) goto L76
            goto Lad
        L76:
            com.deliveryhero.perseus.PerseusParamsConfig r8 = (com.deliveryhero.perseus.PerseusParamsConfig) r8
            boolean r8 = r8.getDebuggable()
            r2.setDebuggable(r8)
        L7f:
            com.deliveryhero.perseus.logging.StandardLogger r2 = r7.standardLogger
            if (r2 == 0) goto L99
            com.deliveryhero.perseus.di.CoreModule r8 = com.deliveryhero.perseus.di.CoreModule.INSTANCE
            com.deliveryhero.perseus.core.session.ClientIdProvider r8 = r8.getClientIdProvider()
            r0.L$0 = r2
            r0.label = r4
            java.lang.Object r8 = r8.getClientId(r0)
            if (r8 != r1) goto L94
            goto Lad
        L94:
            java.lang.String r8 = (java.lang.String) r8
            r2.setClientId(r8)
        L99:
            com.deliveryhero.perseus.logging.StandardLogger r8 = r7.standardLogger
            if (r8 == 0) goto Lb6
            com.deliveryhero.perseus.di.CoreModule r2 = com.deliveryhero.perseus.di.CoreModule.INSTANCE
            com.deliveryhero.perseus.core.session.AppSessionManager r2 = r2.getAppSessionManager()
            r0.L$0 = r8
            r0.label = r3
            java.lang.Object r0 = r2.getUserSessionId(r0)
            if (r0 != r1) goto Lae
        Lad:
            return r1
        Lae:
            r6 = r0
            r0 = r8
            r8 = r6
        Lb1:
            java.lang.String r8 = (java.lang.String) r8
            r0.setSessionId(r8)
        Lb6:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.logger.PerseusLogger.refreshMetadata(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ void w$default(PerseusLogger perseusLogger, String str, Throwable th2, boolean z5, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th2 = null;
        }
        if ((i10 & 4) != 0) {
            z5 = true;
        }
        perseusLogger.w(str, th2, z5);
    }

    public final void e(String message, Throwable throwable, boolean refreshMetadata) {
        Intrinsics.d(message, "message");
        if (isEnabled()) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            Intrinsics.c(stackTrace, "getStackTrace(...)");
            J.x(this.scope, null, null, new PerseusLogger$e$1(throwable, message, ArraysKt.S(stackTrace, "\n\t", null, null, null, 62), refreshMetadata, this, null), 3);
        }
    }

    public final G getScope() {
        return this.scope;
    }

    public final StandardLogger getStandardLogger() {
        return this.standardLogger;
    }

    public final void i(String message, Throwable throwable, boolean refreshMetadata) {
        Intrinsics.d(message, "message");
        if (isEnabled()) {
            J.x(this.scope, null, null, new PerseusLogger$i$1(refreshMetadata, this, message, throwable, null), 3);
        }
    }

    public final void setStandardLogger(StandardLogger standardLogger) {
        this.standardLogger = standardLogger;
    }

    public final void w(String message, Throwable throwable, boolean refreshMetadata) {
        Intrinsics.d(message, "message");
        if (isEnabled()) {
            J.x(this.scope, null, null, new PerseusLogger$w$1(refreshMetadata, this, message, throwable, null), 3);
        }
    }
}
