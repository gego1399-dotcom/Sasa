package gl;

import dl.C3056n;
import hl.AbstractC3612b;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class b0 extends hl.d {

    /* renamed from: a, reason: collision with root package name */
    public long f45593a;

    /* renamed from: b, reason: collision with root package name */
    public C3056n f45594b;

    @Override // hl.d
    public final boolean a(AbstractC3612b abstractC3612b) {
        C3438Z c3438z = (C3438Z) abstractC3612b;
        if (this.f45593a >= 0) {
            return false;
        }
        long j10 = c3438z.f45580i;
        if (j10 < c3438z.f45581j) {
            c3438z.f45581j = j10;
        }
        this.f45593a = j10;
        return true;
    }

    @Override // hl.d
    public final Continuation[] b(AbstractC3612b abstractC3612b) {
        long j10 = this.f45593a;
        this.f45593a = -1L;
        this.f45594b = null;
        return ((C3438Z) abstractC3612b).t(j10);
    }
}
