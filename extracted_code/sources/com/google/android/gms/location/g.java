package com.google.android.gms.location;

import a.AbstractC1046a;
import android.os.WorkSource;
import com.google.android.gms.common.internal.Preconditions;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final int f30628a;

    /* renamed from: b, reason: collision with root package name */
    public final long f30629b;

    /* renamed from: c, reason: collision with root package name */
    public long f30630c = -1;

    /* renamed from: d, reason: collision with root package name */
    public long f30631d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f30632e = Long.MAX_VALUE;

    /* renamed from: f, reason: collision with root package name */
    public int f30633f = Integer.MAX_VALUE;

    /* renamed from: g, reason: collision with root package name */
    public float f30634g = BitmapDescriptorFactory.HUE_RED;

    /* renamed from: h, reason: collision with root package name */
    public boolean f30635h = true;

    /* renamed from: i, reason: collision with root package name */
    public long f30636i = -1;

    /* renamed from: j, reason: collision with root package name */
    public int f30637j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f30638k = 0;

    /* renamed from: l, reason: collision with root package name */
    public boolean f30639l = false;
    public WorkSource m = null;

    public g(int i10, long j10) {
        this.f30628a = 102;
        Preconditions.checkArgument(j10 >= 0, "intervalMillis must be greater than or equal to 0");
        this.f30629b = j10;
        AbstractC1046a.W(i10);
        this.f30628a = i10;
    }

    public final LocationRequest a() {
        long j10 = this.f30630c;
        int i10 = this.f30628a;
        long j11 = this.f30629b;
        if (j10 == -1) {
            j10 = j11;
        } else if (i10 != 105) {
            j10 = Math.min(j10, j11);
        }
        long max = Math.max(this.f30631d, this.f30629b);
        long j12 = j10;
        long j13 = this.f30632e;
        int i11 = this.f30633f;
        float f6 = this.f30634g;
        boolean z5 = this.f30635h;
        long j14 = this.f30636i;
        if (j14 == -1) {
            j14 = this.f30629b;
        }
        return new LocationRequest(i10, j11, j12, max, Long.MAX_VALUE, j13, i11, f6, z5, j14, this.f30637j, this.f30638k, this.f30639l, new WorkSource(this.m), null);
    }

    public final void b(long j10) {
        Preconditions.checkArgument(j10 > 0, "durationMillis must be greater than 0");
        this.f30632e = j10;
    }

    public final void c(int i10) {
        int i11;
        boolean z5 = true;
        if (i10 != 0 && i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                z5 = false;
            }
            Preconditions.checkArgument(z5, "granularity %d must be a Granularity.GRANULARITY_* constant", Integer.valueOf(i11));
            this.f30637j = i10;
        }
        i11 = i10;
        Preconditions.checkArgument(z5, "granularity %d must be a Granularity.GRANULARITY_* constant", Integer.valueOf(i11));
        this.f30637j = i10;
    }

    public final void d(long j10) {
        boolean z5 = true;
        if (j10 != -1 && j10 < 0) {
            z5 = false;
        }
        Preconditions.checkArgument(z5, "maxUpdateAgeMillis must be greater than or equal to 0, or IMPLICIT_MAX_UPDATE_AGE");
        this.f30636i = j10;
    }

    public final void e(long j10) {
        boolean z5 = true;
        if (j10 != -1 && j10 < 0) {
            z5 = false;
        }
        Preconditions.checkArgument(z5, "minUpdateIntervalMillis must be greater than or equal to 0, or IMPLICIT_MIN_UPDATE_INTERVAL");
        this.f30630c = j10;
    }

    public final void f(int i10) {
        int i11;
        boolean z5 = true;
        if (i10 != 0 && i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                z5 = false;
            }
            Preconditions.checkArgument(z5, "throttle behavior %d must be a ThrottleBehavior.THROTTLE_* constant", Integer.valueOf(i11));
            this.f30638k = i10;
        }
        i11 = i10;
        Preconditions.checkArgument(z5, "throttle behavior %d must be a ThrottleBehavior.THROTTLE_* constant", Integer.valueOf(i11));
        this.f30638k = i10;
    }
}
