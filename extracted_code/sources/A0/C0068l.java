package A0;

import android.graphics.PathMeasure;

/* renamed from: A0.l, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0068l {

    /* renamed from: a, reason: collision with root package name */
    public final PathMeasure f313a;

    public C0068l(PathMeasure pathMeasure) {
        this.f313a = pathMeasure;
    }

    public final void a(float f6, float f10, C0067k c0067k) {
        if (c0067k == null) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        this.f313a.getSegment(f6, f10, c0067k.f309a, true);
    }
}
