package com.google.android.gms.net;

import android.content.Context;
import com.google.android.gms.common.internal.TelemetryLogging;
import com.google.android.gms.common.internal.TelemetryLoggingClient;
import com.google.android.gms.common.internal.TelemetryLoggingOptions;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: c, reason: collision with root package name */
    public static volatile b f30879c;

    /* renamed from: d, reason: collision with root package name */
    public static final Object f30880d = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final TelemetryLoggingClient f30881a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicLong f30882b = new AtomicLong(-1);

    public b(Context context) {
        TelemetryLoggingClient client = TelemetryLogging.getClient(context, TelemetryLoggingOptions.builder().setApi("module:cronet_dynamite").build());
        Objects.requireNonNull(client);
        this.f30881a = client;
    }
}
