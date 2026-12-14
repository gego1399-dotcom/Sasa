package io.sentry.android.core.anr;

import java.util.Arrays;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f48306a;

    /* renamed from: b, reason: collision with root package name */
    public final float f48307b;

    /* renamed from: c, reason: collision with root package name */
    public final StackTraceElement[] f48308c;

    /* renamed from: d, reason: collision with root package name */
    public final int f48309d;

    /* renamed from: e, reason: collision with root package name */
    public final int f48310e;

    /* renamed from: f, reason: collision with root package name */
    public int f48311f = 1;

    /* renamed from: g, reason: collision with root package name */
    public long f48312g;

    /* renamed from: h, reason: collision with root package name */
    public long f48313h;

    public a(StackTraceElement[] stackTraceElementArr, int i10, int i11, long j10, float f6) {
        this.f48308c = stackTraceElementArr;
        this.f48309d = i10;
        this.f48310e = i11;
        this.f48306a = (i11 - i10) + 1;
        this.f48312g = j10;
        this.f48313h = j10;
        this.f48307b = f6;
    }

    public final StackTraceElement[] a() {
        return (StackTraceElement[]) Arrays.copyOfRange(this.f48308c, this.f48309d, this.f48310e + 1);
    }
}
