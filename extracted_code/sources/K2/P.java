package K2;

import android.os.SystemClock;

/* loaded from: classes.dex */
public final class P {

    /* renamed from: a, reason: collision with root package name */
    public Exception f8875a;

    /* renamed from: b, reason: collision with root package name */
    public long f8876b = -9223372036854775807L;

    /* renamed from: c, reason: collision with root package name */
    public long f8877c = -9223372036854775807L;

    public final void a(Exception exc) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f8875a == null) {
            this.f8875a = exc;
        }
        if (this.f8876b == -9223372036854775807L && Q.c0.get() <= 0) {
            this.f8876b = 200 + elapsedRealtime;
        }
        long j10 = this.f8876b;
        if (j10 == -9223372036854775807L || elapsedRealtime < j10) {
            this.f8877c = elapsedRealtime + 50;
            return;
        }
        Exception exc2 = this.f8875a;
        if (exc2 != exc) {
            exc2.addSuppressed(exc);
        }
        Exception exc3 = this.f8875a;
        this.f8875a = null;
        this.f8876b = -9223372036854775807L;
        this.f8877c = -9223372036854775807L;
        throw exc3;
    }
}
