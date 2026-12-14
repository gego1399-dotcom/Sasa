package com.braze.requests.framework;

import A.B;
import com.braze.requests.n;
import com.braze.support.BrazeLogger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.l;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final n f25043a;

    /* renamed from: b, reason: collision with root package name */
    public long f25044b;

    /* renamed from: c, reason: collision with root package name */
    public final long f25045c;

    /* renamed from: d, reason: collision with root package name */
    public i f25046d;

    /* renamed from: e, reason: collision with root package name */
    public int f25047e;

    /* renamed from: f, reason: collision with root package name */
    public Integer f25048f;

    /* renamed from: g, reason: collision with root package name */
    public long f25049g;

    /* renamed from: h, reason: collision with root package name */
    public int f25050h;

    public h(n request, long j10, long j11) {
        i state = i.f25051a;
        Intrinsics.d(request, "request");
        Intrinsics.d(state, "state");
        this.f25043a = request;
        this.f25044b = j10;
        this.f25045c = j11;
        this.f25046d = state;
        this.f25047e = 0;
        this.f25048f = null;
        this.f25049g = j11;
    }

    public final void a(final long j10, final i newState) {
        Intrinsics.d(newState, "newState");
        if (this.f25046d != newState) {
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeLogger.Priority priority = BrazeLogger.Priority.f25328V;
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, true, new Function0() { // from class: Y5.h
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return com.braze.requests.framework.h.a(com.braze.requests.framework.h.this, newState, j10);
                }
            }, 2, (Object) null);
            this.f25049g = j10;
            this.f25046d = newState;
            if (newState == i.f25052b) {
                this.f25050h++;
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, true, (Function0) new Y5.c(this, j10, 3), 2, (Object) null);
            }
        }
    }

    public static final String a(h hVar, i iVar, long j10) {
        return "Moving from " + hVar.f25046d + " -> " + iVar + " with time " + j10 + " for \n" + hVar.a(j10);
    }

    public static final String a(h hVar, long j10) {
        return "Moving to pending retry.Updated retry count: " + hVar.f25050h + " for: \n" + hVar.a(j10);
    }

    public final String a(long j10) {
        int hashCode = this.f25043a.hashCode();
        com.braze.requests.util.d e10 = ((com.braze.requests.b) this.f25043a).e();
        long j11 = this.f25044b - j10;
        long j12 = this.f25045c - j10;
        i iVar = this.f25046d;
        long j13 = this.f25049g - j10;
        int i10 = this.f25050h;
        StringBuilder sb2 = new StringBuilder("\n            |RequestInfo for ");
        sb2.append(hashCode);
        sb2.append(" \n            | at ");
        sb2.append(j10);
        sb2.append("\n            | request.target = ");
        sb2.append(e10);
        sb2.append("\n            | nextAdvance = ");
        sb2.append(j11);
        B.y(sb2, "\n            | createdAt = ", j12, "\n            | state = ");
        sb2.append(iVar);
        sb2.append("\n            | lastStateMovedAt = ");
        sb2.append(j13);
        sb2.append("\n            | timesMovedToRetry = ");
        sb2.append(i10);
        sb2.append("\n        ");
        return l.Z0(sb2.toString());
    }
}
