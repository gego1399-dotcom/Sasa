package dc;

import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import com.google.android.gms.common.util.Clock;
import java.util.Date;
import java.util.Map;

/* renamed from: dc.M, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2894M implements Clock {

    /* renamed from: a, reason: collision with root package name */
    public final Bundle f41960a;

    /* renamed from: b, reason: collision with root package name */
    public final String f41961b;

    /* renamed from: c, reason: collision with root package name */
    public final Date f41962c;

    /* renamed from: d, reason: collision with root package name */
    public final String f41963d;

    /* renamed from: e, reason: collision with root package name */
    public Map f41964e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f41965f;

    /* renamed from: g, reason: collision with root package name */
    public final sc.n f41966g;

    public C2894M(String str, Bundle bundle, String str2, Date date, boolean z5, sc.n nVar) {
        this.f41961b = str;
        this.f41960a = bundle == null ? new Bundle() : bundle;
        this.f41962c = date;
        this.f41963d = str2;
        this.f41965f = z5;
        this.f41966g = nVar;
    }

    public final Map a() {
        if (this.f41964e == null) {
            try {
                this.f41964e = this.f41966g.L();
            } catch (RemoteException e10) {
                String valueOf = String.valueOf(e10.getMessage());
                AbstractC2931r0.t(valueOf.length() != 0 ? "Error calling measurement proxy:".concat(valueOf) : new String("Error calling measurement proxy:"));
            }
        }
        return this.f41964e;
    }

    @Override // com.google.android.gms.common.util.Clock
    public final long currentThreadTimeMillis() {
        return SystemClock.currentThreadTimeMillis();
    }

    @Override // com.google.android.gms.common.util.Clock
    public final long currentTimeMillis() {
        return this.f41962c.getTime();
    }

    @Override // com.google.android.gms.common.util.Clock
    public final long elapsedRealtime() {
        return SystemClock.elapsedRealtime();
    }

    @Override // com.google.android.gms.common.util.Clock
    public final long nanoTime() {
        return System.nanoTime();
    }
}
