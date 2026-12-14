package com.braze.requests.framework;

import A.B;
import B5.C0177c;
import Rh.C;
import U.m;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class e implements c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f25026a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f25027b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f25028c;

    public e(g gVar, h hVar, b bVar) {
        this.f25026a = gVar;
        this.f25027b = hVar;
        this.f25028c = bVar;
    }

    @Override // com.braze.requests.framework.c
    public final void a(com.braze.models.response.g apiResponse) {
        Intrinsics.d(apiResponse, "apiResponse");
        ReentrantLock reentrantLock = this.f25026a.f25037g;
        h hVar = this.f25027b;
        b bVar = this.f25028c;
        reentrantLock.lock();
        try {
            long nowInMillisecondsSystemClock = DateTimeUtils.nowInMillisecondsSystemClock();
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, g.n, (BrazeLogger.Priority) null, (Throwable) null, true, (Function0) new Y5.c(hVar, nowInMillisecondsSystemClock, 1), 6, (Object) null);
            hVar.a(nowInMillisecondsSystemClock, i.f25055e);
            bVar.a(nowInMillisecondsSystemClock, hVar, apiResponse);
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public static final String a(h hVar, long j10) {
        return C.p("Request success received for ", hVar.a(j10));
    }

    @Override // com.braze.requests.framework.c
    public final void a(com.braze.models.response.a apiResponse) {
        g gVar;
        Intrinsics.d(apiResponse, "apiResponse");
        g gVar2 = this.f25026a;
        ReentrantLock reentrantLock = gVar2.f25037g;
        h hVar = this.f25027b;
        b bVar = this.f25028c;
        reentrantLock.lock();
        try {
            long nowInMillisecondsSystemClock = DateTimeUtils.nowInMillisecondsSystemClock();
            com.braze.models.response.g gVar3 = apiResponse instanceof com.braze.models.response.g ? (com.braze.models.response.g) apiResponse : null;
            com.braze.models.response.d dVar = gVar3 != null ? gVar3.f24902d : null;
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeLogger.brazelog$default(brazeLogger, g.n, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C0177c(hVar, nowInMillisecondsSystemClock, dVar, 1), 14, (Object) null);
            hVar.a(nowInMillisecondsSystemClock, i.f25052b);
            bVar.a(nowInMillisecondsSystemClock, hVar, apiResponse);
            if (dVar instanceof com.braze.models.response.h) {
                gVar2.f25039i = nowInMillisecondsSystemClock;
                gVar2.f25038h = ((com.braze.requests.b) ((com.braze.models.response.h) dVar).f24914a).f24992i;
                C0177c c0177c = new C0177c(2, nowInMillisecondsSystemClock, gVar2, hVar);
                gVar = gVar2;
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) c0177c, 7, (Object) null);
                gVar.f25040j = nowInMillisecondsSystemClock + g.f25029o;
            } else {
                gVar = gVar2;
            }
            if (dVar instanceof com.braze.models.response.e) {
                gVar.f25041k.incrementAndGet();
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new m(18, gVar), 7, (Object) null);
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public static final String a(h hVar, long j10, com.braze.models.response.d dVar) {
        return "Request failure received " + hVar.a(j10) + " \n" + dVar;
    }

    public static final String a(g gVar, h hVar, long j10) {
        return B.B("Got failed token ", gVar.d(), " for\n ", hVar.a(j10));
    }

    public static final String a(g gVar) {
        return j0.f.f(gVar.c().get(), "Incremented invalidApiKeyErrorCounter to ");
    }
}
