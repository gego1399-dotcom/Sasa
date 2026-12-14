package Cg;

import com.oppwa.mobile.connect.payment.token.Token;
import com.oppwa.mobile.connect.provider.parser.CheckoutInfoResponseParser;
import java.util.function.IntFunction;

/* loaded from: classes4.dex */
public final /* synthetic */ class i implements IntFunction {
    @Override // java.util.function.IntFunction
    public final Object apply(int i10) {
        Token[] a2;
        a2 = CheckoutInfoResponseParser.a(i10);
        return a2;
    }
}
