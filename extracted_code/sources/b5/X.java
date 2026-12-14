package B5;

import android.graphics.BitmapFactory;
import com.braze.BrazeUser;
import com.braze.enums.Month;
import com.braze.support.BrazeImageUtils;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class X implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1536a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1537b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f1538c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1539d;

    public /* synthetic */ X(int i10, Month month, int i11) {
        this.f1536a = 0;
        this.f1537b = i10;
        this.f1539d = month;
        this.f1538c = i11;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String dateOfBirth$lambda$18;
        String calculateInSampleSize$lambda$5;
        switch (this.f1536a) {
            case 0:
                dateOfBirth$lambda$18 = BrazeUser.setDateOfBirth$lambda$18(this.f1537b, (Month) this.f1539d, this.f1538c);
                return dateOfBirth$lambda$18;
            case 1:
                return com.braze.requests.util.b.a((com.braze.requests.util.b) this.f1539d, this.f1537b, this.f1538c);
            default:
                calculateInSampleSize$lambda$5 = BrazeImageUtils.calculateInSampleSize$lambda$5((BitmapFactory.Options) this.f1539d, this.f1537b, this.f1538c);
                return calculateInSampleSize$lambda$5;
        }
    }

    public /* synthetic */ X(Object obj, int i10, int i11, int i12) {
        this.f1536a = i12;
        this.f1539d = obj;
        this.f1537b = i10;
        this.f1538c = i11;
    }
}
