package Cg;

import com.oppwa.mobile.connect.payment.BrandInfo;
import com.oppwa.mobile.connect.provider.model.response.BrandValidation;
import com.oppwa.mobile.connect.provider.parser.BrandsValidationResponseParser;
import java.util.function.Function;

/* loaded from: classes4.dex */
public final /* synthetic */ class c implements Function {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2691a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BrandsValidationResponseParser f2692b;

    public /* synthetic */ c(BrandsValidationResponseParser brandsValidationResponseParser, int i10) {
        this.f2691a = i10;
        this.f2692b = brandsValidationResponseParser;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        String a2;
        BrandInfo a10;
        String b7;
        switch (this.f2691a) {
            case 0:
                a2 = this.f2692b.a((String) obj);
                return a2;
            case 1:
                a10 = this.f2692b.a((BrandValidation) obj);
                return a10;
            default:
                b7 = this.f2692b.b((String) obj);
                return b7;
        }
    }
}
