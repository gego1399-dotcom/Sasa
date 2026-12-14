package io.sentry;

import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class Attachment {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f47744a;

    /* renamed from: b, reason: collision with root package name */
    public final io.sentry.protocol.z f47745b;

    /* renamed from: c, reason: collision with root package name */
    public final Callable f47746c;

    /* renamed from: d, reason: collision with root package name */
    public final String f47747d;

    /* renamed from: e, reason: collision with root package name */
    public final String f47748e;

    /* renamed from: f, reason: collision with root package name */
    public final String f47749f;

    public Attachment(byte[] bArr, String str, String str2) {
        this(str, str2, "event.attachment", bArr);
    }

    public Attachment(String str, String str2, String str3, byte[] bArr) {
        this.f47744a = bArr;
        this.f47745b = null;
        this.f47746c = null;
        this.f47747d = str;
        this.f47748e = str2;
        this.f47749f = str3;
    }

    public Attachment(io.sentry.protocol.z zVar) {
        this.f47744a = null;
        this.f47745b = zVar;
        this.f47746c = null;
        this.f47747d = "view-hierarchy.json";
        this.f47748e = "application/json";
        this.f47749f = "event.view_hierarchy";
    }

    public Attachment(Callable callable, String str, String str2) {
        this.f47744a = null;
        this.f47745b = null;
        this.f47746c = callable;
        this.f47747d = str;
        this.f47748e = str2;
        this.f47749f = "event.attachment";
    }
}
