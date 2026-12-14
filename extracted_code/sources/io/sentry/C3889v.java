package io.sentry;

import java.util.Objects;
import java.util.regex.Pattern;

/* renamed from: io.sentry.v, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3889v {

    /* renamed from: a, reason: collision with root package name */
    public final String f49629a;

    /* renamed from: b, reason: collision with root package name */
    public final Pattern f49630b;

    public C3889v(String str) {
        Pattern pattern;
        this.f49629a = str;
        try {
            pattern = Pattern.compile(str);
        } catch (Throwable unused) {
            Sentry.getCurrentScopes().getOptions().getLogger().n(SentryLevel.DEBUG, "Only using filter string for String comparison as it could not be parsed as regex: %s", str);
            pattern = null;
        }
        this.f49630b = pattern;
    }

    public final String a() {
        return this.f49629a;
    }

    public final boolean b(String str) {
        Pattern pattern = this.f49630b;
        if (pattern == null) {
            return false;
        }
        return pattern.matcher(str).matches();
    }

    public final boolean equals(Object obj) {
        if (obj == null || C3889v.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f49629a, ((C3889v) obj).f49629a);
    }

    public final int hashCode() {
        return Objects.hash(this.f49629a);
    }
}
