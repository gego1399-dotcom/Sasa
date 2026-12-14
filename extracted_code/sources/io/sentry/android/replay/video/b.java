package io.sentry.android.replay.video;

import android.media.MediaMuxer;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final long f48957a;

    /* renamed from: b, reason: collision with root package name */
    public final MediaMuxer f48958b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f48959c;

    /* renamed from: d, reason: collision with root package name */
    public int f48960d;

    /* renamed from: e, reason: collision with root package name */
    public int f48961e;

    /* renamed from: f, reason: collision with root package name */
    public long f48962f;

    public b(String str, float f6) {
        this.f48957a = (long) (TimeUnit.SECONDS.toMicros(1L) / f6);
        this.f48958b = new MediaMuxer(str, 0);
    }

    public final void a() {
        boolean z5 = this.f48959c;
        MediaMuxer mediaMuxer = this.f48958b;
        if (z5 && this.f48961e > 0) {
            mediaMuxer.stop();
        }
        mediaMuxer.release();
    }
}
