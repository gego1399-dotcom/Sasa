package com.deliveryhero.perseus.hits;

import O4.EnumC0646m;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/deliveryhero/perseus/hits/WorkerStarter;", "", "", "initialDelay", "LO4/m;", "existingWorkPolicy", "", "startWorker", "(JLO4/m;)V", "startPeriodicWorker", "()V", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public interface WorkerStarter {
    void startPeriodicWorker();

    void startWorker(long initialDelay, EnumC0646m existingWorkPolicy);
}
