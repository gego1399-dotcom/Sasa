package f3;

import I2.AbstractC0483a;
import hd.AbstractC3592y;

/* renamed from: f3.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3267h implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f44462a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f44463b;

    public C3267h(androidx.media3.common.b bVar, int i10) {
        this.f44462a = (bVar.f21801e & 1) != 0;
        this.f44463b = AbstractC0483a.n(i10, false);
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C3267h c3267h) {
        return AbstractC3592y.f46357a.c(this.f44463b, c3267h.f44463b).c(this.f44462a, c3267h.f44462a).e();
    }
}
