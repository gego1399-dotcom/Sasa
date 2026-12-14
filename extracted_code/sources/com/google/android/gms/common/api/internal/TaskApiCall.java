package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.AnyClient;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.BiConsumer;
import tc.C4874j;

/* loaded from: classes.dex */
public abstract class TaskApiCall<A extends Api.AnyClient, ResultT> {

    /* renamed from: a, reason: collision with root package name */
    public final Feature[] f28868a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f28869b;

    /* renamed from: c, reason: collision with root package name */
    public final int f28870c;

    public static class Builder<A extends Api.AnyClient, ResultT> {

        /* renamed from: a, reason: collision with root package name */
        public RemoteCall f28871a;

        /* renamed from: d, reason: collision with root package name */
        public Feature[] f28874d;

        /* renamed from: b, reason: collision with root package name */
        public boolean f28872b = false;

        /* renamed from: c, reason: collision with root package name */
        public boolean f28873c = false;

        /* renamed from: e, reason: collision with root package name */
        public int f28875e = 0;

        private Builder() {
        }

        public TaskApiCall<A, ResultT> build() {
            boolean z5 = true;
            Preconditions.checkArgument(this.f28871a != null, "execute parameter required");
            if (!this.f28873c) {
                Feature[] featureArr = this.f28874d;
                if (featureArr != null && (featureArr.length) != 0) {
                    for (Feature feature : featureArr) {
                        if (feature.getIsFullyRolledOut()) {
                        }
                    }
                    this.f28872b = z5;
                }
                z5 = false;
                this.f28872b = z5;
            }
            return new B(this, this.f28874d, this.f28872b, this.f28875e);
        }

        @Deprecated
        public Builder<A, ResultT> execute(BiConsumer<A, C4874j> biConsumer) {
            this.f28871a = new W2.o(26, biConsumer);
            return this;
        }

        public Builder<A, ResultT> run(RemoteCall<A, C4874j> remoteCall) {
            this.f28871a = remoteCall;
            return this;
        }

        public Builder<A, ResultT> setAutoResolveMissingFeatures(boolean z5) {
            this.f28873c = true;
            this.f28872b = z5;
            return this;
        }

        public Builder<A, ResultT> setFeatures(Feature... featureArr) {
            this.f28874d = featureArr;
            return this;
        }

        public Builder<A, ResultT> setMethodKey(int i10) {
            this.f28875e = i10;
            return this;
        }
    }

    @Deprecated
    public TaskApiCall() {
        this.f28868a = null;
        this.f28869b = false;
        this.f28870c = 0;
    }

    public static <A extends Api.AnyClient, ResultT> Builder<A, ResultT> builder() {
        Builder<A, ResultT> builder = new Builder<>();
        builder.f28872b = false;
        builder.f28873c = false;
        builder.f28875e = 0;
        return builder;
    }

    public abstract void doExecute(A a2, C4874j c4874j) throws RemoteException;

    public boolean shouldAutoResolveMissingFeatures() {
        return this.f28869b;
    }

    public TaskApiCall(Feature[] featureArr, boolean z5, int i10) {
        this.f28868a = featureArr;
        boolean z6 = false;
        if (featureArr != null && z5) {
            z6 = true;
        }
        this.f28869b = z6;
        this.f28870c = i10;
    }
}
