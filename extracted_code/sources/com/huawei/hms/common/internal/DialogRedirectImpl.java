package com.huawei.hms.common.internal;

import android.app.Activity;
import android.content.Intent;

/* loaded from: classes4.dex */
public class DialogRedirectImpl extends DialogRedirect {

    /* renamed from: a, reason: collision with root package name */
    private final Activity f33836a;

    /* renamed from: b, reason: collision with root package name */
    private final int f33837b;

    /* renamed from: c, reason: collision with root package name */
    private final Intent f33838c;

    public DialogRedirectImpl(Intent intent, Activity activity, int i10) {
        this.f33838c = intent;
        this.f33836a = activity;
        this.f33837b = i10;
    }

    @Override // com.huawei.hms.common.internal.DialogRedirect
    public final void redirect() {
        Activity activity;
        Intent intent = this.f33838c;
        if (intent == null || (activity = this.f33836a) == null) {
            return;
        }
        activity.startActivityForResult(intent, this.f33837b);
    }
}
