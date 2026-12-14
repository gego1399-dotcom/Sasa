package com.google.android.gms.auth.api;

import Fb.b;
import android.os.Bundle;
import com.google.android.gms.common.internal.Objects;

/* loaded from: classes3.dex */
public final class AuthProxyOptions implements b {

    /* renamed from: b, reason: collision with root package name */
    public static final AuthProxyOptions f28586b = new AuthProxyOptions(new Bundle());

    /* renamed from: a, reason: collision with root package name */
    public final Bundle f28587a;

    public /* synthetic */ AuthProxyOptions(Bundle bundle) {
        this.f28587a = bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AuthProxyOptions) {
            return Objects.checkBundlesEquality(this.f28587a, ((AuthProxyOptions) obj).f28587a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f28587a);
    }
}
