package com.google.android.gms.internal.identity;

import V2.r;
import Ve.a;
import android.app.PendingIntent;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.location.ActivityRecognitionClient;
import com.google.android.gms.location.ActivityTransitionRequest;
import com.google.android.gms.location.SleepSegmentRequest;
import com.google.android.gms.location.n;
import com.google.android.gms.location.zzb;
import com.google.android.gms.tasks.Task;

/* renamed from: com.google.android.gms.internal.location.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2098d extends GoogleApi implements ActivityRecognitionClient {
    public static final Api m = new Api("ActivityRecognition.API", new C2096b(), new Api.ClientKey());

    @Override // com.google.android.gms.location.ActivityRecognitionClient
    public final Task removeActivityTransitionUpdates(PendingIntent pendingIntent) {
        return doWrite(TaskApiCall.builder().run(new C2099e(1, pendingIntent)).setMethodKey(2406).build());
    }

    @Override // com.google.android.gms.location.ActivityRecognitionClient
    public final Task removeActivityUpdates(PendingIntent pendingIntent) {
        return doWrite(TaskApiCall.builder().run(new C2099e(0, pendingIntent)).setMethodKey(2402).build());
    }

    @Override // com.google.android.gms.location.ActivityRecognitionClient
    public final Task removeSleepSegmentUpdates(PendingIntent pendingIntent) {
        return doWrite(TaskApiCall.builder().run(new C2099e(2, pendingIntent)).setMethodKey(2411).build());
    }

    @Override // com.google.android.gms.location.ActivityRecognitionClient
    public final Task requestActivityTransitionUpdates(ActivityTransitionRequest activityTransitionRequest, PendingIntent pendingIntent) {
        activityTransitionRequest.zza(getContextAttributionTag());
        return doWrite(TaskApiCall.builder().run(new a(19, activityTransitionRequest, pendingIntent, false)).setMethodKey(2405).build());
    }

    @Override // com.google.android.gms.location.ActivityRecognitionClient
    public final Task requestActivityUpdates(long j10, PendingIntent pendingIntent) {
        Preconditions.checkArgument(j10 >= 0, "intervalMillis can't be negative.");
        Preconditions.checkState(j10 != Long.MIN_VALUE, "Must set intervalMillis.");
        zzb zzbVar = new zzb(j10, true, null, null, null, false, null, 0L, null);
        zzbVar.f30672i = getContextAttributionTag();
        return doWrite(TaskApiCall.builder().run(new a(20, zzbVar, pendingIntent, false)).setMethodKey(2401).build());
    }

    @Override // com.google.android.gms.location.ActivityRecognitionClient
    public final Task requestSleepSegmentUpdates(PendingIntent pendingIntent, SleepSegmentRequest sleepSegmentRequest) {
        Preconditions.checkNotNull(pendingIntent, "PendingIntent must be specified.");
        return doRead(TaskApiCall.builder().run(new r(this, pendingIntent, sleepSegmentRequest, 17)).setFeatures(n.f30643a).setMethodKey(2410).build());
    }
}
