package E5;

import com.braze.support.BrazeImageUtils;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class a implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3956a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Exception f3957b;

    public /* synthetic */ a(int i10, Exception exc) {
        this.f3956a = i10;
        this.f3957b = exc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String localBitmap$lambda$15;
        switch (this.f3956a) {
            case 0:
                return com.braze.communication.dust.d.a(this.f3957b);
            case 1:
                return com.braze.managers.b.a(this.f3957b);
            default:
                localBitmap$lambda$15 = BrazeImageUtils.getLocalBitmap$lambda$15(this.f3957b);
                return localBitmap$lambda$15;
        }
    }
}
