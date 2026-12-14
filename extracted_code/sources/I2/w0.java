package I2;

import android.content.SharedPreferences;
import android.os.SystemClock;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;

/* loaded from: classes.dex */
public final class w0 implements X {

    /* renamed from: a, reason: collision with root package name */
    public long f7372a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f7373b;

    /* renamed from: c, reason: collision with root package name */
    public long f7374c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f7375d;

    /* renamed from: e, reason: collision with root package name */
    public Object f7376e;

    public w0(nc.Z z5, String str, long j10) {
        Objects.requireNonNull(z5);
        this.f7376e = z5;
        Preconditions.checkNotEmpty(str);
        this.f7375d = str;
        this.f7372a = j10;
    }

    public void b(long j10) {
        this.f7372a = j10;
        if (this.f7373b) {
            ((C2.I) this.f7375d).getClass();
            this.f7374c = SystemClock.elapsedRealtime();
        }
    }

    @Override // I2.X
    public z2.H c() {
        return (z2.H) this.f7376e;
    }

    @Override // I2.X
    public long d() {
        long j10 = this.f7372a;
        if (!this.f7373b) {
            return j10;
        }
        ((C2.I) this.f7375d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.f7374c;
        return (((z2.H) this.f7376e).f58769a == 1.0f ? C2.P.Q(elapsedRealtime) : elapsedRealtime * r4.f58771c) + j10;
    }

    @Override // I2.X
    public void e(z2.H h6) {
        if (this.f7373b) {
            b(d());
        }
        this.f7376e = h6;
    }

    public void f() {
        if (this.f7373b) {
            return;
        }
        ((C2.I) this.f7375d).getClass();
        this.f7374c = SystemClock.elapsedRealtime();
        this.f7373b = true;
    }

    public long g() {
        if (!this.f7373b) {
            this.f7373b = true;
            nc.Z z5 = (nc.Z) this.f7376e;
            this.f7374c = z5.F().getLong((String) this.f7375d, this.f7372a);
        }
        return this.f7374c;
    }

    public void h(long j10) {
        SharedPreferences.Editor edit = ((nc.Z) this.f7376e).F().edit();
        edit.putLong((String) this.f7375d, j10);
        edit.apply();
        this.f7374c = j10;
    }

    public w0(C2.I i10) {
        this.f7375d = i10;
        this.f7376e = z2.H.f58768d;
    }
}
