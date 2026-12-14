package Ke;

import android.content.Context;
import android.os.Bundle;
import bl.C1543a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class a implements r {

    /* renamed from: a, reason: collision with root package name */
    public final Bundle f9135a;

    public a(Context appContext) {
        Intrinsics.d(appContext, "appContext");
        Bundle bundle = appContext.getPackageManager().getApplicationInfo(appContext.getPackageName(), 128).metaData;
        this.f9135a = bundle == null ? Bundle.EMPTY : bundle;
    }

    @Override // Ke.r
    public final Boolean a() {
        Bundle bundle = this.f9135a;
        if (bundle.containsKey("firebase_sessions_enabled")) {
            return Boolean.valueOf(bundle.getBoolean("firebase_sessions_enabled"));
        }
        return null;
    }

    @Override // Ke.r
    public final C1543a b() {
        Bundle bundle = this.f9135a;
        if (bundle.containsKey("firebase_sessions_sessions_restart_timeout")) {
            return new C1543a(za.f.A0(bundle.getInt("firebase_sessions_sessions_restart_timeout"), bl.c.f23222e));
        }
        return null;
    }

    @Override // Ke.r
    public final Double c() {
        Bundle bundle = this.f9135a;
        if (bundle.containsKey("firebase_sessions_sampling_rate")) {
            return Double.valueOf(bundle.getDouble("firebase_sessions_sampling_rate"));
        }
        return null;
    }

    @Override // Ke.r
    public final Object d(Continuation continuation) {
        return Unit.INSTANCE;
    }
}
