package Yb;

import V2.r;
import android.app.Activity;
import android.content.Intent;
import android.util.Base64;
import com.google.android.gms.auth.api.identity.GetPhoneNumberHintIntentRequest;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import com.google.android.gms.tasks.Task;

/* loaded from: classes3.dex */
public final class d extends GoogleApi {
    public static final Api n = new Api("Auth.Api.Identity.SignIn.API", new b(), new Api.ClientKey());
    public final String m;

    public d(Activity activity, Ab.a aVar) {
        super(activity, (Api<Ab.a>) n, aVar, GoogleApi.Settings.DEFAULT_SETTINGS);
        byte[] bArr = new byte[16];
        g.f18707a.nextBytes(bArr);
        this.m = Base64.encodeToString(bArr, 11);
    }

    public final String c(Intent intent) {
        if (intent == null) {
            throw new Fb.c(Status.RESULT_INTERNAL_ERROR);
        }
        Status status = (Status) SafeParcelableSerializer.deserializeFromIntentExtra(intent, "status", Status.CREATOR);
        if (status == null) {
            throw new Fb.c(Status.RESULT_CANCELED);
        }
        if (!status.f()) {
            throw new Fb.c(status);
        }
        String stringExtra = intent.getStringExtra("phone_number_hint_result");
        if (stringExtra != null) {
            return stringExtra;
        }
        throw new Fb.c(Status.RESULT_INTERNAL_ERROR);
    }

    public final Task d(GetPhoneNumberHintIntentRequest getPhoneNumberHintIntentRequest) {
        Preconditions.checkNotNull(getPhoneNumberHintIntentRequest);
        return doRead(TaskApiCall.builder().setFeatures(f.f18705a).run(new r(5, this, getPhoneNumberHintIntentRequest)).setMethodKey(1653).build());
    }
}
