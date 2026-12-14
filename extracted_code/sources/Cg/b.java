package Cg;

import com.oppwa.mobile.connect.payment.token.Token;
import com.oppwa.mobile.connect.provider.model.response.CheckoutInfoResponse;
import com.oppwa.mobile.connect.provider.parser.AbstractResponseParser;
import com.oppwa.mobile.connect.provider.parser.CheckoutInfoResponseParser;
import java.lang.reflect.Type;
import java.util.function.Function;

/* loaded from: classes4.dex */
public final /* synthetic */ class b implements Function {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2689a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractResponseParser f2690b;

    public /* synthetic */ b(AbstractResponseParser abstractResponseParser, int i10) {
        this.f2689a = i10;
        this.f2690b = abstractResponseParser;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        Type a2;
        Token a10;
        switch (this.f2689a) {
            case 0:
                a2 = this.f2690b.a((Class<?>) obj);
                return a2;
            case 1:
                return this.f2690b.a((AbstractResponseParser) obj);
            default:
                a10 = ((CheckoutInfoResponseParser) this.f2690b).a((CheckoutInfoResponse.Config.Registration) obj);
                return a10;
        }
    }
}
