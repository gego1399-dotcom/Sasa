package nc;

import android.content.Context;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.common.internal.TelemetryLogging;
import com.google.android.gms.common.internal.TelemetryLoggingClient;
import com.google.android.gms.common.internal.TelemetryLoggingOptions;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class O {

    /* renamed from: d, reason: collision with root package name */
    public static O f52396d;

    /* renamed from: a, reason: collision with root package name */
    public final C4390i0 f52397a;

    /* renamed from: b, reason: collision with root package name */
    public final TelemetryLoggingClient f52398b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicLong f52399c = new AtomicLong(-1);

    public O(Context context, C4390i0 c4390i0) {
        this.f52398b = TelemetryLogging.getClient(context, TelemetryLoggingOptions.builder().setApi("measurement:api").build());
        this.f52397a = c4390i0;
    }

    public final synchronized void a(int i10, int i11, long j10, long j11) {
        long elapsedRealtime = this.f52397a.f52678l.elapsedRealtime();
        AtomicLong atomicLong = this.f52399c;
        if (atomicLong.get() != -1 && elapsedRealtime - atomicLong.get() <= 1800000) {
            return;
        }
        this.f52398b.log(new TelemetryData(0, Arrays.asList(new MethodInvocation(36301, i10, 0, j10, j11, null, null, 0, i11)))).d(new N(this, elapsedRealtime));
    }
}
