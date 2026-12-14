package io.sentry.android.core;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class E0 {

    /* renamed from: a, reason: collision with root package name */
    public final Integer f48143a;

    /* renamed from: b, reason: collision with root package name */
    public final Boolean f48144b;

    public E0(Integer num, Boolean bool) {
        this.f48143a = num;
        this.f48144b = bool;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof E0)) {
            return false;
        }
        E0 e02 = (E0) obj;
        return io.sentry.util.a.g(this.f48143a, e02.f48143a) && io.sentry.util.a.g(this.f48144b, e02.f48144b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f48143a, this.f48144b});
    }
}
