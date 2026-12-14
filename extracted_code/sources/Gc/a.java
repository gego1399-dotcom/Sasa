package Gc;

import android.view.View;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.shakebugs.shake.internal.C2775o2;

/* loaded from: classes3.dex */
public final /* synthetic */ class a implements View.OnLayoutChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5720a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5721b;

    public /* synthetic */ a(int i10, Object obj) {
        this.f5720a = i10;
        this.f5721b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        switch (this.f5720a) {
            case 0:
                CarouselLayoutManager carouselLayoutManager = (CarouselLayoutManager) this.f5721b;
                if (i10 != i14 || i11 != i15 || i12 != i16 || i13 != i17) {
                    view.post(new A2.b(5, carouselLayoutManager));
                    break;
                }
                break;
            default:
                C2775o2.a((C2775o2) this.f5721b, view, i10, i11, i12, i13, i14, i15, i16, i17);
                break;
        }
    }
}
