package com.braze.storage;

import B5.Y;
import android.content.Context;
import android.content.SharedPreferences;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.support.StringUtils;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class d1 {

    /* renamed from: b, reason: collision with root package name */
    public static final long f25156b = TimeUnit.DAYS.toMillis(7);

    /* renamed from: a, reason: collision with root package name */
    public final SharedPreferences f25157a;

    public d1(Context context, String str, String apiKey) {
        Intrinsics.d(context, "context");
        Intrinsics.d(apiKey, "apiKey");
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.appboy.storage.event_data_validator" + StringUtils.getCacheFileSuffix(context, str, apiKey), 0);
        Intrinsics.c(sharedPreferences, "getSharedPreferences(...)");
        this.f25157a = sharedPreferences;
        a();
    }

    public static final String b(com.braze.models.k kVar) {
        return "Event already seen in cache. Ignoring duplicate: " + kVar;
    }

    public final boolean a(com.braze.models.k event) {
        Intrinsics.d(event, "event");
        if (((com.braze.models.outgoing.event.b) event).f24851a != com.braze.enums.d.f24431h) {
            return true;
        }
        a();
        String eventKey = c1.a(event);
        if (this.f25157a.contains(eventKey)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new H5.g(event, 7), 7, (Object) null);
            return false;
        }
        long nowInMilliseconds = DateTimeUtils.nowInMilliseconds() + f25156b;
        Intrinsics.d(eventKey, "eventKey");
        this.f25157a.edit().putLong(eventKey, nowInMilliseconds).apply();
        return true;
    }

    public final void a() {
        long nowInMilliseconds = DateTimeUtils.nowInMilliseconds();
        for (Map.Entry<String, ?> entry : this.f25157a.getAll().entrySet()) {
            try {
                Object value = entry.getValue();
                Intrinsics.b(value, "null cannot be cast to non-null type kotlin.Long");
                if (nowInMilliseconds >= ((Long) value).longValue()) {
                    String key = entry.getKey();
                    Intrinsics.c(key, "<get-key>(...)");
                    this.f25157a.edit().remove(key).apply();
                }
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new Y(16, entry), 4, (Object) null);
                String key2 = entry.getKey();
                Intrinsics.c(key2, "<get-key>(...)");
                this.f25157a.edit().remove(key2).apply();
            }
        }
    }

    public static final String a(Map.Entry entry) {
        return "Failed to get expiration time. Deleting entry: " + entry;
    }
}
