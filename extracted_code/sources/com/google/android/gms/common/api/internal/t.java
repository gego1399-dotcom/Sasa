package com.google.android.gms.common.api.internal;

import ac.HandlerC1144e;
import android.os.SystemClock;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfigManager;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.util.ArrayUtils;
import com.google.android.gms.tasks.Task;
import tc.C4881q;
import tc.InterfaceC4870f;

/* loaded from: classes3.dex */
public final class t implements InterfaceC4870f {

    /* renamed from: a, reason: collision with root package name */
    public final GoogleApiManager f28914a;

    /* renamed from: b, reason: collision with root package name */
    public final int f28915b;

    /* renamed from: c, reason: collision with root package name */
    public final ApiKey f28916c;

    /* renamed from: d, reason: collision with root package name */
    public final long f28917d;

    /* renamed from: e, reason: collision with root package name */
    public final long f28918e;

    public t(GoogleApiManager googleApiManager, int i10, ApiKey apiKey, long j10, long j11) {
        this.f28914a = googleApiManager;
        this.f28915b = i10;
        this.f28916c = apiKey;
        this.f28917d = j10;
        this.f28918e = j11;
    }

    public static t a(GoogleApiManager googleApiManager, int i10, ApiKey apiKey) {
        if (!googleApiManager.f()) {
            return null;
        }
        RootTelemetryConfiguration config = RootTelemetryConfigManager.getInstance().getConfig();
        boolean z5 = true;
        if (config != null) {
            if (!config.getMethodInvocationTelemetryEnabled()) {
                return null;
            }
            boolean methodTimingTelemetryEnabled = config.getMethodTimingTelemetryEnabled();
            C2040l c2040l = (C2040l) googleApiManager.f28805j.get(apiKey);
            if (c2040l != null) {
                Object obj = c2040l.f28890b;
                if (!(obj instanceof BaseGmsClient)) {
                    return null;
                }
                BaseGmsClient baseGmsClient = (BaseGmsClient) obj;
                if (baseGmsClient.hasConnectionInfo() && !baseGmsClient.isConnecting()) {
                    ConnectionTelemetryConfiguration b7 = b(c2040l, baseGmsClient, i10);
                    if (b7 == null) {
                        return null;
                    }
                    c2040l.f28899z++;
                    z5 = b7.getMethodTimingTelemetryEnabled();
                }
            }
            z5 = methodTimingTelemetryEnabled;
        }
        return new t(googleApiManager, i10, apiKey, z5 ? System.currentTimeMillis() : 0L, z5 ? SystemClock.elapsedRealtime() : 0L);
    }

    public static ConnectionTelemetryConfiguration b(C2040l c2040l, BaseGmsClient baseGmsClient, int i10) {
        ConnectionTelemetryConfiguration telemetryConfiguration = baseGmsClient.getTelemetryConfiguration();
        if (telemetryConfiguration == null || !telemetryConfiguration.getMethodInvocationTelemetryEnabled()) {
            return null;
        }
        int[] methodInvocationMethodKeyAllowlist = telemetryConfiguration.getMethodInvocationMethodKeyAllowlist();
        if (methodInvocationMethodKeyAllowlist == null) {
            int[] methodInvocationMethodKeyDisallowlist = telemetryConfiguration.getMethodInvocationMethodKeyDisallowlist();
            if (methodInvocationMethodKeyDisallowlist != null && ArrayUtils.contains(methodInvocationMethodKeyDisallowlist, i10)) {
                return null;
            }
        } else if (!ArrayUtils.contains(methodInvocationMethodKeyAllowlist, i10)) {
            return null;
        }
        if (c2040l.f28899z < telemetryConfiguration.getMaxMethodInvocationsLogged()) {
            return telemetryConfiguration;
        }
        return null;
    }

    @Override // tc.InterfaceC4870f
    public final void onComplete(Task task) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        long j10;
        long j11;
        int i16;
        GoogleApiManager googleApiManager = this.f28914a;
        if (googleApiManager.f()) {
            RootTelemetryConfiguration config = RootTelemetryConfigManager.getInstance().getConfig();
            if (config == null || config.getMethodInvocationTelemetryEnabled()) {
                C2040l c2040l = (C2040l) googleApiManager.f28805j.get(this.f28916c);
                if (c2040l != null) {
                    Object obj = c2040l.f28890b;
                    if (obj instanceof BaseGmsClient) {
                        BaseGmsClient baseGmsClient = (BaseGmsClient) obj;
                        long j12 = this.f28917d;
                        boolean z5 = j12 > 0;
                        int gCoreServiceId = baseGmsClient.getGCoreServiceId();
                        if (config != null) {
                            z5 &= config.getMethodTimingTelemetryEnabled();
                            int batchPeriodMillis = config.getBatchPeriodMillis();
                            int maxMethodInvocationsInBatch = config.getMaxMethodInvocationsInBatch();
                            i10 = config.getVersion();
                            if (baseGmsClient.hasConnectionInfo() && !baseGmsClient.isConnecting()) {
                                ConnectionTelemetryConfiguration b7 = b(c2040l, baseGmsClient, this.f28915b);
                                if (b7 == null) {
                                    return;
                                }
                                boolean z6 = b7.getMethodTimingTelemetryEnabled() && j12 > 0;
                                maxMethodInvocationsInBatch = b7.getMaxMethodInvocationsLogged();
                                z5 = z6;
                            }
                            i12 = batchPeriodMillis;
                            i11 = maxMethodInvocationsInBatch;
                        } else {
                            i10 = 0;
                            i11 = 100;
                            i12 = 5000;
                        }
                        if (task.m()) {
                            i15 = 0;
                            i14 = 0;
                        } else if (((C4881q) task).f55170d) {
                            i14 = -1;
                            i15 = 100;
                        } else {
                            Exception i17 = task.i();
                            if (i17 instanceof Fb.c) {
                                Status status = ((Fb.c) i17).f5104a;
                                i13 = status.f28743a;
                                ConnectionResult connectionResult = status.f28746d;
                                if (connectionResult != null) {
                                    i14 = connectionResult.f28685b;
                                    i15 = i13;
                                }
                            } else {
                                i13 = 101;
                            }
                            i14 = -1;
                            i15 = i13;
                        }
                        if (z5) {
                            long j13 = this.f28918e;
                            long currentTimeMillis = System.currentTimeMillis();
                            j10 = j12;
                            i16 = (int) (SystemClock.elapsedRealtime() - j13);
                            j11 = currentTimeMillis;
                        } else {
                            j10 = 0;
                            j11 = 0;
                            i16 = -1;
                        }
                        u uVar = new u(new MethodInvocation(this.f28915b, i15, i14, j10, j11, null, null, gCoreServiceId, i16), i10, i12, i11);
                        HandlerC1144e handlerC1144e = googleApiManager.n;
                        handlerC1144e.sendMessage(handlerC1144e.obtainMessage(18, uVar));
                    }
                }
            }
        }
    }
}
