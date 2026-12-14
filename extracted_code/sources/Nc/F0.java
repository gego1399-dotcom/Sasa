package nc;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class F0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f52302a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f52303b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f52304c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f52305d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f52306e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f52307f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f52308g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f52309h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ O0 f52310i;

    public F0(O0 o02, String str, String str2, long j10, long j11, Bundle bundle, boolean z5, boolean z6, boolean z10) {
        this.f52302a = str;
        this.f52303b = str2;
        this.f52304c = j10;
        this.f52305d = j11;
        this.f52306e = bundle;
        this.f52307f = z5;
        this.f52308g = z6;
        this.f52309h = z10;
        this.f52310i = o02;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f52310i.K(this.f52302a, this.f52303b, this.f52304c, this.f52305d, this.f52306e, this.f52307f, this.f52308g, this.f52309h);
    }
}
