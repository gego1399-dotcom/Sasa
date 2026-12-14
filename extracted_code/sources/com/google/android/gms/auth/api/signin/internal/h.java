package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.PendingResults;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.GoogleApiManager;
import com.google.android.gms.common.logging.Logger;
import java.util.Iterator;

/* loaded from: classes3.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final Logger f28673a = new Logger("GoogleSignInCommon", new String[0]);

    public static Intent a(Context context, GoogleSignInOptions googleSignInOptions) {
        f28673a.d("getSignInIntent()", new Object[0]);
        SignInConfiguration signInConfiguration = new SignInConfiguration(context.getPackageName(), googleSignInOptions);
        Intent intent = new Intent("com.google.android.gms.auth.GOOGLE_SIGN_IN");
        intent.setPackage(context.getPackageName());
        intent.setClass(context, SignInHubActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("config", signInConfiguration);
        intent.putExtra("config", bundle);
        return intent;
    }

    public static PendingResult b(GoogleApiClient googleApiClient, Context context, boolean z5) {
        f28673a.d("Revoking access", new Object[0]);
        String savedRefreshToken = Storage.getInstance(context).getSavedRefreshToken();
        d(context);
        if (!z5) {
            return googleApiClient.execute(new g(googleApiClient));
        }
        if (savedRefreshToken == null) {
            Logger logger = a.f28655c;
            return PendingResults.immediateFailedResult(new Status(4, null, null, null), null);
        }
        a aVar = new a(savedRefreshToken);
        new Thread(aVar).start();
        return aVar.f28657b;
    }

    public static PendingResult c(GoogleApiClient googleApiClient, Context context, boolean z5) {
        f28673a.d("Signing out", new Object[0]);
        d(context);
        return z5 ? PendingResults.immediatePendingResult(Status.RESULT_SUCCESS, googleApiClient) : googleApiClient.execute(new f(googleApiClient));
    }

    public static void d(Context context) {
        i R5 = i.R(context);
        synchronized (R5) {
            ((Storage) R5.f28677b).clear();
            R5.f28678c = null;
            R5.f28679d = null;
        }
        Iterator<GoogleApiClient> it = GoogleApiClient.getAllClients().iterator();
        while (it.hasNext()) {
            it.next().maybeSignOut();
        }
        GoogleApiManager.reportSignOut();
    }
}
