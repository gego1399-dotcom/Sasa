package com.google.android.gms.internal.measurement;

import io.sentry.SentryBaseEvent;

/* loaded from: classes.dex */
public abstract class G8 {

    /* renamed from: f, reason: collision with root package name */
    public static final F8 f29705f;

    /* renamed from: h, reason: collision with root package name */
    public static final F8 f29707h;

    /* renamed from: a, reason: collision with root package name */
    public static final P8 f29700a = new P8("cause", Throwable.class, false, false);

    /* renamed from: b, reason: collision with root package name */
    public static final P8 f29701b = new P8("ratelimit_count", Integer.class, false, false);

    /* renamed from: c, reason: collision with root package name */
    public static final P8 f29702c = new P8("sampling_count", Integer.class, false, false);

    /* renamed from: d, reason: collision with root package name */
    public static final P8 f29703d = new P8("ratelimit_period", A8.class, false, false);

    /* renamed from: e, reason: collision with root package name */
    public static final P8 f29704e = new P8("skipped", Integer.class, false, false);

    /* renamed from: g, reason: collision with root package name */
    public static final P8 f29706g = new P8("forced", Boolean.class, false, false);

    /* renamed from: i, reason: collision with root package name */
    public static final P8 f29708i = new P8("stack_size", W8.class, false, false);

    static {
        boolean z5 = true;
        f29705f = new F8("group_by", Object.class, z5, z5, 0);
        f29707h = new F8(SentryBaseEvent.JsonKeys.TAGS, C2333w.class, false, z5, 1);
    }
}
