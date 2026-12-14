package io.sentry.clientreport;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f49055a;

    /* renamed from: b, reason: collision with root package name */
    public final String f49056b;

    public c(String str, String str2) {
        this.f49055a = str;
        this.f49056b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return io.sentry.util.a.g(this.f49055a, cVar.f49055a) && io.sentry.util.a.g(this.f49056b, cVar.f49056b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f49055a, this.f49056b});
    }
}
