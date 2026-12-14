package com.braze.triggers.managers;

import M5.y;
import c6.C1595h;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class c {
    public final boolean a(com.braze.triggers.events.b triggerEvent, com.braze.triggers.actions.g action, long j10, long j11) {
        long j12;
        Intrinsics.d(triggerEvent, "triggerEvent");
        Intrinsics.d(action, "action");
        if (triggerEvent instanceof com.braze.triggers.events.h) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C1595h(18), 7, (Object) null);
            return true;
        }
        long nowInSeconds = DateTimeUtils.nowInSeconds();
        final long j13 = nowInSeconds + r0.f25397d;
        int i10 = action.f25370b.f25400g;
        if (i10 != -1) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new I5.a(i10, 16), 7, (Object) null);
            j12 = j10 + i10;
        } else {
            j12 = j10 + j11;
        }
        final long j14 = j12;
        if (j13 >= j14) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25327I, (Throwable) null, false, new Function0() { // from class: g6.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return com.braze.triggers.managers.c.a(j13, j14);
                }
            }, 6, (Object) null);
            return true;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new y(1, j11, j14, j13), 6, (Object) null);
        return false;
    }

    public static final String a() {
        return "Ignoring minimum time interval between triggered actions because the trigger event is a test.";
    }

    public static final String a(int i10) {
        return j0.f.f(i10, "Using override minimum display interval: ");
    }

    public static final String a(long j10, long j11) {
        StringBuilder n = j0.f.n("Minimum time interval requirement met for matched trigger. Action display time: ", j10, " . Next viable display time: ");
        n.append(j11);
        return n.toString();
    }

    public static final String a(long j10, long j11, long j12) {
        StringBuilder n = j0.f.n("Minimum time interval requirement and triggered action override time interval requirement of ", j10, " not met for matched trigger. Returning null. Next viable display time: ");
        n.append(j11);
        n.append(". Action display time: ");
        n.append(j12);
        return n.toString();
    }
}
