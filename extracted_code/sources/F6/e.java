package F6;

import B.O0;

/* loaded from: classes3.dex */
public final class e extends O0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f4973b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(int i10) {
        super(1);
        this.f4973b = i10;
    }

    public final h b3() {
        switch (this.f4973b) {
            case 0:
                return new d(this);
            default:
                return new j(this);
        }
    }
}
