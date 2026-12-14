package Kb;

import Fi.N;
import ac.AbstractC1142c;
import android.content.Context;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.internal.zab;
import com.google.android.gms.tasks.Task;

/* loaded from: classes3.dex */
public final class h extends GoogleApi implements Ib.e {
    public static final Api m = new Api("ClientNotification.API", new g(), new Api.ClientKey());

    public h(Context context) {
        super(context, (Api<Fb.a>) m, Fb.b.f5103U, GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    public final Task c(zab zabVar) {
        TaskApiCall.Builder builder = TaskApiCall.builder();
        builder.setFeatures(AbstractC1142c.f19907b);
        builder.setAutoResolveMissingFeatures(false);
        builder.run(new N(14, zabVar));
        return doBestEffortWrite(builder.build());
    }
}
