package Cg;

import com.oppwa.mobile.connect.payment.CheckoutInfo;
import com.oppwa.mobile.connect.provider.model.response.CheckoutInfoResponse;
import com.oppwa.mobile.connect.provider.parser.CheckoutInfoResponseParser;
import java.util.function.Consumer;

/* loaded from: classes4.dex */
public final /* synthetic */ class h implements Consumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2703a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CheckoutInfoResponseParser f2704b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CheckoutInfo.Builder f2705c;

    public /* synthetic */ h(CheckoutInfoResponseParser checkoutInfoResponseParser, CheckoutInfo.Builder builder, int i10) {
        this.f2703a = i10;
        this.f2704b = checkoutInfoResponseParser;
        this.f2705c = builder;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f2703a) {
            case 0:
                this.f2704b.a(this.f2705c, (CheckoutInfoResponse.Config.BrandConfig) obj);
                break;
            case 1:
                this.f2704b.a(this.f2705c, (CheckoutInfoResponse.Config.MsdkConfig) obj);
                break;
            case 2:
                this.f2704b.a(this.f2705c, (CheckoutInfoResponse.Config.Registration[]) obj);
                break;
            case 3:
                this.f2704b.a(this.f2705c, (CheckoutInfoResponse.Config.WorkflowSpecificConfig) obj);
                break;
            default:
                this.f2704b.a(this.f2705c, (CheckoutInfoResponse.Config) obj);
                break;
        }
    }
}
