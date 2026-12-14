package com.oppwa.mobile.connect.payment.processor.cashapppay;

import T2.p;
import androidx.lifecycle.V;
import androidx.lifecycle.f0;
import app.cash.paykit.core.CashAppPay;
import app.cash.paykit.core.CashAppPayFactory;
import app.cash.paykit.core.CashAppPayListener;
import app.cash.paykit.core.CashAppPayState;
import app.cash.paykit.core.exceptions.CashAppPayIntegrationException;
import app.cash.paykit.core.models.response.CustomerResponseData;
import app.cash.paykit.core.models.response.Grant;
import app.cash.paykit.core.models.sdk.CashAppPayCurrency;
import com.afterpay.android.Afterpay;
import com.afterpay.android.AfterpayEnvironment;
import com.afterpay.android.cashapp.CashAppSignOrderResult;
import com.afterpay.android.cashapp.CashAppValidationResponse;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import com.oppwa.mobile.connect.exception.ErrorCode;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.PaymentParams;
import com.oppwa.mobile.connect.payment.afterpaypacific.CashAppPayPaymentParams;
import com.oppwa.mobile.connect.provider.Connect;
import com.oppwa.mobile.connect.provider.HttpUtils;
import com.oppwa.mobile.connect.provider.Transaction;
import com.oppwa.mobile.connect.utils.Logger;
import gl.C3434V;
import gl.InterfaceC3432T;
import gl.a0;
import gl.j0;
import gl.l0;
import io.sentry.SentryEvent;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;

