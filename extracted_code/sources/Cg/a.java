package Cg;

import com.oppwa.mobile.connect.payment.BrandInfo;
import com.oppwa.mobile.connect.payment.token.Token;
import com.oppwa.mobile.connect.provider.model.response.BrandValidation;
import com.oppwa.mobile.connect.provider.model.response.CheckoutInfoResponse;
import com.oppwa.mobile.connect.provider.parser.AbstractResponseParser;
import com.oppwa.mobile.connect.provider.parser.CheckoutInfoResponseParser;
import java.lang.reflect.Type;
import java.util.Objects;
import java.util.function.Predicate;

/* loaded from: classes4.dex */
public final /* synthetic */ class a implements Predicate {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2688a;

    public /* synthetic */ a(int i10) {
        this.f2688a = i10;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        boolean a2;
        boolean a10;
        switch (this.f2688a) {
            case 0:
                a2 = AbstractResponseParser.a((Type[]) obj);
                return a2;
            case 1:
                return Objects.nonNull((BrandValidation) obj);
            case 2:
                a10 = CheckoutInfoResponseParser.a((CheckoutInfoResponse.Config.Registration[]) obj);
                return a10;
            case 3:
                return Objects.nonNull((Token) obj);
            case 4:
                return Objects.nonNull((BrandInfo) obj);
            case 5:
                G2.j jVar = (G2.j) obj;
                return jVar.f5501b == 0 && jVar.f5502c > 0;
            default:
                return ((io.flutter.view.e) obj).h(19);
        }
    }
}
