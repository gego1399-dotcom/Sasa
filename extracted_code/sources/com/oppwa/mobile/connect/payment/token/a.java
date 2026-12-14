package com.oppwa.mobile.connect.payment.token;

import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import com.oppwa.mobile.connect.checkout.uicomponent.bankaccount.sepa.DirectDebitSepaUiComponentContainer;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.provider.OppPaymentProvider;
import com.oppwa.mobile.connect.provider.ThreeDS2Info;
import com.oppwa.mobile.connect.provider.Transaction;
import com.oppwa.mobile.connect.provider.threeds.v2.ThreeDS2TransactionManager;
import com.oppwa.mobile.connect.provider.threeds.v2.model.ThreeDSConfig;
import java.util.function.Supplier;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final /* synthetic */ class a implements Supplier {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39814a;

    public /* synthetic */ a(int i10) {
        this.f39814a = i10;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        IllegalArgumentException c2;
        IllegalArgumentException d7;
        JSONException a2;
        JSONException b7;
        JSONException a10;
        JSONException b8;
        JSONException c4;
        IllegalArgumentException d8;
        IllegalArgumentException e10;
        IllegalArgumentException f6;
        IllegalArgumentException a11;
        IllegalArgumentException b10;
        JSONException a12;
        IllegalArgumentException b11;
        ThreeDSConfig b12;
        PaymentException c10;
        PaymentException a13;
        PaymentException d10;
        PaymentException c11;
        PaymentException g8;
        PaymentException e11;
        PaymentException b13;
        PaymentException f10;
        PaymentException d11;
        IllegalStateException a14;
        IllegalStateException b14;
        IllegalStateException c12;
        PaymentException d12;
        IllegalStateException e12;
        PaymentException u;
        switch (this.f39814a) {
            case 0:
                c2 = BankAccount.c();
                return c2;
            case 1:
                d7 = BankAccount.d();
                return d7;
            case 2:
                a2 = BankAccount.a();
                return a2;
            case 3:
                b7 = BankAccount.b();
                return b7;
            case 4:
                a10 = Card.a();
                return a10;
            case 5:
                b8 = Card.b();
                return b8;
            case 6:
                c4 = Card.c();
                return c4;
            case 7:
                d8 = Card.d();
                return d8;
            case 8:
                e10 = Card.e();
                return e10;
            case 9:
                f6 = Card.f();
                return f6;
            case 10:
                a11 = Token.a();
                return a11;
            case 11:
                b10 = Token.b();
                return b10;
            case 12:
                a12 = VirtualAccount.a();
                return a12;
            case 13:
                b11 = VirtualAccount.b();
                return b11;
            case 14:
                b12 = OppPaymentProvider.b();
                return b12;
            case 15:
                c10 = OppPaymentProvider.c();
                return c10;
            case 16:
                a13 = ThreeDS2Info.a();
                return a13;
            case 17:
                d10 = ThreeDS2Info.d();
                return d10;
            case 18:
                c11 = ThreeDS2Info.c();
                return c11;
            case 19:
                g8 = ThreeDS2Info.g();
                return g8;
            case 20:
                e11 = ThreeDS2Info.e();
                return e11;
            case 21:
                b13 = ThreeDS2Info.b();
                return b13;
            case 22:
                f10 = ThreeDS2Info.f();
                return f10;
            case 23:
                d11 = Transaction.d();
                return d11;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                a14 = Transaction.a();
                return a14;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                b14 = Transaction.b();
                return b14;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                c12 = Transaction.c();
                return c12;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                d12 = ThreeDS2TransactionManager.d();
                return d12;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                e12 = ThreeDS2TransactionManager.e();
                return e12;
            default:
                u = DirectDebitSepaUiComponentContainer.u();
                return u;
        }
    }
}
