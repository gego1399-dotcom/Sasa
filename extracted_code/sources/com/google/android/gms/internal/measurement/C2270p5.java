package com.google.android.gms.internal.measurement;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.google.android.gms.internal.measurement.p5, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2270p5 extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f30356a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f30357b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ md.Z f30358c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ V2 f30359d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Executor f30360e;

    public C2270p5(AtomicBoolean atomicBoolean, Context context, md.Z z5, V2 v22, Executor executor) {
        this.f30356a = atomicBoolean;
        this.f30357b = context;
        this.f30358c = z5;
        this.f30359d = v22;
        this.f30360e = executor;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (this.f30356a.compareAndSet(false, true)) {
            try {
                this.f30357b.unregisterReceiver(this);
            } catch (IllegalArgumentException e10) {
                Log.w("DirectBootUtils", "Failed to unregister receiver", e10);
            }
            md.Z z5 = this.f30358c;
            V2 v22 = this.f30359d;
            Executor executor = this.f30360e;
            md.c0 c0Var = new md.c0();
            c0Var.f51829i = new md.a0(c0Var, v22);
            executor.execute(c0Var);
            z5.n(c0Var);
        }
    }
}