@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 h2\u00020\u0001:\u0002ihB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0007\u0010\u000fJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0014\u0010\bJ\u000f\u0010\u0019\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\r\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\bJ\u001f\u0010\"\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0001¢\u0006\u0004\b \u0010!J'\u0010'\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\tH\u0001¢\u0006\u0004\b%\u0010&J\u0019\u0010+\u001a\u0004\u0018\u00010(2\u0006\u0010\u001f\u001a\u00020\u001eH\u0001¢\u0006\u0004\b)\u0010*J\u001f\u00100\u001a\u00020\u00112\u0006\u0010-\u001a\u00020,2\u0006\u0010$\u001a\u00020\tH\u0001¢\u0006\u0004\b.\u0010/J\u0017\u00105\u001a\u00020\u00112\u0006\u00102\u001a\u000201H\u0001¢\u0006\u0004\b3\u00104J\u0017\u0010:\u001a\u00020\u00112\u0006\u00107\u001a\u000206H\u0001¢\u0006\u0004\b8\u00109J\u0019\u0010?\u001a\u00020\u00112\b\u0010<\u001a\u0004\u0018\u00010;H\u0001¢\u0006\u0004\b=\u0010>J\u0017\u0010C\u001a\u00020\u00112\u0006\u0010@\u001a\u00020\tH\u0001¢\u0006\u0004\bA\u0010BJ\u000f\u0010E\u001a\u00020\u0011H\u0001¢\u0006\u0004\bD\u0010\u0013J\u0017\u0010J\u001a\u00020\u00112\u0006\u0010G\u001a\u00020FH\u0001¢\u0006\u0004\bH\u0010IJ\u000f\u0010L\u001a\u00020\u0011H\u0001¢\u0006\u0004\bK\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010MR\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u00020O0N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010PR \u0010V\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020S0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\"\u0010[\u001a\u00020\t8\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010\u0010\"\u0004\bZ\u0010BR\u001a\u0010a\u001a\u00020\\8\u0000X\u0081\u0004¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R!\u0010g\u001a\b\u0012\u0004\u0012\u00020O0b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010f¨\u0006j"}, d2 = {"Lcom/oppwa/mobile/connect/payment/processor/cashapppay/CashAppPayViewModel;", "Landroidx/lifecycle/f0;", "Landroidx/lifecycle/V;", "savedStateHandle", "<init>", "(Landroidx/lifecycle/V;)V", "", "b", "()Z", "", "key", "a", "(Ljava/lang/String;)Ljava/lang/String;", UiComponentContainer.RESULT_ERROR, "Lcom/oppwa/mobile/connect/exception/PaymentException;", "(Ljava/lang/String;)Lcom/oppwa/mobile/connect/exception/PaymentException;", "()Ljava/lang/String;", "", "initCashAppPay", "()V", "shouldInitialize$oppwa_mobile_6_16_1_release", "shouldInitialize", "Lcom/oppwa/mobile/connect/provider/Transaction;", "requireTransaction$oppwa_mobile_6_16_1_release", "()Lcom/oppwa/mobile/connect/provider/Transaction;", "requireTransaction", "getTransaction", "isStatusProcessing", "Lcom/oppwa/mobile/connect/payment/processor/cashapppay/CashAppPayConfig;", "config", "Lcom/oppwa/mobile/connect/provider/Connect$ProviderMode;", "providerMode", "setAfterpayPacificConfig$oppwa_mobile_6_16_1_release", "(Lcom/oppwa/mobile/connect/payment/processor/cashapppay/CashAppPayConfig;Lcom/oppwa/mobile/connect/provider/Connect$ProviderMode;)V", "setAfterpayPacificConfig", "token", "currencyCode", "startCashAppPay$oppwa_mobile_6_16_1_release", "(Ljava/lang/String;Lcom/oppwa/mobile/connect/provider/Connect$ProviderMode;Ljava/lang/String;)V", "startCashAppPay", "Lapp/cash/paykit/core/CashAppPay;", "getCashAppPayInstance$oppwa_mobile_6_16_1_release", "(Lcom/oppwa/mobile/connect/provider/Connect$ProviderMode;)Lapp/cash/paykit/core/CashAppPay;", "getCashAppPayInstance", "Lcom/afterpay/android/cashapp/CashAppSignOrderResult;", "result", "handleCashAppSignedOrderResult$oppwa_mobile_6_16_1_release", "(Lcom/afterpay/android/cashapp/CashAppSignOrderResult;Ljava/lang/String;)V", "handleCashAppSignedOrderResult", "Lapp/cash/paykit/core/CashAppPayState;", "newState", "cashAppStateChange$oppwa_mobile_6_16_1_release", "(Lapp/cash/paykit/core/CashAppPayState;)V", "cashAppStateChange", "Lapp/cash/paykit/core/models/response/CustomerResponseData;", "response", "validateCashAppOrder$oppwa_mobile_6_16_1_release", "(Lapp/cash/paykit/core/models/response/CustomerResponseData;)V", "validateCashAppOrder", "Lcom/afterpay/android/cashapp/CashAppValidationResponse;", "cashAppValidationResponse", "handleValidationResult$oppwa_mobile_6_16_1_release", "(Lcom/afterpay/android/cashapp/CashAppValidationResponse;)V", "handleValidationResult", "callbackUrl", "sendCashAppPayCallback$oppwa_mobile_6_16_1_release", "(Ljava/lang/String;)V", "sendCashAppPayCallback", "onCheckoutSuccess$oppwa_mobile_6_16_1_release", "onCheckoutSuccess", "Lcom/oppwa/mobile/connect/exception/PaymentError;", "paymentError", "onCheckoutFailed$oppwa_mobile_6_16_1_release", "(Lcom/oppwa/mobile/connect/exception/PaymentError;)V", "onCheckoutFailed", "deInit$oppwa_mobile_6_16_1_release", "deInit", "Landroidx/lifecycle/V;", "Lgl/T;", "Lcom/oppwa/mobile/connect/payment/processor/cashapppay/CashAppPayViewModel$CashAppPayResult;", "Lgl/T;", "_cashAppPayResult", "", "Lapp/cash/paykit/core/models/sdk/CashAppPayCurrency;", "c", "Ljava/util/Map;", "currencyMap", "d", "Ljava/lang/String;", "getShopperResultUrl$oppwa_mobile_6_16_1_release", "setShopperResultUrl$oppwa_mobile_6_16_1_release", "shopperResultUrl", "Lapp/cash/paykit/core/CashAppPayListener;", "e", "Lapp/cash/paykit/core/CashAppPayListener;", "getCashAppPayListener$oppwa_mobile_6_16_1_release", "()Lapp/cash/paykit/core/CashAppPayListener;", "cashAppPayListener", "Lgl/j0;", "f", "Lkotlin/Lazy;", "getCashAppPayResult", "()Lgl/j0;", "cashAppPayResult", "Companion", "CashAppPayResult", "oppwa.mobile-6.16.1_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes4.dex */
public final class CashAppPayViewModel extends f0 {
    public static final String IS_INITIALIZED = "com.oppwa.mobile.connect.payment.processor.cashapppay.isinitialized";
    public static final String STATUS_EXTRA = "com.oppwa.mobile.connect.payment.processor.cashapppay.status";
    public static final String TOKEN_EXTRA = "com.oppwa.mobile.connect.payment.processor.cashapppay.token";

    /* renamed from: g, reason: collision with root package name */
    private static CashAppPay f39779g;

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final V savedStateHandle;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3432T _cashAppPayResult;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Map<String, CashAppPayCurrency> currencyMap;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String shopperResultUrl;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final CashAppPayListener cashAppPayListener;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Lazy cashAppPayResult;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000b"}, d2 = {"Lcom/oppwa/mobile/connect/payment/processor/cashapppay/CashAppPayViewModel$CashAppPayResult;", "", "()V", "CashAppPayFailed", "CashAppPaySuccess", "Initial", "Processing", "Lcom/oppwa/mobile/connect/payment/processor/cashapppay/CashAppPayViewModel$CashAppPayResult$CashAppPayFailed;", "Lcom/oppwa/mobile/connect/payment/processor/cashapppay/CashAppPayViewModel$CashAppPayResult$CashAppPaySuccess;", "Lcom/oppwa/mobile/connect/payment/processor/cashapppay/CashAppPayViewModel$CashAppPayResult$Initial;", "Lcom/oppwa/mobile/connect/payment/processor/cashapppay/CashAppPayViewModel$CashAppPayResult$Processing;", "oppwa.mobile-6.16.1_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static abstract class CashAppPayResult {

        @Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u001f\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/oppwa/mobile/connect/payment/processor/cashapppay/CashAppPayViewModel$CashAppPayResult$CashAppPayFailed;", "Lcom/oppwa/mobile/connect/payment/processor/cashapppay/CashAppPayViewModel$CashAppPayResult;", "Lcom/oppwa/mobile/connect/provider/Transaction;", "component1", "Lcom/oppwa/mobile/connect/exception/PaymentError;", "component2", SentryEvent.JsonKeys.TRANSACTION, UiComponentContainer.RESULT_ERROR, "copy", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "Lcom/oppwa/mobile/connect/provider/Transaction;", "getTransaction", "()Lcom/oppwa/mobile/connect/provider/Transaction;", "b", "Lcom/oppwa/mobile/connect/exception/PaymentError;", "getError", "()Lcom/oppwa/mobile/connect/exception/PaymentError;", "<init>", "(Lcom/oppwa/mobile/connect/provider/Transaction;Lcom/oppwa/mobile/connect/exception/PaymentError;)V", "oppwa.mobile-6.16.1_release"}, k = 1, mv = {1, 7, 1})
        public static final /* data */ class CashAppPayFailed extends CashAppPayResult {

            /* renamed from: a, reason: collision with root package name and from kotlin metadata */
            private final Transaction transaction;

            /* renamed from: b, reason: collision with root package name and from kotlin metadata */
            private final PaymentError error;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CashAppPayFailed(Transaction transaction, PaymentError error) {
                super(null);
                Intrinsics.d(error, "error");
                this.transaction = transaction;
                this.error = error;
            }

            public static /* synthetic */ CashAppPayFailed copy$default(CashAppPayFailed cashAppPayFailed, Transaction transaction, PaymentError paymentError, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    transaction = cashAppPayFailed.transaction;
                }
                if ((i10 & 2) != 0) {
                    paymentError = cashAppPayFailed.error;
                }
                return cashAppPayFailed.copy(transaction, paymentError);
            }

            /* renamed from: component1, reason: from getter */
            public final Transaction getTransaction() {
                return this.transaction;
            }

            /* renamed from: component2, reason: from getter */
            public final PaymentError getError() {
                return this.error;
            }

            public final CashAppPayFailed copy(Transaction transaction, PaymentError error) {
                Intrinsics.d(error, "error");
                return new CashAppPayFailed(transaction, error);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CashAppPayFailed)) {
                    return false;
                }
                CashAppPayFailed cashAppPayFailed = (CashAppPayFailed) other;
                return Intrinsics.areEqual(this.transaction, cashAppPayFailed.transaction) && Intrinsics.areEqual(this.error, cashAppPayFailed.error);
            }

            public final PaymentError getError() {
                return this.error;
            }

            public final Transaction getTransaction() {
                return this.transaction;
            }

            public int hashCode() {
                Transaction transaction = this.transaction;
                return this.error.hashCode() + ((transaction == null ? 0 : transaction.hashCode()) * 31);
            }

            public String toString() {
                return "CashAppPayFailed(transaction=" + this.transaction + ", error=" + this.error + ')';
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u0013\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001J\t\u0010\u0007\u001a\u00020\u0006HÖ\u0001J\t\u0010\t\u001a\u00020\bHÖ\u0001J\u0013\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/oppwa/mobile/connect/payment/processor/cashapppay/CashAppPayViewModel$CashAppPayResult$CashAppPaySuccess;", "Lcom/oppwa/mobile/connect/payment/processor/cashapppay/CashAppPayViewModel$CashAppPayResult;", "Lcom/oppwa/mobile/connect/provider/Transaction;", "component1", SentryEvent.JsonKeys.TRANSACTION, "copy", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "Lcom/oppwa/mobile/connect/provider/Transaction;", "getTransaction", "()Lcom/oppwa/mobile/connect/provider/Transaction;", "<init>", "(Lcom/oppwa/mobile/connect/provider/Transaction;)V", "oppwa.mobile-6.16.1_release"}, k = 1, mv = {1, 7, 1})
        public static final /* data */ class CashAppPaySuccess extends CashAppPayResult {

            /* renamed from: a, reason: collision with root package name and from kotlin metadata */
            private final Transaction transaction;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CashAppPaySuccess(Transaction transaction) {
                super(null);
                Intrinsics.d(transaction, "transaction");
                this.transaction = transaction;
            }

            public static /* synthetic */ CashAppPaySuccess copy$default(CashAppPaySuccess cashAppPaySuccess, Transaction transaction, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    transaction = cashAppPaySuccess.transaction;
                }
                return cashAppPaySuccess.copy(transaction);
            }

            /* renamed from: component1, reason: from getter */
            public final Transaction getTransaction() {
                return this.transaction;
            }

            public final CashAppPaySuccess copy(Transaction transaction) {
                Intrinsics.d(transaction, "transaction");
                return new CashAppPaySuccess(transaction);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof CashAppPaySuccess) && Intrinsics.areEqual(this.transaction, ((CashAppPaySuccess) other).transaction);
            }

            public final Transaction getTransaction() {
                return this.transaction;
            }

            public int hashCode() {
                return this.transaction.hashCode();
            }

            public String toString() {
                return "CashAppPaySuccess(transaction=" + this.transaction + ')';
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/oppwa/mobile/connect/payment/processor/cashapppay/CashAppPayViewModel$CashAppPayResult$Initial;", "Lcom/oppwa/mobile/connect/payment/processor/cashapppay/CashAppPayViewModel$CashAppPayResult;", "()V", "oppwa.mobile-6.16.1_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Initial extends CashAppPayResult {
            public static final Initial INSTANCE = new Initial();

            private Initial() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/oppwa/mobile/connect/payment/processor/cashapppay/CashAppPayViewModel$CashAppPayResult$Processing;", "Lcom/oppwa/mobile/connect/payment/processor/cashapppay/CashAppPayViewModel$CashAppPayResult;", "()V", "oppwa.mobile-6.16.1_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Processing extends CashAppPayResult {
            public static final Processing INSTANCE = new Processing();

            private Processing() {
                super(null);
            }
        }

        public /* synthetic */ CashAppPayResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private CashAppPayResult() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgl/j0;", "Lcom/oppwa/mobile/connect/payment/processor/cashapppay/CashAppPayViewModel$CashAppPayResult;", "a", "()Lgl/j0;"}, k = 3, mv = {1, 7, 1})
    public static final class a extends Lambda implements Function0<j0> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final j0 invoke() {
            return new C3434V(CashAppPayViewModel.this._cashAppPayResult);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/afterpay/android/cashapp/CashAppSignOrderResult;", "result", "", "a", "(Lcom/afterpay/android/cashapp/CashAppSignOrderResult;)V"}, k = 3, mv = {1, 7, 1})
    public static final class b extends Lambda implements Function1<CashAppSignOrderResult, Unit> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f39791b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(1);
            this.f39791b = str;
        }

        public final void a(CashAppSignOrderResult result) {
            Intrinsics.d(result, "result");
            CashAppPayViewModel.this.handleCashAppSignedOrderResult$oppwa_mobile_6_16_1_release(result, this.f39791b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CashAppSignOrderResult cashAppSignOrderResult) {
            a(cashAppSignOrderResult);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class c extends i implements Function1<CashAppValidationResponse, Unit> {
        public c(Object obj) {
            super(1, 0, CashAppPayViewModel.class, obj, "handleValidationResult", "handleValidationResult$oppwa_mobile_6_16_1_release(Lcom/afterpay/android/cashapp/CashAppValidationResponse;)V");
        }

        public final void a(CashAppValidationResponse cashAppValidationResponse) {
            ((CashAppPayViewModel) this.receiver).handleValidationResult$oppwa_mobile_6_16_1_release(cashAppValidationResponse);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CashAppValidationResponse cashAppValidationResponse) {
            a(cashAppValidationResponse);
            return Unit.INSTANCE;
        }
    }

    public CashAppPayViewModel(V savedStateHandle) {
        Intrinsics.d(savedStateHandle, "savedStateHandle");
        this.savedStateHandle = savedStateHandle;
        this._cashAppPayResult = a0.c(CashAppPayResult.Initial.INSTANCE);
        this.currencyMap = z.m(new Pair("USD", CashAppPayCurrency.USD));
        this.shopperResultUrl = "";
        CashAppPayListener cashAppPayListener = new CashAppPayListener() { // from class: com.oppwa.mobile.connect.payment.processor.cashapppay.CashAppPayViewModel$cashAppPayListener$1
            public void cashAppPayStateDidChange(CashAppPayState newState) {
                Intrinsics.d(newState, "newState");
                CashAppPayViewModel.this.cashAppStateChange$oppwa_mobile_6_16_1_release(newState);
            }
        };
        this.cashAppPayListener = cashAppPayListener;
        this.cashAppPayResult = LazyKt.lazy(new a());
        if (b() && f39779g == null) {
            Logger.error("cashApp is null and probably a case of process death.");
            PaymentError cashAppPayError = PaymentError.getCashAppPayError("Transaction state is unknown, request payment status to get the actual state.");
            Intrinsics.c(cashAppPayError, "getCashAppPayError(\"Tran…o get the actual state.\")");
            onCheckoutFailed$oppwa_mobile_6_16_1_release(cashAppPayError);
        }
        CashAppPay cashAppPay = f39779g;
        if (cashAppPay != null) {
            cashAppPay.registerForStateUpdates(cashAppPayListener);
        }
    }

    private final String a(String key) {
        return requireTransaction$oppwa_mobile_6_16_1_release().getBrandSpecificInfo().get(key);
    }

    public final void cashAppStateChange$oppwa_mobile_6_16_1_release(CashAppPayState newState) {
        Intrinsics.d(newState, "newState");
        Logger.info("CashAppPayViewModel", "Cash App Pay request state: " + newState);
        if (Intrinsics.areEqual(newState, CashAppPayState.NotStarted.INSTANCE) ? true : Intrinsics.areEqual(newState, CashAppPayState.CreatingCustomerRequest.INSTANCE) ? true : Intrinsics.areEqual(newState, CashAppPayState.UpdatingCustomerRequest.INSTANCE) ? true : Intrinsics.areEqual(newState, CashAppPayState.RetrievingExistingCustomerRequest.INSTANCE) ? true : Intrinsics.areEqual(newState, CashAppPayState.Refreshing.INSTANCE) ? true : Intrinsics.areEqual(newState, CashAppPayState.PollingTransactionStatus.INSTANCE)) {
            return;
        }
        if (newState instanceof CashAppPayState.Authorizing) {
            ((l0) this._cashAppPayResult).i(CashAppPayResult.Processing.INSTANCE);
            this.savedStateHandle.d(STATUS_EXTRA, "PROCESSING");
            return;
        }
        if (newState instanceof CashAppPayState.ReadyToAuthorize) {
            try {
                CashAppPay cashAppPay = f39779g;
                if (cashAppPay != null) {
                    cashAppPay.authorizeCustomerRequest();
                    return;
                }
                return;
            } catch (CashAppPayIntegrationException e10) {
                String message = e10.getMessage();
                if (message == null) {
                    message = "cashAppPay authorize error";
                }
                PaymentError cashAppPayError = PaymentError.getCashAppPayError(message);
                Intrinsics.c(cashAppPayError, "getCashAppPayError(e.mes…hAppPay authorize error\")");
                onCheckoutFailed$oppwa_mobile_6_16_1_release(cashAppPayError);
                return;
            }
        }
        if (newState instanceof CashAppPayState.Approved) {
            CustomerResponseData responseData = ((CashAppPayState.Approved) newState).getResponseData();
            List grants = responseData.getGrants();
            if (!(grants != null && (grants.isEmpty() ^ true)) || responseData.getCustomerProfile() == null) {
                return;
            }
            validateCashAppOrder$oppwa_mobile_6_16_1_release(responseData);
            return;
        }
        if (Intrinsics.areEqual(newState, CashAppPayState.Declined.INSTANCE)) {
            String a2 = a("failureCallbackUrl");
            if (a2 != null) {
                sendCashAppPayCallback$oppwa_mobile_6_16_1_release(a2);
                return;
            }
            PaymentError cashAppPayError2 = PaymentError.getCashAppPayError("Error getting callback url");
            Intrinsics.c(cashAppPayError2, "getCashAppPayError(\n    …or getting callback url\")");
            onCheckoutFailed$oppwa_mobile_6_16_1_release(cashAppPayError2);
            return;
        }
        if (newState instanceof CashAppPayState.CashAppPayExceptionState) {
            String message2 = ((CashAppPayState.CashAppPayExceptionState) newState).getException().getMessage();
            if (message2 == null) {
                message2 = "cashAppPay exception";
            }
            PaymentError cashAppPayError3 = PaymentError.getCashAppPayError(message2);
            Intrinsics.c(cashAppPayError3, "getCashAppPayError(newSt…: \"cashAppPay exception\")");
            onCheckoutFailed$oppwa_mobile_6_16_1_release(cashAppPayError3);
        }
    }

    public final void deInit$oppwa_mobile_6_16_1_release() {
        CashAppPay cashAppPay = f39779g;
        if (cashAppPay != null) {
            cashAppPay.unregisterFromStateUpdates();
        }
        f39779g = null;
    }

    public final CashAppPay getCashAppPayInstance$oppwa_mobile_6_16_1_release(Connect.ProviderMode providerMode) {
        String payKitClientId;
        Intrinsics.d(providerMode, "providerMode");
        AfterpayEnvironment environment = Afterpay.INSTANCE.getEnvironment();
        if (environment == null || (payKitClientId = environment.getPayKitClientId()) == null) {
            throw b("Error getting AfterPay instance");
        }
        CashAppPay create = providerMode == Connect.ProviderMode.LIVE ? CashAppPayFactory.INSTANCE.create(payKitClientId) : CashAppPayFactory.INSTANCE.createSandbox(payKitClientId);
        f39779g = create;
        return create;
    }

    /* renamed from: getCashAppPayListener$oppwa_mobile_6_16_1_release, reason: from getter */
    public final CashAppPayListener getCashAppPayListener() {
        return this.cashAppPayListener;
    }

    public final j0 getCashAppPayResult() {
        return (j0) this.cashAppPayResult.getValue();
    }

    /* renamed from: getShopperResultUrl$oppwa_mobile_6_16_1_release, reason: from getter */
    public final String getShopperResultUrl() {
        return this.shopperResultUrl;
    }

    public final Transaction getTransaction() {
        return (Transaction) this.savedStateHandle.a(CashAppPayProcessorActivity.TRANSACTION_EXTRA);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleCashAppSignedOrderResult$oppwa_mobile_6_16_1_release(com.afterpay.android.cashapp.CashAppSignOrderResult r7, java.lang.String r8) {
        /*
            r6 = this;
            java.lang.String r0 = "result"
            kotlin.jvm.internal.Intrinsics.d(r7, r0)
            java.lang.String r0 = "currencyCode"
            kotlin.jvm.internal.Intrinsics.d(r8, r0)
            boolean r0 = r7 instanceof com.afterpay.android.cashapp.CashAppSignOrderResult.Success
            if (r0 == 0) goto L6f
            androidx.lifecycle.V r0 = r6.savedStateHandle
            com.afterpay.android.cashapp.CashAppSignOrderResult$Success r7 = (com.afterpay.android.cashapp.CashAppSignOrderResult.Success) r7
            com.afterpay.android.cashapp.AfterpayCashApp r1 = r7.getResponse()
            java.lang.String r1 = r1.getJwt()
            java.lang.String r2 = "com.oppwa.mobile.connect.payment.processor.cashapppay.token"
            r0.d(r2, r1)
            java.util.Map<java.lang.String, app.cash.paykit.core.models.sdk.CashAppPayCurrency> r0 = r6.currencyMap
            java.lang.Object r0 = r0.get(r8)
            app.cash.paykit.core.models.sdk.CashAppPayCurrency r0 = (app.cash.paykit.core.models.sdk.CashAppPayCurrency) r0
            if (r0 == 0) goto L59
            app.cash.paykit.core.models.sdk.CashAppPayPaymentAction$OneTimeAction r1 = new app.cash.paykit.core.models.sdk.CashAppPayPaymentAction$OneTimeAction
            com.afterpay.android.cashapp.AfterpayCashApp r2 = r7.getResponse()
            double r2 = r2.getAmount()
            r4 = 100
            double r4 = (double) r4
            double r2 = r2 * r4
            int r2 = (int) r2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            com.afterpay.android.cashapp.AfterpayCashApp r3 = r7.getResponse()
            java.lang.String r3 = r3.getMerchantId()
            r1.<init>(r0, r2, r3)
            app.cash.paykit.core.CashAppPay r0 = com.oppwa.mobile.connect.payment.processor.cashapppay.CashAppPayViewModel.f39779g
            if (r0 == 0) goto L59
            com.afterpay.android.cashapp.AfterpayCashApp r7 = r7.getResponse()
            java.lang.String r7 = r7.getRedirectUri()
            r0.createCustomerRequest(r1, r7)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            goto L5a
        L59:
            r7 = 0
        L5a:
            if (r7 != 0) goto L7e
            java.lang.String r7 = "Currency is not supported: "
            java.lang.String r7 = r7.concat(r8)
            com.oppwa.mobile.connect.exception.PaymentError r7 = com.oppwa.mobile.connect.exception.PaymentError.getCashAppPayError(r7)
            java.lang.String r8 = "getCashAppPayError(\n    …cyCode\"\n                )"
            kotlin.jvm.internal.Intrinsics.c(r7, r8)
            r6.onCheckoutFailed$oppwa_mobile_6_16_1_release(r7)
            return
        L6f:
            boolean r7 = r7 instanceof com.afterpay.android.cashapp.CashAppSignOrderResult.Failure
            if (r7 == 0) goto L7e
            java.lang.String r7 = "failureCallbackUrl"
            java.lang.String r7 = r6.a(r7)
            if (r7 == 0) goto L7e
            r6.sendCashAppPayCallback$oppwa_mobile_6_16_1_release(r7)
        L7e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oppwa.mobile.connect.payment.processor.cashapppay.CashAppPayViewModel.handleCashAppSignedOrderResult$oppwa_mobile_6_16_1_release(com.afterpay.android.cashapp.CashAppSignOrderResult, java.lang.String):void");
    }

    public final void handleValidationResult$oppwa_mobile_6_16_1_release(CashAppValidationResponse cashAppValidationResponse) {
        Logger.info("Cash App Pay validation response: " + cashAppValidationResponse);
        String a2 = cashAppValidationResponse instanceof CashAppValidationResponse.Success ? a("callbackUrl") : a("failureCallbackUrl");
        if (a2 != null) {
            sendCashAppPayCallback$oppwa_mobile_6_16_1_release(a2);
            return;
        }
        PaymentError cashAppPayError = PaymentError.getCashAppPayError("Error getting callback url");
        Intrinsics.c(cashAppPayError, "getCashAppPayError(\n    …or getting callback url\")");
        onCheckoutFailed$oppwa_mobile_6_16_1_release(cashAppPayError);
    }

    public final void initCashAppPay() {
        try {
            if (shouldInitialize$oppwa_mobile_6_16_1_release()) {
                this.savedStateHandle.d(IS_INITIALIZED, Boolean.TRUE);
                String a2 = a("clientToken");
                String a10 = a("callbackUrl");
                String a11 = a("failureCallbackUrl");
                if (a2 == null || a2.length() == 0 || a10 == null || a10.length() == 0 || a11 == null || a11.length() == 0) {
                    throw b("CashAppPay payments params are invalid.");
                }
                PaymentParams paymentParams = requireTransaction$oppwa_mobile_6_16_1_release().getPaymentParams();
                CashAppPayPaymentParams cashAppPayPaymentParams = paymentParams instanceof CashAppPayPaymentParams ? (CashAppPayPaymentParams) paymentParams : null;
                if (cashAppPayPaymentParams == null) {
                    throw b("CashAppPayPaymentParams is null.");
                }
                CashAppPayConfig cashAppPayConfig = cashAppPayPaymentParams.getCashAppPayConfig();
                if (cashAppPayConfig == null) {
                    throw b("CashAppPayConfig is null.");
                }
                String shopperResultUrl = cashAppPayPaymentParams.getShopperResultUrl();
                if (shopperResultUrl == null) {
                    throw b("Shopper result url is null.");
                }
                this.shopperResultUrl = shopperResultUrl;
                Connect.ProviderMode providerMode = requireTransaction$oppwa_mobile_6_16_1_release().getPaymentParams().getProviderMode();
                Intrinsics.c(providerMode, "requireTransaction().paymentParams.providerMode");
                setAfterpayPacificConfig$oppwa_mobile_6_16_1_release(cashAppPayConfig, providerMode);
                Connect.ProviderMode providerMode2 = requireTransaction$oppwa_mobile_6_16_1_release().getPaymentParams().getProviderMode();
                Intrinsics.c(providerMode2, "requireTransaction().paymentParams.providerMode");
                String currencyCode = cashAppPayConfig.getCurrencyCode();
                Intrinsics.c(currencyCode, "config.currencyCode");
                startCashAppPay$oppwa_mobile_6_16_1_release(a2, providerMode2, currencyCode);
            }
        } catch (PaymentException e10) {
            PaymentError error = e10.getError();
            Intrinsics.c(error, "e.error");
            onCheckoutFailed$oppwa_mobile_6_16_1_release(error);
        }
    }

    public final boolean isStatusProcessing() {
        String str = (String) this.savedStateHandle.a(STATUS_EXTRA);
        if (str != null) {
            return Intrinsics.areEqual(str, "PROCESSING");
        }
        return false;
    }

    public final void onCheckoutFailed$oppwa_mobile_6_16_1_release(PaymentError paymentError) {
        Intrinsics.d(paymentError, "paymentError");
        InterfaceC3432T interfaceC3432T = this._cashAppPayResult;
        CashAppPayResult.CashAppPayFailed cashAppPayFailed = new CashAppPayResult.CashAppPayFailed(getTransaction(), paymentError);
        l0 l0Var = (l0) interfaceC3432T;
        l0Var.getClass();
        l0Var.j(null, cashAppPayFailed);
        deInit$oppwa_mobile_6_16_1_release();
    }

    public final void onCheckoutSuccess$oppwa_mobile_6_16_1_release() {
        InterfaceC3432T interfaceC3432T = this._cashAppPayResult;
        CashAppPayResult.CashAppPaySuccess cashAppPaySuccess = new CashAppPayResult.CashAppPaySuccess(requireTransaction$oppwa_mobile_6_16_1_release());
        l0 l0Var = (l0) interfaceC3432T;
        l0Var.getClass();
        l0Var.j(null, cashAppPaySuccess);
        deInit$oppwa_mobile_6_16_1_release();
    }

    public final Transaction requireTransaction$oppwa_mobile_6_16_1_release() throws PaymentException {
        Transaction transaction = (Transaction) this.savedStateHandle.a(CashAppPayProcessorActivity.TRANSACTION_EXTRA);
        if (transaction != null) {
            return transaction;
        }
        throw new PaymentException(PaymentError.getCashAppPayError("Transaction is null"));
    }

    public final void sendCashAppPayCallback$oppwa_mobile_6_16_1_release(String callbackUrl) throws PaymentException {
        Intrinsics.d(callbackUrl, "callbackUrl");
        new Thread(new p(23, callbackUrl, this)).start();
    }

    public final void setAfterpayPacificConfig$oppwa_mobile_6_16_1_release(CashAppPayConfig config, Connect.ProviderMode providerMode) throws PaymentException {
        Intrinsics.d(config, "config");
        Intrinsics.d(providerMode, "providerMode");
        AfterpayEnvironment afterpayEnvironment = providerMode == Connect.ProviderMode.LIVE ? AfterpayEnvironment.PRODUCTION : AfterpayEnvironment.SANDBOX;
        try {
            String minimumAmount = config.getMinimumAmount();
            String maximumAmount = config.getMaximumAmount();
            Intrinsics.c(maximumAmount, "config.maximumAmount");
            String currencyCode = config.getCurrencyCode();
            Intrinsics.c(currencyCode, "config.currencyCode");
            Locale locale = config.getLocale();
            Intrinsics.c(locale, "config.locale");
            Afterpay.setConfiguration(minimumAmount, maximumAmount, currencyCode, locale, afterpayEnvironment, config.getConsumerLocale());
        } catch (Exception e10) {
            throw new PaymentException(PaymentError.getUnexpectedExceptionError(e10));
        }
    }

    public final void setShopperResultUrl$oppwa_mobile_6_16_1_release(String str) {
        Intrinsics.d(str, "<set-?>");
        this.shopperResultUrl = str;
    }

    public final boolean shouldInitialize$oppwa_mobile_6_16_1_release() {
        if (b()) {
            return false;
        }
        if (kotlin.text.p.e1(requireTransaction$oppwa_mobile_6_16_1_release().getPaymentParams().getPaymentBrand(), CheckoutConstants.PaymentBrands.CASH_APP_PAY, true)) {
            return true;
        }
        InterfaceC3432T interfaceC3432T = this._cashAppPayResult;
        CashAppPayResult.CashAppPayFailed cashAppPayFailed = new CashAppPayResult.CashAppPayFailed(requireTransaction$oppwa_mobile_6_16_1_release(), new PaymentError(ErrorCode.ERROR_CODE_UNEXPECTED_EXCEPTION, "This can only be invoked for CashAppPay"));
        l0 l0Var = (l0) interfaceC3432T;
        l0Var.getClass();
        l0Var.j(null, cashAppPayFailed);
        return false;
    }

    public final void startCashAppPay$oppwa_mobile_6_16_1_release(String token, Connect.ProviderMode providerMode, String currencyCode) throws PaymentException {
        Intrinsics.d(token, "token");
        Intrinsics.d(providerMode, "providerMode");
        Intrinsics.d(currencyCode, "currencyCode");
        CashAppPay cashAppPayInstance$oppwa_mobile_6_16_1_release = getCashAppPayInstance$oppwa_mobile_6_16_1_release(providerMode);
        f39779g = cashAppPayInstance$oppwa_mobile_6_16_1_release;
        if (cashAppPayInstance$oppwa_mobile_6_16_1_release != null) {
            cashAppPayInstance$oppwa_mobile_6_16_1_release.registerForStateUpdates(this.cashAppPayListener);
        }
        Afterpay.signCashAppOrderTokenAsync(token, new b(currencyCode));
    }

    public final void validateCashAppOrder$oppwa_mobile_6_16_1_release(CustomerResponseData response) {
        Unit unit;
        Intrinsics.d(response, "response");
        String a2 = a();
        if (a2 != null) {
            String id2 = response.getId();
            List grants = response.getGrants();
            Intrinsics.checkNotNull(grants);
            Afterpay.validateCashAppOrder(a2, id2, ((Grant) grants.get(0)).getId(), new c(this));
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            PaymentError cashAppPayError = PaymentError.getCashAppPayError("Error getting cashApp token");
            Intrinsics.c(cashAppPayError, "getCashAppPayError(\n    …r getting cashApp token\")");
            onCheckoutFailed$oppwa_mobile_6_16_1_release(cashAppPayError);
        }
    }

    private final String a() {
        return (String) this.savedStateHandle.a(TOKEN_EXTRA);
    }

    private final boolean b() {
        Boolean bool = (Boolean) this.savedStateHandle.a(IS_INITIALIZED);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(String callbackUrl, CashAppPayViewModel this$0) {
        Intrinsics.d(callbackUrl, "$callbackUrl");
        Intrinsics.d(this$0, "this$0");
        Boolean sendCallbackRequestToPaypipe = HttpUtils.sendCallbackRequestToPaypipe(callbackUrl, this$0.shopperResultUrl);
        Intrinsics.c(sendCallbackRequestToPaypipe, "sendCallbackRequestToPay…ackUrl, shopperResultUrl)");
        if (!sendCallbackRequestToPaypipe.booleanValue()) {
            this$0.onCheckoutFailed$oppwa_mobile_6_16_1_release(new PaymentError(ErrorCode.ERROR_CODE_CASH_APP_PAY, "Error sending request to: ".concat(callbackUrl)));
        } else {
            this$0.onCheckoutSuccess$oppwa_mobile_6_16_1_release();
        }
    }

    private final PaymentException b(String error) {
        return new PaymentException(PaymentError.getCashAppPayError(error));
    }
}
