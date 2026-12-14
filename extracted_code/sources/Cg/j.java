package Cg;

import android.graphics.Bitmap;
import android.os.Parcel;
import androidx.fragment.app.I;
import com.oppwa.mobile.connect.checkout.dialog.fragment.PaymentDetailsFragment;
import com.oppwa.mobile.connect.checkout.dialog.fragment.card.CardPaymentDetailsFragment;
import com.oppwa.mobile.connect.checkout.dialog.fragment.card.CardTokenPaymentDetailsFragment;
import com.oppwa.mobile.connect.databinding.OppLayoutPaymentInfoHeaderBinding;
import com.oppwa.mobile.connect.payment.CheckoutInfo;
import com.oppwa.mobile.connect.payment.ImageDetail;
import com.oppwa.mobile.connect.provider.model.response.CheckoutInfoResponse;
import com.oppwa.mobile.connect.provider.parser.CheckoutInfoResponseParser;
import com.oppwa.mobile.connect.utils.LibraryHelper;
import io.sentry.SentryLevel;
import io.sentry.android.core.k0;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/* loaded from: classes4.dex */
public final /* synthetic */ class j implements Consumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2706a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2707b;

    public /* synthetic */ j(int i10, Object obj) {
        this.f2706a = i10;
        this.f2707b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f2706a) {
            case 0:
                CheckoutInfoResponseParser.a((CheckoutInfo.Builder) this.f2707b, (CheckoutInfoResponse.Config.WorkflowSpecificConfig.AffirmConfig) obj);
                break;
            case 1:
                ((ImageDetail) this.f2707b).setUrl((String) obj);
                break;
            case 2:
                PaymentDetailsFragment.a((OppLayoutPaymentInfoHeaderBinding) this.f2707b, (Bitmap) obj);
                break;
            case 3:
                ((CardPaymentDetailsFragment) this.f2707b).a((I) obj);
                break;
            case 4:
                ((CardTokenPaymentDetailsFragment) this.f2707b).b((String) obj);
                break;
            case 5:
                ((Parcel) this.f2707b).writeList((List) obj);
                break;
            case 6:
                ((Map) this.f2707b).put("virtualAccount.accountPin", (String) obj);
                break;
            case 7:
                LibraryHelper.a((StringBuilder) this.f2707b, (String) obj);
                break;
            default:
                k0 k0Var = (k0) this.f2707b;
                File file = (File) obj;
                k0Var.getClass();
                if (file != null && !file.delete()) {
                    k0Var.f48560a.n(SentryLevel.WARNING, "Failed to delete late Perfetto trace file %s", file.getPath());
                    break;
                }
                break;
        }
    }
}
