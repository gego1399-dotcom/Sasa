package uc;

import android.app.Activity;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.wallet.PaymentsClient;

/* loaded from: classes3.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final Api f55462a = new Api("Wallet.API", new e(), new Api.ClientKey());

    public static PaymentsClient a(Activity activity, C4920c c4920c) {
        return new PaymentsClient(activity, f55462a, c4920c, GoogleApi.Settings.DEFAULT_SETTINGS);
    }
}
