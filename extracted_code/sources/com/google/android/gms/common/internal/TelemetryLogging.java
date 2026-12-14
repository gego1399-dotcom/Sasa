package com.google.android.gms.common.internal;

import android.content.Context;
import com.google.android.gms.common.api.GoogleApi;

/* loaded from: classes.dex */
public class TelemetryLogging {
    private TelemetryLogging() {
    }

    public static TelemetryLoggingClient getClient(Context context) {
        return getClient(context, TelemetryLoggingOptions.f29083b);
    }

    public static TelemetryLoggingClient getClient(Context context, TelemetryLoggingOptions telemetryLoggingOptions) {
        return new Kb.j(context, Kb.j.m, telemetryLoggingOptions, GoogleApi.Settings.DEFAULT_SETTINGS);
    }
}
