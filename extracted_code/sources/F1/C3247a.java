package f1;

import android.text.SegmentFinder;
import dc.C2912h0;

/* renamed from: f1.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3247a extends SegmentFinder {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2912h0 f44402a;

    public C3247a(C2912h0 c2912h0) {
        this.f44402a = c2912h0;
    }

    public final int nextEndBoundary(int i10) {
        return this.f44402a.f(i10);
    }

    public final int nextStartBoundary(int i10) {
        return this.f44402a.b(i10);
    }

    public final int previousEndBoundary(int i10) {
        return this.f44402a.m(i10);
    }

    public final int previousStartBoundary(int i10) {
        return this.f44402a.d(i10);
    }
}
