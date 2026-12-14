package dc;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.common.util.Clock;

/* renamed from: dc.B, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2883B extends AbstractC2903d {

    /* renamed from: c, reason: collision with root package name */
    public SharedPreferences f41889c;

    /* renamed from: d, reason: collision with root package name */
    public long f41890d;

    /* renamed from: e, reason: collision with root package name */
    public long f41891e;

    /* renamed from: f, reason: collision with root package name */
    public final N0.d f41892f;

    public C2883B(C2907f c2907f) {
        super(c2907f);
        this.f41891e = -1L;
        this.f41892f = new N0.d(this, ((Long) AbstractC2932s.f42231C.f17009a).longValue());
    }

    @Override // dc.AbstractC2903d
    public final void c3() {
        this.f41889c = ((Context) ((C2907f) this.f1059a).f42076a).getSharedPreferences("com.google.android.gms.analytics.prefs", 0);
    }

    public final long e3() {
        wb.i.b();
        d3();
        if (this.f41890d == 0) {
            long j10 = this.f41889c.getLong("first_run", 0L);
            if (j10 != 0) {
                this.f41890d = j10;
            } else {
                long currentTimeMillis = ((Clock) ((C2907f) this.f1059a).f42078c).currentTimeMillis();
                SharedPreferences.Editor edit = this.f41889c.edit();
                edit.putLong("first_run", currentTimeMillis);
                if (!edit.commit()) {
                    Z2("Failed to commit first run time");
                }
                this.f41890d = currentTimeMillis;
            }
        }
        return this.f41890d;
    }

    public final long f3() {
        wb.i.b();
        d3();
        if (this.f41891e == -1) {
            this.f41891e = this.f41889c.getLong("last_dispatch", 0L);
        }
        return this.f41891e;
    }

    public final void g3() {
        wb.i.b();
        d3();
        long currentTimeMillis = ((Clock) ((C2907f) this.f1059a).f42078c).currentTimeMillis();
        SharedPreferences.Editor edit = this.f41889c.edit();
        edit.putLong("last_dispatch", currentTimeMillis);
        edit.apply();
        this.f41891e = currentTimeMillis;
    }
}
