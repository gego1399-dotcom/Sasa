package androidx.work;

import O4.y;
import android.content.Context;
import java.util.Collections;
import java.util.List;
import v4.InterfaceC5020b;

/* loaded from: classes.dex */
public final class WorkManagerInitializer implements InterfaceC5020b {
    static {
        y.d("WrkMgrInitializer");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
    
        r2 = r4.getApplicationContext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
    
        if (P4.w.f12329l != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0036, code lost:
    
        P4.w.f12329l = P4.y.K(r2, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
    
        P4.w.f12328k = P4.w.f12329l;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static P4.w a(android.content.Context r4) {
        /*
            O4.y r0 = O4.y.c()
            r0.getClass()
            O4.A r0 = new O4.A
            r0.<init>()
            O4.b r1 = new O4.b
            r1.<init>(r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.d(r4, r0)
            java.lang.Object r0 = P4.w.m
            monitor-enter(r0)
            P4.w r2 = P4.w.f12328k     // Catch: java.lang.Throwable -> L2a
            if (r2 == 0) goto L2c
            P4.w r3 = P4.w.f12329l     // Catch: java.lang.Throwable -> L2a
            if (r3 != 0) goto L22
            goto L2c
        L22:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2a
            java.lang.String r1 = "WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information."
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L2a
            throw r4     // Catch: java.lang.Throwable -> L2a
        L2a:
            r4 = move-exception
            goto L46
        L2c:
            if (r2 != 0) goto L40
            android.content.Context r2 = r4.getApplicationContext()     // Catch: java.lang.Throwable -> L2a
            P4.w r3 = P4.w.f12329l     // Catch: java.lang.Throwable -> L2a
            if (r3 != 0) goto L3c
            P4.w r1 = P4.y.K(r2, r1)     // Catch: java.lang.Throwable -> L2a
            P4.w.f12329l = r1     // Catch: java.lang.Throwable -> L2a
        L3c:
            P4.w r1 = P4.w.f12329l     // Catch: java.lang.Throwable -> L2a
            P4.w.f12328k = r1     // Catch: java.lang.Throwable -> L2a
        L40:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2a
            P4.w r4 = P4.w.a(r4)
            return r4
        L46:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2a
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.WorkManagerInitializer.a(android.content.Context):P4.w");
    }

    @Override // v4.InterfaceC5020b
    public final /* bridge */ /* synthetic */ Object create(Context context) {
        return a(context);
    }

    @Override // v4.InterfaceC5020b
    public final List dependencies() {
        return Collections.EMPTY_LIST;
    }
}
