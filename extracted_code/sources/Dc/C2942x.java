package dc;

import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;

/* renamed from: dc.x, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2942x {

    /* renamed from: a, reason: collision with root package name */
    public double f42287a;

    /* renamed from: b, reason: collision with root package name */
    public long f42288b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f42289c;

    /* renamed from: d, reason: collision with root package name */
    public final Clock f42290d;

    public C2942x() {
        this.f42289c = new Object();
        this.f42287a = 60;
        this.f42290d = DefaultClock.getInstance();
    }

    public C2942x(Clock clock) {
        this.f42289c = new Object();
        this.f42287a = 60;
        this.f42290d = clock;
    }
}
