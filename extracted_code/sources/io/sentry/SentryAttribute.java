package io.sentry;

/* loaded from: classes4.dex */
public final class SentryAttribute {

    /* renamed from: a, reason: collision with root package name */
    public final String f47935a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f47936b;

    public SentryAttribute(Object obj, String str) {
        this.f47935a = str;
        this.f47936b = obj;
    }

    public static SentryAttribute b(Object obj, String str) {
        return new SentryAttribute(obj, str);
    }

    public final String a() {
        return this.f47935a;
    }
}
