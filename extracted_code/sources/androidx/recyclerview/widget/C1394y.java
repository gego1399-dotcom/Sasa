package androidx.recyclerview.widget;

/* renamed from: androidx.recyclerview.widget.y, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1394y extends AbstractC1388s0 {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ B f22339f;

    public C1394y(B b7) {
        this.f22339f = b7;
    }

    @Override // androidx.recyclerview.widget.AbstractC1388s0
    public final void onScrolled(RecyclerView recyclerView, int i10, int i11) {
        int computeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
        int computeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        B b7 = this.f22339f;
        int i12 = b7.f21919a;
        int computeVerticalScrollRange = b7.f21935s.computeVerticalScrollRange();
        int i13 = b7.f21934r;
        b7.f21936t = computeVerticalScrollRange - i13 > 0 && i13 >= i12;
        int computeHorizontalScrollRange = b7.f21935s.computeHorizontalScrollRange();
        int i14 = b7.f21933q;
        boolean z5 = computeHorizontalScrollRange - i14 > 0 && i14 >= i12;
        b7.u = z5;
        boolean z6 = b7.f21936t;
        if (!z6 && !z5) {
            if (b7.f21937v != 0) {
                b7.f(0);
                return;
            }
            return;
        }
        if (z6) {
            float f6 = i13;
            b7.f21930l = (int) ((((f6 / 2.0f) + computeVerticalScrollOffset) * f6) / computeVerticalScrollRange);
            b7.f21929k = Math.min(i13, (i13 * i13) / computeVerticalScrollRange);
        }
        if (b7.u) {
            float f10 = computeHorizontalScrollOffset;
            float f11 = i14;
            b7.f21931o = (int) ((((f11 / 2.0f) + f10) * f11) / computeHorizontalScrollRange);
            b7.n = Math.min(i14, (i14 * i14) / computeHorizontalScrollRange);
        }
        int i15 = b7.f21937v;
        if (i15 == 0 || i15 == 1) {
            b7.f(1);
        }
    }
}
