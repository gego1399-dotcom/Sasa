package Kb;

import ac.AbstractC1142c;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.common.internal.TelemetryLoggingClient;
import com.google.android.gms.tasks.Task;

/* loaded from: classes.dex */
public final class j extends GoogleApi implements TelemetryLoggingClient {
    public static final Api m = new Api("ClientTelemetry.API", new i(), new Api.ClientKey());

    @Override // com.google.android.gms.common.internal.TelemetryLoggingClient
    public final Task log(TelemetryData telemetryData) {
        TaskApiCall.Builder builder = TaskApiCall.builder();
        builder.setFeatures(AbstractC1142c.f19906a);
        builder.setAutoResolveMissingFeatures(false);
        builder.run(new C3.c(telemetryData));
        return doBestEffortWrite(builder.build());
    }
}
