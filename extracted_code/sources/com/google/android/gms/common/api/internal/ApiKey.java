package com.google.android.gms.common.api.internal;

import Fb.b;
import android.os.UserHandle;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.Objects;

/* loaded from: classes.dex */
public final class ApiKey<O extends Fb.b> {

    /* renamed from: a, reason: collision with root package name */
    public final int f28760a;

    /* renamed from: b, reason: collision with root package name */
    public final Api f28761b;

    /* renamed from: c, reason: collision with root package name */
    public final Fb.b f28762c;

    /* renamed from: d, reason: collision with root package name */
    public final String f28763d;

    /* renamed from: e, reason: collision with root package name */
    public final UserHandle f28764e;

    public ApiKey(Api api, Fb.b bVar, String str, UserHandle userHandle) {
        this.f28761b = api;
        this.f28762c = bVar;
        this.f28763d = str;
        this.f28764e = userHandle;
        this.f28760a = Objects.hashCode(api, bVar, str, userHandle);
    }

    public static <O extends Fb.b> ApiKey<O> getSharedApiKey(Api<O> api, O o3, String str) {
        return getSharedApiKey(api, o3, str, null);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ApiKey)) {
            return false;
        }
        ApiKey apiKey = (ApiKey) obj;
        return Objects.equal(this.f28761b, apiKey.f28761b) && Objects.equal(this.f28762c, apiKey.f28762c) && Objects.equal(this.f28763d, apiKey.f28763d) && Objects.equal(this.f28764e, apiKey.f28764e);
    }

    public final int hashCode() {
        return this.f28760a;
    }

    public static <O extends Fb.b> ApiKey<O> getSharedApiKey(Api<O> api, O o3, String str, UserHandle userHandle) {
        return new ApiKey<>(api, o3, str, userHandle);
    }
}
