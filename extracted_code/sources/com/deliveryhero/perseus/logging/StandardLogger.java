package com.deliveryhero.perseus.logging;

import Kj.n;
import com.deliveryhero.perseus.logging.types.LogCallback;
import io.sentry.SentryEvent;
import j0.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import wa.C5097a;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010!\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bJQ\u0010\u0013\u001a\u00020\u00122$\u0010\u000f\u001a \u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\t\u001a\u00020\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0005¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001b\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001d\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u001d\u0010\u001cJ!\u0010\u001e\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u001e\u0010\u001cR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b$\u0010!\"\u0004\b%\u0010#R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010&\u001a\u0004\b'\u0010\u0016\"\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b*\u0010\u001fR\u001c\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00170+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006."}, d2 = {"Lcom/deliveryhero/perseus/logging/StandardLogger;", "", "", "clientId", "sessionId", "", "debuggable", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "message", "enrichMessage", "(Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/Function3;", "", "", SentryEvent.JsonKeys.LOGGER, "throwable", "level", "", "log", "(LKj/n;Ljava/lang/String;Ljava/lang/Throwable;I)V", "hasCallbacks", "()Z", "Lcom/deliveryhero/perseus/logging/types/LogCallback;", "callback", "setLogPrintCallback", "(Lcom/deliveryhero/perseus/logging/types/LogCallback;)V", "i", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "w", "e", "Ljava/lang/String;", "getClientId", "()Ljava/lang/String;", "setClientId", "(Ljava/lang/String;)V", "getSessionId", "setSessionId", "Z", "getDebuggable", "setDebuggable", "(Z)V", "logTag", "", "callbacks", "Ljava/util/List;", "perseus.logging_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public class StandardLogger {
    private volatile List<LogCallback> callbacks;
    private String clientId;
    private boolean debuggable;
    private final String logTag;
    private String sessionId;

    public StandardLogger() {
        this(null, null, false, 7, null);
    }

    public static /* synthetic */ void e$default(StandardLogger standardLogger, String str, Throwable th2, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: e");
        }
        if ((i10 & 2) != 0) {
            th2 = null;
        }
        standardLogger.e(str, th2);
    }

    private final String enrichMessage(String message) {
        StringBuilder m = f.m(message);
        if (this.clientId.length() > 0) {
            m.append("clientId: ");
            m.append(this.clientId);
        }
        if (this.sessionId.length() > 0) {
            m.append("sessionId: ");
            m.append(this.sessionId);
        }
        return m.toString();
    }

    public static /* synthetic */ void i$default(StandardLogger standardLogger, String str, Throwable th2, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: i");
        }
        if ((i10 & 2) != 0) {
            th2 = null;
        }
        standardLogger.i(str, th2);
    }

    private final void log(n logger, String message, Throwable throwable, int level) {
        String enrichMessage = enrichMessage(message);
        Iterator<T> it = this.callbacks.iterator();
        while (it.hasNext()) {
            ((LogCallback) it.next()).invoke(enrichMessage, throwable, level);
        }
        if (this.debuggable) {
            logger.invoke(this.logTag, enrichMessage, throwable);
        }
    }

    public static /* synthetic */ void log$default(StandardLogger standardLogger, n nVar, String str, Throwable th2, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
        }
        if ((i11 & 4) != 0) {
            th2 = null;
        }
        standardLogger.log(nVar, str, th2, i10);
    }

    public static /* synthetic */ void w$default(StandardLogger standardLogger, String str, Throwable th2, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: w");
        }
        if ((i10 & 2) != 0) {
            th2 = null;
        }
        standardLogger.w(str, th2);
    }

    public final void e(String message, Throwable throwable) {
        Intrinsics.d(message, "message");
        log(new C5097a(2), message, throwable, 6);
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final boolean getDebuggable() {
        return this.debuggable;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final boolean hasCallbacks() {
        return !this.callbacks.isEmpty();
    }

    public final void i(String message, Throwable throwable) {
        Intrinsics.d(message, "message");
        log(new C5097a(1), message, throwable, 4);
    }

    public final void setClientId(String str) {
        Intrinsics.d(str, "<set-?>");
        this.clientId = str;
    }

    public final void setDebuggable(boolean z5) {
        this.debuggable = z5;
    }

    public final void setLogPrintCallback(LogCallback callback) {
        Intrinsics.d(callback, "callback");
        this.callbacks = CollectionsKt.f0(callback);
    }

    public final void setSessionId(String str) {
        Intrinsics.d(str, "<set-?>");
        this.sessionId = str;
    }

    public final void w(String message, Throwable throwable) {
        Intrinsics.d(message, "message");
        log(new C5097a(0), message, throwable, 5);
    }

    public StandardLogger(String clientId, String sessionId, boolean z5) {
        Intrinsics.d(clientId, "clientId");
        Intrinsics.d(sessionId, "sessionId");
        this.clientId = clientId;
        this.sessionId = sessionId;
        this.debuggable = z5;
        this.logTag = "Perseus";
        this.callbacks = new ArrayList();
    }

    public /* synthetic */ StandardLogger(String str, String str2, boolean z5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? true : z5);
    }
}
