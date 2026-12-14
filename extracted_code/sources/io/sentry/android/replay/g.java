package io.sentry.android.replay;

import h1.AbstractC3533l;
import io.sentry.SentryReplayEvent;
import java.util.Date;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final ScreenshotRecorderConfig f48828a;

    /* renamed from: b, reason: collision with root package name */
    public final ReplayCache f48829b;

    /* renamed from: c, reason: collision with root package name */
    public final Date f48830c;

    /* renamed from: d, reason: collision with root package name */
    public final int f48831d;

    /* renamed from: e, reason: collision with root package name */
    public final long f48832e;

    /* renamed from: f, reason: collision with root package name */
    public final SentryReplayEvent.ReplayType f48833f;

    /* renamed from: g, reason: collision with root package name */
    public final String f48834g;

    /* renamed from: h, reason: collision with root package name */
    public final List f48835h;

    public g(ScreenshotRecorderConfig screenshotRecorderConfig, ReplayCache replayCache, Date date, int i10, long j10, SentryReplayEvent.ReplayType replayType, String str, List events) {
        Intrinsics.d(events, "events");
        this.f48828a = screenshotRecorderConfig;
        this.f48829b = replayCache;
        this.f48830c = date;
        this.f48831d = i10;
        this.f48832e = j10;
        this.f48833f = replayType;
        this.f48834g = str;
        this.f48835h = events;
    }

    public final ReplayCache a() {
        return this.f48829b;
    }

    public final long b() {
        return this.f48832e;
    }

    public final List c() {
        return this.f48835h;
    }

    public final int d() {
        return this.f48831d;
    }

    public final ScreenshotRecorderConfig e() {
        return this.f48828a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.areEqual(this.f48828a, gVar.f48828a) && Intrinsics.areEqual(this.f48829b, gVar.f48829b) && Intrinsics.areEqual(this.f48830c, gVar.f48830c) && this.f48831d == gVar.f48831d && this.f48832e == gVar.f48832e && this.f48833f == gVar.f48833f && Intrinsics.areEqual(this.f48834g, gVar.f48834g) && Intrinsics.areEqual(this.f48835h, gVar.f48835h);
    }

    public final SentryReplayEvent.ReplayType f() {
        return this.f48833f;
    }

    public final String g() {
        return this.f48834g;
    }

    public final Date h() {
        return this.f48830c;
    }

    public final int hashCode() {
        int hashCode = (this.f48833f.hashCode() + A.B.f(A.B.e(this.f48831d, (this.f48830c.hashCode() + ((this.f48829b.hashCode() + (this.f48828a.hashCode() * 31)) * 31)) * 31, 31), 31, this.f48832e)) * 31;
        String str = this.f48834g;
        return this.f48835h.hashCode() + ((hashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LastSegmentData(recorderConfig=");
        sb2.append(this.f48828a);
        sb2.append(", cache=");
        sb2.append(this.f48829b);
        sb2.append(", timestamp=");
        sb2.append(this.f48830c);
        sb2.append(", id=");
        sb2.append(this.f48831d);
        sb2.append(", duration=");
        sb2.append(this.f48832e);
        sb2.append(", replayType=");
        sb2.append(this.f48833f);
        sb2.append(", screenAtStart=");
        sb2.append(this.f48834g);
        sb2.append(", events=");
        return AbstractC3533l.k(sb2, this.f48835h, ')');
    }
}
