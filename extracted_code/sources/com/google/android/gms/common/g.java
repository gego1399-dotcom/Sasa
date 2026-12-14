package com.google.android.gms.common;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.IntentSender;
import androidx.activity.result.IntentSenderRequest;
import i.AbstractC3615b;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class g implements DialogInterface.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f28969a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f28970b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC3615b f28971c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GoogleApiAvailability f28972d;

    public g(GoogleApiAvailability googleApiAvailability, Activity activity, int i10, AbstractC3615b abstractC3615b) {
        this.f28969a = activity;
        this.f28970b = i10;
        this.f28971c = abstractC3615b;
        this.f28972d = googleApiAvailability;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        PendingIntent errorResolutionPendingIntent = this.f28972d.getErrorResolutionPendingIntent(this.f28969a, this.f28970b, 0);
        if (errorResolutionPendingIntent == null) {
            return;
        }
        IntentSender intentSender = errorResolutionPendingIntent.getIntentSender();
        Intrinsics.d(intentSender, "intentSender");
        this.f28971c.a(new IntentSenderRequest(intentSender, null, 0, 0));
    }
}
