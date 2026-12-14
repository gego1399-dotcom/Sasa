package com.huawei.hms.push.task;

import android.content.Context;
import android.content.Intent;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.push.utils.PushBiUtil;
import com.huawei.hms.support.api.entity.push.PushNaming;
import java.util.concurrent.Callable;

/* loaded from: classes4.dex */
public class IntentCallable implements Callable<Void> {

    /* renamed from: a, reason: collision with root package name */
    private Context f34930a;

    /* renamed from: b, reason: collision with root package name */
    private Intent f34931b;

    /* renamed from: c, reason: collision with root package name */
    private String f34932c;

    public IntentCallable(Context context, Intent intent, String str) {
        this.f34930a = context;
        this.f34931b = intent;
        this.f34932c = str;
    }

    @Override // java.util.concurrent.Callable
    public Void call() throws Exception {
        this.f34930a.sendBroadcast(this.f34931b);
        PushBiUtil.reportExit(this.f34930a, PushNaming.SET_NOTIFY_FLAG, this.f34932c, ErrorEnum.SUCCESS);
        return null;
    }
}
