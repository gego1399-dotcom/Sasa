package com.google.android.gms.common;

import E1.C0279t;
import E1.C0280u;
import Rh.C;
import ac.AbstractC1143d;
import ac.HandlerC1144e;
import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import android.widget.ProgressBar;
import androidx.fragment.app.N;
import androidx.room.I;
import ci.y0;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.common.api.internal.AbstractC2045q;
import com.google.android.gms.common.api.internal.GoogleApiManager;
import com.google.android.gms.common.api.internal.LifecycleFragment;
import com.google.android.gms.common.api.internal.r;
import com.google.android.gms.common.api.internal.s;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.zab;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.wrappers.InstantApps;
import com.google.android.gms.tasks.Task;
import com.huawei.hms.push.constant.RemoteMessageConst;
import i.AbstractC3615b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.Executor;
import tc.AbstractC4875k;

/* loaded from: classes.dex */
public class GoogleApiAvailability extends GoogleApiAvailabilityLight {
    public static final String GOOGLE_PLAY_SERVICES_PACKAGE = "com.google.android.gms";
    private String zac;
    private Ib.e zad;
    private static final Object zaa = new Object();
    private static final GoogleApiAvailability zab = new GoogleApiAvailability();
    public static final int GOOGLE_PLAY_SERVICES_VERSION_CODE = GoogleApiAvailabilityLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;

    public static GoogleApiAvailability getInstance() {
        return zab;
    }

    public Task checkApiAvailability(GoogleApi<?> googleApi, GoogleApi<?>... googleApiArr) {
        return checkApiAvailability(AbstractC4875k.f55148a, googleApi, googleApiArr);
    }

    @Override // com.google.android.gms.common.GoogleApiAvailabilityLight
    public int getClientVersion(Context context) {
        return super.getClientVersion(context);
    }

    public Dialog getErrorDialog(Activity activity, int i10, int i11) {
        return getErrorDialog(activity, i10, i11, (DialogInterface.OnCancelListener) null);
    }

    @Override // com.google.android.gms.common.GoogleApiAvailabilityLight
    public Intent getErrorResolutionIntent(Context context, int i10, String str) {
        return super.getErrorResolutionIntent(context, i10, str);
    }

    public PendingIntent getErrorResolutionPendingIntent(Context context, ConnectionResult connectionResult) {
        PendingIntent pendingIntent;
        int i10 = connectionResult.f28685b;
        return (i10 == 0 || (pendingIntent = connectionResult.f28686c) == null) ? getErrorResolutionPendingIntent(context, i10, 0) : pendingIntent;
    }

    @Override // com.google.android.gms.common.GoogleApiAvailabilityLight
    public final String getErrorString(int i10) {
        return super.getErrorString(i10);
    }

    @Override // com.google.android.gms.common.GoogleApiAvailabilityLight
    public int isGooglePlayServicesAvailable(Context context) {
        return super.isGooglePlayServicesAvailable(context);
    }

    @Override // com.google.android.gms.common.GoogleApiAvailabilityLight
    public final boolean isUserResolvableError(int i10) {
        return super.isUserResolvableError(i10);
    }

    public Task makeGooglePlayServicesAvailable(Activity activity) {
        int i10 = GOOGLE_PLAY_SERVICES_VERSION_CODE;
        Preconditions.checkMainThread("makeGooglePlayServicesAvailable must be called from the main thread");
        int isGooglePlayServicesAvailable = isGooglePlayServicesAvailable(activity, i10);
        if (isGooglePlayServicesAvailable == 0) {
            return I.Y0(null);
        }
        s e10 = s.e(activity);
        e10.d(new ConnectionResult(isGooglePlayServicesAvailable, null, null), 0);
        return e10.f();
    }

    public void setDefaultNotificationChannelId(Context context, String str) {
        if (PlatformVersion.isAtLeastO()) {
            Preconditions.checkNotNull(((NotificationManager) Preconditions.checkNotNull(context.getSystemService(RemoteMessageConst.NOTIFICATION))).getNotificationChannel(str));
        }
        synchronized (zaa) {
            this.zac = str;
        }
    }

    public boolean showErrorDialogFragment(Activity activity, int i10, int i11) {
        return showErrorDialogFragment(activity, i10, i11, (DialogInterface.OnCancelListener) null);
    }

