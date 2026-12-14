package com.google.android.gms.auth.api.signin;

import Db.b;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.room.I;
import com.google.android.gms.auth.api.Auth;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.h;
import com.google.android.gms.auth.api.signin.internal.i;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.ApiExceptionMapper;
import com.google.android.gms.common.internal.ApiExceptionUtil;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.logging.Logger;
import java.util.Collections;
import java.util.HashSet;
import tc.C4881q;

/* loaded from: classes3.dex */
public abstract class a {
    public static Db.a a(Context context, GoogleSignInOptions googleSignInOptions) {
        return new Db.a(context, Auth.f28585a, (GoogleSignInOptions) Preconditions.checkNotNull(googleSignInOptions), new GoogleApi.Settings.Builder().setMapper(new ApiExceptionMapper()).build());
    }

    public static GoogleSignInAccount b(Context context) {
        GoogleSignInAccount googleSignInAccount;
        i R5 = i.R(context);
        synchronized (R5) {
            googleSignInAccount = (GoogleSignInAccount) R5.f28678c;
        }
        return googleSignInAccount;
    }

    public static C4881q c(Intent intent) {
        b bVar;
        GoogleSignInAccount googleSignInAccount;
        Logger logger = h.f28673a;
        if (intent == null) {
            bVar = new b(null, Status.RESULT_INTERNAL_ERROR);
        } else {
            Status status = (Status) intent.getParcelableExtra("googleSignInStatus");
            GoogleSignInAccount googleSignInAccount2 = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
            if (googleSignInAccount2 == null) {
                if (status == null) {
                    status = Status.RESULT_INTERNAL_ERROR;
                }
                bVar = new b(null, status);
            } else {
                bVar = new b(googleSignInAccount2, Status.RESULT_SUCCESS);
            }
        }
        Status status2 = bVar.f3488a;
        return (!status2.f() || (googleSignInAccount = bVar.f3489b) == null) ? I.X0(ApiExceptionUtil.fromStatus(status2)) : I.Y0(googleSignInAccount);
    }

    public static boolean d(GoogleSignInAccount googleSignInAccount, Scope... scopeArr) {
        HashSet hashSet = new HashSet();
        Collections.addAll(hashSet, scopeArr);
        return new HashSet(googleSignInAccount.f28609i).containsAll(hashSet);
    }

    public static void e(Activity activity, GoogleSignInAccount googleSignInAccount, Scope... scopeArr) {
        Preconditions.checkNotNull(activity, "Please provide a non-null Activity");
        Preconditions.checkNotNull(scopeArr, "Please provide at least one scope");
        GoogleSignInOptions.Builder builder = new GoogleSignInOptions.Builder();
        if (scopeArr.length > 0) {
            builder.d(scopeArr[0], scopeArr);
        }
        String str = googleSignInAccount.f28603c;
        if (!TextUtils.isEmpty(str)) {
            builder.f((String) Preconditions.checkNotNull(str));
        }
        activity.startActivityForResult(new Db.a(activity, Auth.f28585a, builder.a(), new ApiExceptionMapper()).c(), 53295);
    }
}
