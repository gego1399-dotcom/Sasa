package com.braze.managers;

import A.B;
import M5.C0600d;
import Rh.C;
import com.braze.support.BrazeLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class f extends Cj.i implements Function1 {
    public f(Continuation continuation) {
        super(1, continuation);
    }

    public static final String a(d dVar) {
        return C.p("Removing banner from monitor list ", dVar.a());
    }

    public static final String b(d dVar) {
        return B.m("Error checking banner visibility for ", dVar.a(), ".Removing banner from visibility monitoring.");
    }

    @Override // Cj.a
    public final Continuation create(Continuation continuation) {
        return new f(continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return new f((Continuation) obj).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        ReentrantLock reentrantLock = j.f24680k;
        reentrantLock.lock();
        try {
            j.f24679j = null;
            Iterator it = j.f24681l.iterator();
            while (it.hasNext()) {
                d dVar = (d) it.next();
                try {
                    if (!dVar.f24636c) {
                        g gVar = j.f24677h;
                        if (gVar.a(dVar)) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) gVar, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C0600d(dVar, 0), 7, (Object) null);
                            it.remove();
                        }
                    }
                } catch (Exception e10) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) j.f24677h, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new C0600d(dVar, 1), 4, (Object) null);
                    it.remove();
                }
            }
            ArrayList arrayList = j.f24681l;
            if (arrayList == null || !arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (!((d) it2.next()).f24636c) {
                        g gVar2 = j.f24677h;
                        g.b();
                        break;
                    }
                }
            }
            return Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }
}
