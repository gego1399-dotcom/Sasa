package com.braze.managers;

import android.content.Context;
import android.content.SharedPreferences;
import com.braze.support.StringUtils;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class y implements o0 {

    /* renamed from: a, reason: collision with root package name */
    public final Lazy f24803a;

    /* renamed from: b, reason: collision with root package name */
    public final SharedPreferences f24804b;

    public y(Context context, String apiKey) {
        Intrinsics.d(context, "context");
        Intrinsics.d(apiKey, "apiKey");
        this.f24803a = LazyKt.lazy(new He.r(context, 2));
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.braze.device_id" + StringUtils.getCacheFileSuffix(context, null, apiKey), 0);
        Intrinsics.c(sharedPreferences, "getSharedPreferences(...)");
        this.f24804b = sharedPreferences;
    }

    public static final SharedPreferences a(Context context) {
        return context.getSharedPreferences("com.appboy.device", 0);
    }

    public final String a() {
        String string = this.f24804b.getString("device_id", null);
        if (string == null) {
            Object value = this.f24803a.getValue();
            Intrinsics.c(value, "getValue(...)");
            string = ((SharedPreferences) value).getString("device_id", null);
            Object value2 = this.f24803a.getValue();
            Intrinsics.c(value2, "getValue(...)");
            ((SharedPreferences) value2).edit().clear().apply();
        }
        if ((this.f24804b.contains("persistent_device_id") ? !Intrinsics.areEqual(this.f24804b.getString("persistent_device_id", null), String.valueOf(722989291)) : false) || string == null) {
            string = UUID.randomUUID().toString();
            Intrinsics.c(string, "toString(...)");
        }
        this.f24804b.edit().putString("persistent_device_id", String.valueOf(722989291)).putString("device_id", string).apply();
        return string;
    }
}
