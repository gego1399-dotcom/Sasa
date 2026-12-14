package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.AnyClient;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.internal.Preconditions;
import tc.C4874j;

/* loaded from: classes3.dex */
public class RegistrationMethods<A extends Api.AnyClient, L> {

    /* renamed from: a, reason: collision with root package name */
    public final z f28859a;

    /* renamed from: b, reason: collision with root package name */
    public final Runnable f28860b;
    public final RegisterListenerMethod<A, L> register;

    public static class Builder<A extends Api.AnyClient, L> {

        /* renamed from: a, reason: collision with root package name */
        public RemoteCall f28861a;

        /* renamed from: b, reason: collision with root package name */
        public RemoteCall f28862b;

        /* renamed from: d, reason: collision with root package name */
        public ListenerHolder f28864d;

        /* renamed from: e, reason: collision with root package name */
        public Feature[] f28865e;

        /* renamed from: g, reason: collision with root package name */
        public int f28867g;

        /* renamed from: c, reason: collision with root package name */
        public Runnable f28863c = Dl.a.f3579b;

        /* renamed from: f, reason: collision with root package name */
        public boolean f28866f = true;

        private Builder() {
        }

        public RegistrationMethods<A, L> build() {
            Preconditions.checkArgument(this.f28861a != null, "Must set register function");
            Preconditions.checkArgument(this.f28862b != null, "Must set unregister function");
            Preconditions.checkArgument(this.f28864d != null, "Must set holder");
            return new RegistrationMethods<>(new y(this, this.f28864d, this.f28865e, this.f28866f, this.f28867g), new z(this, (ListenerHolder.ListenerKey) Preconditions.checkNotNull(this.f28864d.getListenerKey(), "Key must not be null")), this.f28863c);
        }

        public Builder<A, L> onConnectionSuspended(Runnable runnable) {
            this.f28863c = runnable;
            return this;
        }

        public Builder<A, L> register(RemoteCall<A, C4874j> remoteCall) {
            this.f28861a = remoteCall;
            return this;
        }

        public Builder<A, L> setAutoResolveMissingFeatures(boolean z5) {
            this.f28866f = z5;
            return this;
        }

        public Builder<A, L> setFeatures(Feature... featureArr) {
            this.f28865e = featureArr;
            return this;
        }

        public Builder<A, L> setMethodKey(int i10) {
            this.f28867g = i10;
            return this;
        }

        public Builder<A, L> unregister(RemoteCall<A, C4874j> remoteCall) {
            this.f28862b = remoteCall;
            return this;
        }

        public Builder<A, L> withHolder(ListenerHolder<L> listenerHolder) {
            this.f28864d = listenerHolder;
            return this;
        }
    }

    public /* synthetic */ RegistrationMethods(y yVar, z zVar, Runnable runnable) {
        this.register = yVar;
        this.f28859a = zVar;
        this.f28860b = runnable;
    }

    public static <A extends Api.AnyClient, L> Builder<A, L> builder() {
        Builder<A, L> builder = new Builder<>();
        builder.f28863c = Dl.a.f3579b;
        builder.f28866f = true;
        return builder;
    }
}
