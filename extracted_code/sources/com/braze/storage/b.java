package com.braze.storage;

import com.braze.support.BrazeLogger;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.functions.Function0;
import nl.AbstractC4459j;
import nl.C4457h;
import nl.C4458i;
import nl.InterfaceC4454e;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC4454e f25136a;

    public b() {
        int i10 = AbstractC4459j.f53304a;
        this.f25136a = new C4458i(1, 0);
    }

    public static final String b(b bVar) {
        return "Cache locked successfully for export: " + bVar;
    }

    public final synchronized Object a() {
        int i10;
        boolean z5;
        Object obj;
        try {
            C4457h c4457h = (C4457h) this.f25136a;
            int i11 = c4457h.f53302a;
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C4457h.f53301g;
            while (true) {
                int i12 = atomicIntegerFieldUpdater.get(c4457h);
                if (i12 > i11) {
                    do {
                        i10 = atomicIntegerFieldUpdater.get(c4457h);
                        if (i10 > i11) {
                        }
                    } while (!atomicIntegerFieldUpdater.compareAndSet(c4457h, i10, i11));
                } else {
                    if (i12 <= 0) {
                        z5 = false;
                        break;
                    }
                    if (atomicIntegerFieldUpdater.compareAndSet(c4457h, i12, i12 - 1)) {
                        z5 = true;
                        break;
                    }
                }
            }
            if (z5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new b6.i(this, 1), 7, (Object) null);
                obj = c();
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new defpackage.c(19), 7, (Object) null);
                obj = null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return obj;
    }

    public abstract Object c();

    public abstract void c(Object obj, boolean z5);

    public static final String b() {
        return "Received call to export dirty object, but the cache was already locked.";
    }

    public static final String b(Object obj, boolean z5) {
        return "Tried to confirm outboundObject [" + obj + "] with success [" + z5 + "], but the cache wasn't locked, so not doing anything.";
    }

    public final synchronized void a(final Object obj, final boolean z5) {
        C4457h c4457h = (C4457h) this.f25136a;
        c4457h.getClass();
        if (Math.max(C4457h.f53301g.get(c4457h), 0) != 0) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, new Function0() { // from class: b6.h
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return com.braze.storage.b.b(obj, z5);
                }
            }, 6, (Object) null);
            return;
        }
        c(obj, z5);
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new b6.i(this, 0), 6, (Object) null);
        ((C4457h) this.f25136a).f();
    }

    public static final String a(b bVar) {
        return "Notifying confirmAndUnlock listeners for cache: " + bVar;
    }
}
