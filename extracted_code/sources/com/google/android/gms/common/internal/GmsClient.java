package com.google.android.gms.common.internal;

import Ib.k;
import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.internal.ConnectionCallbacks;
import com.google.android.gms.common.api.internal.OnConnectionFailedListener;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public abstract class GmsClient<T extends IInterface> extends BaseGmsClient<T> implements Api.Client {

    /* renamed from: J, reason: collision with root package name */
    public static volatile k f29045J;

    /* renamed from: G, reason: collision with root package name */
    public final ClientSettings f29046G;

    /* renamed from: H, reason: collision with root package name */
    public final Set f29047H;

    /* renamed from: I, reason: collision with root package name */
    public final Account f29048I;

    public GmsClient(Context context, Handler handler, int i10, ClientSettings clientSettings) {
        super(context, handler, GmsClientSupervisor.getInstance(context), GoogleApiAvailability.getInstance(), i10, null, null);
        this.f29046G = (ClientSettings) Preconditions.checkNotNull(clientSettings);
        this.f29048I = clientSettings.getAccount();
        this.f29047H = g(clientSettings.getAllRequestedScopes());
        f(context);
    }

    public static void f(Context context) {
        if (f29045J == null) {
            synchronized (GmsClient.class) {
                try {
                    if (f29045J == null && GmsClientFlags.isBindServiceOptimizationEnabled(context.getPackageName())) {
                        f29045J = k.a(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final Set g(Set set) {
        Set<Scope> validateScopes = validateScopes(set);
        Iterator<Scope> it = validateScopes.iterator();
        while (it.hasNext()) {
            if (!set.contains(it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        return validateScopes;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final Account getAccount() {
        return this.f29048I;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public Executor getBindServiceExecutor() {
        return f29045J;
    }

    public final ClientSettings getClientSettings() {
        return this.f29046G;
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public Feature[] getRequiredFeatures() {
        return new Feature[0];
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final Set<Scope> getScopes() {
        return this.f29047H;
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public Set<Scope> getScopesForConnectionlessNonSignIn() {
        return requiresSignIn() ? this.f29047H : Collections.EMPTY_SET;
    }

    public Set<Scope> validateScopes(Set<Scope> set) {
        return set;
    }

    public GmsClient(Context context, Looper looper, int i10, ClientSettings clientSettings) {
        this(context, looper, GmsClientSupervisor.getInstance(context), GoogleApiAvailability.getInstance(), i10, clientSettings, null, null);
    }

    @Deprecated
    public GmsClient(Context context, Looper looper, int i10, ClientSettings clientSettings, Fb.e eVar, Fb.f fVar) {
        this(context, looper, i10, clientSettings, (ConnectionCallbacks) eVar, (OnConnectionFailedListener) fVar);
    }

    public GmsClient(Context context, Looper looper, int i10, ClientSettings clientSettings, ConnectionCallbacks connectionCallbacks, OnConnectionFailedListener onConnectionFailedListener) {
        this(context, looper, GmsClientSupervisor.getInstance(context), GoogleApiAvailability.getInstance(), i10, clientSettings, (ConnectionCallbacks) Preconditions.checkNotNull(connectionCallbacks), (OnConnectionFailedListener) Preconditions.checkNotNull(onConnectionFailedListener));
    }

    public GmsClient(Context context, Looper looper, GmsClientSupervisor gmsClientSupervisor, GoogleApiAvailability googleApiAvailability, int i10, ClientSettings clientSettings, ConnectionCallbacks connectionCallbacks, OnConnectionFailedListener onConnectionFailedListener) {
        super(context, looper, gmsClientSupervisor, googleApiAvailability, i10, connectionCallbacks == null ? null : new a(connectionCallbacks), onConnectionFailedListener != null ? new b(onConnectionFailedListener) : null, clientSettings.f29017h);
        this.f29046G = clientSettings;
        this.f29048I = clientSettings.getAccount();
        this.f29047H = g(clientSettings.getAllRequestedScopes());
        f(context);
    }
}
