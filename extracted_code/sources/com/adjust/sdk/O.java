package com.adjust.sdk;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class O {

    /* renamed from: a, reason: collision with root package name */
    public final ActivityHandler f24167a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f24168b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public int f24169c = 0;

    public O(ActivityHandler activityHandler) {
        this.f24167a = activityHandler;
    }

    public final void a(Runnable runnable, String str) {
        if (this.f24169c != 3) {
            runnable.run();
        } else {
            this.f24167a.getAdjustConfig().getLogger().debug(A.B.m("Enqueuing \"", str, "\" action to be executed after first session delay ends"), new Object[0]);
            this.f24168b.add(runnable);
        }
    }

    public final void b(String str, IRunActivityHandler iRunActivityHandler) {
        int i10 = this.f24169c;
        ActivityHandler activityHandler = this.f24167a;
        if (i10 != 3) {
            iRunActivityHandler.run(activityHandler);
        } else {
            activityHandler.getAdjustConfig().getLogger().debug(A.B.m("Enqueuing \"", str, "\" action to be executed after first session delay ends"), new Object[0]);
            activityHandler.getAdjustConfig().preLaunchActions.preLaunchActionsArray.add(iRunActivityHandler);
        }
    }
}