    public void showErrorNotification(Context context, int i10) {
        zac(context, new ConnectionResult(i10, getErrorResolutionPendingIntent(context, i10, 0, "n"), null), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Dialog zaa(Context context, int i10, Ib.i iVar, DialogInterface.OnCancelListener onCancelListener, DialogInterface.OnClickListener onClickListener) {
        if (i10 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(context.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(context, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(context);
        }
        builder.setMessage(Ib.f.c(context, i10));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        String e10 = Ib.f.e(context, i10);
        if (e10 != null) {
            if (iVar == null) {
                iVar = onClickListener;
            }
            builder.setPositiveButton(e10, iVar);
        }
        String a2 = Ib.f.a(context, i10);
        if (a2 != null) {
            builder.setTitle(a2);
        }
        Log.w("GoogleApiAvailability", j0.f.f(i10, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public final boolean zab(Activity activity, LifecycleFragment lifecycleFragment, int i10, int i11, DialogInterface.OnCancelListener onCancelListener) {
        Dialog zaa2 = zaa(activity, i10, Ib.i.d(getErrorResolutionIntent(activity, i10, "d"), lifecycleFragment), onCancelListener, null);
        if (zaa2 == null) {
            return false;
        }
        zah(activity, zaa2, GooglePlayServicesUtil.GMS_ERROR_DIALOG, onCancelListener);
        return true;
    }

    public final void zac(Context context, ConnectionResult connectionResult, String str) {
        int i10;
        String str2;
        int i11 = connectionResult.f28685b;
        Log.w("GoogleApiAvailability", C.j(i11, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i11 == 18) {
            zai(context);
            return;
        }
        PendingIntent pendingIntent = connectionResult.f28686c;
        if (pendingIntent == null) {
            if (i11 == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String b7 = Ib.f.b(context, i11);
        String d7 = Ib.f.d(context, i11);
        Resources resources = context.getResources();
        NotificationManager notificationManager = (NotificationManager) Preconditions.checkNotNull(context.getSystemService(RemoteMessageConst.NOTIFICATION));
        C0280u c0280u = new C0280u(context);
        c0280u.m();
        c0280u.d(true);
        c0280u.i(b7);
        C0279t c0279t = new C0279t();
        c0279t.a(d7);
        c0280u.q(c0279t);
        boolean isWearable = DeviceProperties.isWearable(context);
        int i12 = R.drawable.stat_sys_warning;
        if (isWearable) {
            int i13 = context.getApplicationInfo().icon;
            if (i13 != 0) {
                i12 = i13;
            }
            c0280u.p(i12);
            c0280u.o(2);
            if (DeviceProperties.isWearableWithoutPlayStore(context)) {
                c0280u.a(resources.getString(com.talabat.R.string.common_open_on_phone), pendingIntent);
            } else {
                c0280u.g(pendingIntent);
            }
        } else {
            c0280u.p(R.drawable.stat_sys_warning);
            c0280u.r(resources.getString(com.talabat.R.string.common_google_play_services_notification_ticker));
            c0280u.s(System.currentTimeMillis());
            c0280u.g(pendingIntent);
            c0280u.h(d7);
        }
        if (PlatformVersion.isAtLeastO()) {
            Preconditions.checkState(PlatformVersion.isAtLeastO());
            synchronized (zaa) {
                str2 = this.zac;
            }
            if (str2 == null) {
                str2 = "com.google.android.gms.availability";
                NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
                String string = context.getResources().getString(com.talabat.R.string.common_google_play_services_notification_channel_name);
                if (notificationChannel == null) {
                    notificationManager.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", string, 4));
                } else if (!string.contentEquals(notificationChannel.getName())) {
                    notificationChannel.setName(string);
                    notificationManager.createNotificationChannel(notificationChannel);
                }
            }
            c0280u.e(str2);
        }
        Notification b8 = c0280u.b();
        if (i11 == 1 || i11 == 2 || i11 == 3) {
            GooglePlayServicesUtilLight.sCanceledAvailabilityNotification.set(false);
            i10 = 10436;
        } else {
            i10 = 39789;
        }
        notificationManager.notify(i10, b8);
        zae(context, connectionResult, false);
    }

    public final boolean zad(Context context, ConnectionResult connectionResult, int i10) {
        PendingIntent errorResolutionPendingIntent;
        if (InstantApps.isInstantApp(context) || (errorResolutionPendingIntent = getErrorResolutionPendingIntent(context, connectionResult)) == null) {
            return false;
        }
        zac(context, new ConnectionResult(connectionResult.f28685b, AbstractC1143d.a(AbstractC1143d.f19909a | 134217728, context, GoogleApiActivity.a(context, errorResolutionPendingIntent, i10, true)), connectionResult.f28687d, connectionResult.getClientMethodKey()), null);
        return true;
    }

    public final void zae(Context context, ConnectionResult connectionResult, boolean z5) {
        Integer clientMethodKey = connectionResult.getClientMethodKey();
        int intValue = clientMethodKey == null ? -1 : clientMethodKey.intValue();
        zab zabVar = new zab(intValue, connectionResult.f28685b, System.currentTimeMillis(), context.getPackageName(), z5);
        if (this.zad == null) {
            this.zad = new Kb.h(context);
        }
        ((Kb.h) this.zad).c(zabVar);
    }

    public final Dialog zaf(Activity activity, DialogInterface.OnCancelListener onCancelListener) {
        ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleLarge);
        progressBar.setIndeterminate(true);
        progressBar.setVisibility(0);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setView(progressBar);
        builder.setMessage(Ib.f.c(activity, 18));
        builder.setPositiveButton("", (DialogInterface.OnClickListener) null);
        AlertDialog create = builder.create();
        zah(activity, create, "GooglePlayServicesUpdatingDialog", onCancelListener);
        return create;
    }

    public final r zag(Context context, AbstractC2045q abstractC2045q) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme("package");
        r rVar = new r(abstractC2045q);
        F1.b.j(context, rVar, intentFilter, 2);
        rVar.a(context);
        if (isUninstalledAppPossiblyUpdating(context, "com.google.android.gms")) {
            return rVar;
        }
        abstractC2045q.a();
        rVar.b();
        return null;
    }

    public final void zah(Activity activity, Dialog dialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof N) {
                e.f0(dialog, onCancelListener).show(((N) activity).getSupportFragmentManager(), str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        a.a(dialog, onCancelListener).show(activity.getFragmentManager(), str);
    }

    public final void zai(Context context) {
        new h(this, context).sendEmptyMessageDelayed(1, 120000L);
    }

    public final boolean zaj(int i10) {
        if (i10 == 9) {
            return true;
        }
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return true;
            default:
                switch (i10) {
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                        return true;
                    default:
                        return false;
                }
        }
    }

    public Task checkApiAvailability(HasApiKey<?> hasApiKey, HasApiKey<?>... hasApiKeyArr) {
        return checkApiAvailability(AbstractC4875k.f55148a, hasApiKey, hasApiKeyArr);
    }

    public Dialog getErrorDialog(Activity activity, int i10, int i11, DialogInterface.OnCancelListener onCancelListener) {
        return zaa(activity, i10, Ib.i.b(activity, getErrorResolutionIntent(activity, i10, "d"), i11), onCancelListener, null);
    }

    @Override // com.google.android.gms.common.GoogleApiAvailabilityLight
    public int isGooglePlayServicesAvailable(Context context, int i10) {
        return super.isGooglePlayServicesAvailable(context, i10);
    }

    public boolean showErrorDialogFragment(Activity activity, int i10, int i11, DialogInterface.OnCancelListener onCancelListener) {
        Dialog errorDialog = getErrorDialog(activity, i10, i11, onCancelListener);
        if (errorDialog == null) {
            return false;
        }
        zah(activity, errorDialog, GooglePlayServicesUtil.GMS_ERROR_DIALOG, onCancelListener);
        return true;
    }

    public Task checkApiAvailability(Executor executor, HasApiKey<?> hasApiKey, HasApiKey<?>... hasApiKeyArr) {
        GoogleApiManager googleApiManager;
        Preconditions.checkNotNull(hasApiKey, "Requested API must not be null.");
        for (HasApiKey<?> hasApiKey2 : hasApiKeyArr) {
            Preconditions.checkNotNull(hasApiKey2, "Requested API must not be null.");
        }
        ArrayList arrayList = new ArrayList(hasApiKeyArr.length + 1);
        arrayList.add(hasApiKey);
        arrayList.addAll(Arrays.asList(hasApiKeyArr));
        synchronized (GoogleApiManager.f28793r) {
            Preconditions.checkNotNull(GoogleApiManager.f28794s, "Must guarantee manager is non-null before using getInstance");
            googleApiManager = GoogleApiManager.f28794s;
        }
        googleApiManager.getClass();
        com.google.android.gms.common.api.internal.I i10 = new com.google.android.gms.common.api.internal.I(arrayList);
        HandlerC1144e handlerC1144e = googleApiManager.n;
        handlerC1144e.sendMessage(handlerC1144e.obtainMessage(2, i10));
        return i10.b().n(executor, y0.f24082b);
    }

    public Dialog getErrorDialog(androidx.fragment.app.I i10, int i11, int i12) {
        return getErrorDialog(i10, i11, i12, (DialogInterface.OnCancelListener) null);
    }

    @Override // com.google.android.gms.common.GoogleApiAvailabilityLight
    public PendingIntent getErrorResolutionPendingIntent(Context context, int i10, int i11) {
        return super.getErrorResolutionPendingIntent(context, i10, i11);
    }

    public boolean showErrorDialogFragment(Activity activity, int i10, AbstractC3615b abstractC3615b, DialogInterface.OnCancelListener onCancelListener) {
        Dialog zaa2 = zaa(activity, i10, null, onCancelListener, new g(this, activity, i10, abstractC3615b));
        if (zaa2 == null) {
            return false;
        }
        zah(activity, zaa2, GooglePlayServicesUtil.GMS_ERROR_DIALOG, onCancelListener);
        return true;
    }

    public Dialog getErrorDialog(androidx.fragment.app.I i10, int i11, int i12, DialogInterface.OnCancelListener onCancelListener) {
        return zaa(i10.requireContext(), i11, Ib.i.c(i10, getErrorResolutionIntent(i10.requireContext(), i11, "d"), i12), onCancelListener, null);
    }

    public void showErrorNotification(Context context, ConnectionResult connectionResult) {
        zac(context, new ConnectionResult(connectionResult.f28685b, getErrorResolutionPendingIntent(context, connectionResult), connectionResult.f28687d, connectionResult.getClientMethodKey()), null);
    }
}
