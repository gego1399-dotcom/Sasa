package com.braze.triggers.events;

import android.util.Base64;
import com.braze.models.k;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.support.StringUtils;

/* loaded from: classes.dex */
public abstract class i implements b {

    /* renamed from: d, reason: collision with root package name */
    public static final String f25417d = BrazeLogger.getBrazeLogTag((Class<?>) i.class);

    /* renamed from: a, reason: collision with root package name */
    public final long f25418a;

    /* renamed from: b, reason: collision with root package name */
    public final long f25419b;

    /* renamed from: c, reason: collision with root package name */
    public k f25420c;

    public i() {
        long nowInMilliseconds = DateTimeUtils.nowInMilliseconds();
        this.f25419b = nowInMilliseconds;
        this.f25418a = nowInMilliseconds / 1000;
    }

    public static String a(String str) {
        if (StringUtils.isNullOrBlank(str)) {
            return null;
        }
        try {
            return new String(Base64.decode(str, 0)).split("_")[0];
        } catch (Exception e10) {
            BrazeLogger.e(f25417d, "Unexpected error decoding Base64 encoded campaign Id " + str, e10);
            return null;
        }
    }

    public final k b() {
        return this.f25420c;
    }
}
