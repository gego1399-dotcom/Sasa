package io.sentry.android.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import io.sentry.Breadcrumb;
import io.sentry.Hint;
import io.sentry.IScopes;
import io.sentry.SentryLevel;
import java.nio.charset.Charset;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class F0 extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final IScopes f48151a;

    /* renamed from: b, reason: collision with root package name */
    public final SentryAndroidOptions f48152b;

    /* renamed from: c, reason: collision with root package name */
    public final io.sentry.android.core.internal.util.h f48153c = new io.sentry.android.core.internal.util.h(60000, 0);

    /* renamed from: d, reason: collision with root package name */
    public final char[] f48154d = new char[64];

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SystemEventsBreadcrumbsIntegration f48155e;

    public F0(SystemEventsBreadcrumbsIntegration systemEventsBreadcrumbsIntegration, IScopes iScopes, SentryAndroidOptions sentryAndroidOptions) {
        this.f48155e = systemEventsBreadcrumbsIntegration;
        this.f48151a = iScopes;
        this.f48152b = sentryAndroidOptions;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        E0 e02;
        Bundle extras;
        int i10;
        String action = intent.getAction();
        boolean equals = "android.intent.action.BATTERY_CHANGED".equals(action);
        SentryAndroidOptions sentryAndroidOptions = this.f48152b;
        String str = null;
        if (!equals) {
            e02 = null;
        } else {
            if (this.f48153c.a()) {
                return;
            }
            Float b7 = S.b(intent, sentryAndroidOptions);
            e02 = new E0(b7 != null ? Integer.valueOf(b7.intValue()) : null, S.d(intent, sentryAndroidOptions));
            SystemEventsBreadcrumbsIntegration systemEventsBreadcrumbsIntegration = this.f48155e;
            if (e02.equals(systemEventsBreadcrumbsIntegration.f48245l)) {
                return;
            } else {
                systemEventsBreadcrumbsIntegration.f48245l = e02;
            }
        }
        Breadcrumb breadcrumb = new Breadcrumb(System.currentTimeMillis());
        breadcrumb.setType("system");
        breadcrumb.setCategory("device.event");
        if (action != null) {
            int length = action.length();
            char[] cArr = this.f48154d;
            int length2 = cArr.length;
            int i11 = length - 1;
            while (true) {
                if (i11 < 0) {
                    break;
                }
                char charAt = action.charAt(i11);
                if (charAt == '.') {
                    str = new String(cArr, length2, cArr.length - length2);
                    break;
                }
                if (length2 == 0) {
                    Charset charset = io.sentry.util.p.f49623a;
                    int lastIndexOf = action.lastIndexOf(".");
                    if (lastIndexOf >= 0 && action.length() > (i10 = lastIndexOf + 1)) {
                        str = action.substring(i10);
                    }
                } else {
                    length2--;
                    cArr[length2] = charAt;
                    i11--;
                }
            }
            str = action;
        }
        if (str != null) {
            breadcrumb.setData("action", str);
        }
        if (e02 != null) {
            Integer num = e02.f48143a;
            if (num != null) {
                breadcrumb.setData("level", num);
            }
            Boolean bool = e02.f48144b;
            if (bool != null) {
                breadcrumb.setData("charging", bool);
            }
        } else if (sentryAndroidOptions.isEnableSystemEventBreadcrumbsExtras() && (extras = intent.getExtras()) != null && !extras.isEmpty()) {
            HashMap hashMap = new HashMap(extras.size());
            for (String str2 : extras.keySet()) {
                try {
                    Object obj = extras.get(str2);
                    if (obj != null) {
                        hashMap.put(str2, obj.toString());
                    }
                } catch (Throwable th2) {
                    sentryAndroidOptions.getLogger().h(SentryLevel.ERROR, th2, "%s key of the %s action threw an error.", str2, action);
                }
            }
            breadcrumb.setData("extras", hashMap);
        }
        breadcrumb.setLevel(SentryLevel.INFO);
        Hint hint = new Hint();
        hint.set("android:intent", intent);
        this.f48151a.addBreadcrumb(breadcrumb, hint);
    }
}
