package com.google.android.gms.location;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.internal.identity.C2095a;
import com.google.android.gms.internal.identity.C2098d;

/* loaded from: classes3.dex */
public class ActivityRecognition {

    @Deprecated
    public static final Api<Fb.a> API = C2098d.m;

    @Deprecated
    public static final a ActivityRecognitionApi = new C2095a();

    private ActivityRecognition() {
    }

    public static ActivityRecognitionClient getClient(Activity activity) {
        return new C2098d(activity, C2098d.m, Fb.b.f5103U, GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    public static ActivityRecognitionClient getClient(Context context) {
        return new C2098d(context, C2098d.m, Fb.b.f5103U, GoogleApi.Settings.DEFAULT_SETTINGS);
    }
}
