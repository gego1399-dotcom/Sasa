package com.huawei.hms.hatool;

import android.content.Context;
import android.os.UserManager;
import io.sentry.SentryBaseEvent;

/* loaded from: classes4.dex */
public class q1 {

    /* renamed from: c, reason: collision with root package name */
    private static q1 f34329c = new q1();

    /* renamed from: a, reason: collision with root package name */
    private boolean f34330a = false;

    /* renamed from: b, reason: collision with root package name */
    private Context f34331b = q0.i();

    private q1() {
    }

    public static q1 b() {
        return f34329c;
    }

    public boolean a() {
        if (!this.f34330a) {
            Context context = this.f34331b;
            if (context == null) {
                return false;
            }
            UserManager userManager = (UserManager) context.getSystemService(SentryBaseEvent.JsonKeys.USER);
            if (userManager != null) {
                this.f34330a = userManager.isUserUnlocked();
            } else {
                this.f34330a = false;
            }
        }
        return this.f34330a;
    }
}
