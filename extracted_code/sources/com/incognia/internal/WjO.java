package com.incognia.internal;

/* loaded from: classes.dex */
public abstract class WjO {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003e A[Catch: all -> 0x0045, TRY_LEAVE, TryCatch #0 {all -> 0x0045, blocks: (B:2:0x0000, B:4:0x0014, B:7:0x003e, B:12:0x0019, B:14:0x0020, B:15:0x0024, B:17:0x002a, B:21:0x0038), top: B:1:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void b(android.content.Context r4, int r5) {
        /*
            java.lang.String r0 = "jobscheduler"
            java.lang.Object r4 = r4.getSystemService(r0)     // Catch: java.lang.Throwable -> L45
            android.app.job.JobScheduler r4 = (android.app.job.JobScheduler) r4     // Catch: java.lang.Throwable -> L45
            com.incognia.internal.CnH r0 = com.incognia.internal.CnH.f35271b     // Catch: java.lang.Throwable -> L45
            r1 = 0
            r2 = 2
            r3 = 24
            boolean r0 = com.incognia.internal.CnH.b(r0, r3, r1, r2)     // Catch: java.lang.Throwable -> L45
            if (r0 == 0) goto L19
            android.app.job.JobInfo r5 = r4.getPendingJob(r5)     // Catch: java.lang.Throwable -> L45
            goto L3b
        L19:
            java.util.List r0 = r4.getAllPendingJobs()     // Catch: java.lang.Throwable -> L45
            r1 = 0
            if (r0 == 0) goto L3c
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L45
        L24:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> L45
            if (r2 == 0) goto L38
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> L45
            r3 = r2
            android.app.job.JobInfo r3 = (android.app.job.JobInfo) r3     // Catch: java.lang.Throwable -> L45
            int r3 = r3.getId()     // Catch: java.lang.Throwable -> L45
            if (r3 != r5) goto L24
            r1 = r2
        L38:
            r5 = r1
            android.app.job.JobInfo r5 = (android.app.job.JobInfo) r5     // Catch: java.lang.Throwable -> L45
        L3b:
            r1 = r5
        L3c:
            if (r1 == 0) goto L45
            int r5 = r1.getId()     // Catch: java.lang.Throwable -> L45
            r4.cancel(r5)     // Catch: java.lang.Throwable -> L45
        L45:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.WjO.b(android.content.Context, int):void");
    }
}
