package Gc;

import com.google.android.material.carousel.CarouselLayoutManager;

/* loaded from: classes3.dex */
public final class d extends e {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5725b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CarouselLayoutManager f5726c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(CarouselLayoutManager carouselLayoutManager, int i10) {
        super(1);
        this.f5725b = i10;
        switch (i10) {
            case 1:
                this.f5726c = carouselLayoutManager;
                super(0);
                break;
            default:
                this.f5726c = carouselLayoutManager;
                break;
        }
    }

    @Override // Gc.e
    public final int d() {
        switch (this.f5725b) {
            case 0:
                return this.f5726c.getHeight();
            default:
                CarouselLayoutManager carouselLayoutManager = this.f5726c;
                return carouselLayoutManager.getHeight() - carouselLayoutManager.getPaddingBottom();
        }
    }

    @Override // Gc.e
    public final int e() {
        switch (this.f5725b) {
            case 0:
                return this.f5726c.getPaddingLeft();
            default:
                return 0;
        }
    }

    @Override // Gc.e
    public final int g() {
        switch (this.f5725b) {
            case 0:
                CarouselLayoutManager carouselLayoutManager = this.f5726c;
                return carouselLayoutManager.getWidth() - carouselLayoutManager.getPaddingRight();
            default:
                return this.f5726c.getWidth();
        }
    }

    @Override // Gc.e
    public final int h() {
        switch (this.f5725b) {
            case 0:
                return 0;
            default:
                CarouselLayoutManager carouselLayoutManager = this.f5726c;
                if (carouselLayoutManager.e()) {
                    return carouselLayoutManager.getWidth();
                }
                return 0;
        }
    }

    @Override // Gc.e
    public final int j() {
        switch (this.f5725b) {
            case 0:
                return 0;
            default:
                return this.f5726c.getPaddingTop();
        }
    }
}
