package com.oppwa.mobile.connect.payment.processor.cashapppay;

import A2.k;
import Bj.h;
import Cj.e;
import Cj.i;
import Em.X;
import Rj.InterfaceC0848d;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import androidx.lifecycle.g0;
import androidx.lifecycle.i0;
import androidx.lifecycle.m0;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.payment.processor.cashapppay.CashAppPayViewModel;
import com.oppwa.mobile.connect.provider.Transaction;
import com.oppwa.mobile.connect.provider.TransactionType;
import com.oppwa.mobile.connect.utils.Extensions;
import com.oppwa.mobile.connect.utils.LibraryHelper;
import com.oppwa.mobile.connect.utils.Logger;
import com.shakebugs.shake.internal.domain.models.SystemEvent;
import dl.G;
import dl.J;
import e.y;
import gl.InterfaceC3448j;
import gl.j0;
import io.sentry.SentryEvent;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import l.AbstractActivityC4104k;
import t2.AbstractC4845c;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 22\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\fH\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0001¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0017\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\fH\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u000f\u0010\u001a\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001a\u0010\u0003J!\u0010!\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0001¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bH\u0001¢\u0006\u0004\b\"\u0010#R\"\u0010*\u001a\u00020\f8\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u000e\"\u0004\b(\u0010)R\"\u0010,\u001a\u00020+8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/oppwa/mobile/connect/payment/processor/cashapppay/CashAppPayProcessorActivity;", "Ll/k;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", SystemEvent.STATE_APP_LAUNCHED, "(Landroid/os/Bundle;)V", SystemEvent.STATE_FOREGROUND, "checkForDeepLinkIntent$oppwa_mobile_6_16_1_release", "checkForDeepLinkIntent", "", "isStatusProcessing$oppwa_mobile_6_16_1_release", "()Z", "isStatusProcessing", "Landroid/content/Intent;", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "onNewIntent", "(Landroid/content/Intent;)V", "handleOnNewIntent$oppwa_mobile_6_16_1_release", "handleOnNewIntent", "handleBackPressed$oppwa_mobile_6_16_1_release", "handleBackPressed", "isCashAppAvailable$oppwa_mobile_6_16_1_release", "isCashAppAvailable", "onStart", "Lcom/oppwa/mobile/connect/provider/Transaction;", SentryEvent.JsonKeys.TRANSACTION, "Lcom/oppwa/mobile/connect/exception/PaymentError;", UiComponentContainer.RESULT_ERROR, "onError$oppwa_mobile_6_16_1_release", "(Lcom/oppwa/mobile/connect/provider/Transaction;Lcom/oppwa/mobile/connect/exception/PaymentError;)V", "onError", "onComplete$oppwa_mobile_6_16_1_release", "(Lcom/oppwa/mobile/connect/provider/Transaction;)V", "onComplete", "a", "Z", "isDeepLinkIntentReceived$oppwa_mobile_6_16_1_release", "setDeepLinkIntentReceived$oppwa_mobile_6_16_1_release", "(Z)V", "isDeepLinkIntentReceived", "Lcom/oppwa/mobile/connect/payment/processor/cashapppay/CashAppPayViewModel;", "cashAppPayViewModel", "Lcom/oppwa/mobile/connect/payment/processor/cashapppay/CashAppPayViewModel;", "getCashAppPayViewModel$oppwa_mobile_6_16_1_release", "()Lcom/oppwa/mobile/connect/payment/processor/cashapppay/CashAppPayViewModel;", "setCashAppPayViewModel$oppwa_mobile_6_16_1_release", "(Lcom/oppwa/mobile/connect/payment/processor/cashapppay/CashAppPayViewModel;)V", "Companion", "oppwa.mobile-6.16.1_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes4.dex */
public final class CashAppPayProcessorActivity extends AbstractActivityC4104k {
    public static final String ERROR_EXTRA = "com.oppwa.mobile.connect.payment.processor.cashapppay.error";
    public static final int RESULT_ERROR = 1002;
    public static final String TRANSACTION_EXTRA = "com.oppwa.mobile.connect.payment.processor.cashapppay.transaction";

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    private boolean isDeepLinkIntentReceived;
    public CashAppPayViewModel cashAppPayViewModel;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ldl/G;", "", "<anonymous>", "(Ldl/G;)V"}, k = 3, mv = {1, 7, 1})
    @e(c = "com.oppwa.mobile.connect.payment.processor.cashapppay.CashAppPayProcessorActivity$onStart$1", f = "CashAppPayProcessorActivity.kt", l = {117}, m = "invokeSuspend")
    public static final class a extends i implements Function2 {

        /* renamed from: a, reason: collision with root package name */
        int f39775a;

        @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/oppwa/mobile/connect/payment/processor/cashapppay/CashAppPayViewModel$CashAppPayResult;", "it", "", "a", "(Lcom/oppwa/mobile/connect/payment/processor/cashapppay/CashAppPayViewModel$CashAppPayResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 7, 1})
        /* renamed from: com.oppwa.mobile.connect.payment.processor.cashapppay.CashAppPayProcessorActivity$a$a, reason: collision with other inner class name */
        public static final class C0012a<T> implements InterfaceC3448j {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ CashAppPayProcessorActivity f39777a;

            public C0012a(CashAppPayProcessorActivity cashAppPayProcessorActivity) {
                this.f39777a = cashAppPayProcessorActivity;
            }

            @Override // gl.InterfaceC3448j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(CashAppPayViewModel.CashAppPayResult cashAppPayResult, Continuation<? super Unit> continuation) {
                if (cashAppPayResult instanceof CashAppPayViewModel.CashAppPayResult.CashAppPaySuccess) {
                    this.f39777a.onComplete$oppwa_mobile_6_16_1_release(((CashAppPayViewModel.CashAppPayResult.CashAppPaySuccess) cashAppPayResult).getTransaction());
                } else if (cashAppPayResult instanceof CashAppPayViewModel.CashAppPayResult.CashAppPayFailed) {
                    CashAppPayViewModel.CashAppPayResult.CashAppPayFailed cashAppPayFailed = (CashAppPayViewModel.CashAppPayResult.CashAppPayFailed) cashAppPayResult;
                    this.f39777a.onError$oppwa_mobile_6_16_1_release(cashAppPayFailed.getTransaction(), cashAppPayFailed.getError());
                } else if (!Intrinsics.areEqual(cashAppPayResult, CashAppPayViewModel.CashAppPayResult.Initial.INSTANCE)) {
                    Intrinsics.areEqual(cashAppPayResult, CashAppPayViewModel.CashAppPayResult.Processing.INSTANCE);
                }
                return Unit.INSTANCE;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(G g8, Continuation<? super Unit> continuation) {
            return ((a) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // Cj.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CashAppPayProcessorActivity.this.new a(continuation);
        }

        @Override // Cj.a
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
            int i10 = this.f39775a;
            if (i10 == 0) {
                ResultKt.a(obj);
                j0 cashAppPayResult = CashAppPayProcessorActivity.this.getCashAppPayViewModel$oppwa_mobile_6_16_1_release().getCashAppPayResult();
                C0012a c0012a = new C0012a(CashAppPayProcessorActivity.this);
                this.f39775a = 1;
                if (cashAppPayResult.collect(c0012a, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.a(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    public final void checkForDeepLinkIntent$oppwa_mobile_6_16_1_release() {
        if (isStatusProcessing$oppwa_mobile_6_16_1_release() && !this.isDeepLinkIntentReceived) {
            Transaction transaction = getCashAppPayViewModel$oppwa_mobile_6_16_1_release().getTransaction();
            PaymentError cashAppPayError = PaymentError.getCashAppPayError("Transaction state is unknown, request payment status to get the actual state.");
            Intrinsics.c(cashAppPayError, "getCashAppPayError(\n    …state.\"\n                )");
            onError$oppwa_mobile_6_16_1_release(transaction, cashAppPayError);
        }
    }

    public final CashAppPayViewModel getCashAppPayViewModel$oppwa_mobile_6_16_1_release() {
        CashAppPayViewModel cashAppPayViewModel = this.cashAppPayViewModel;
        if (cashAppPayViewModel != null) {
            return cashAppPayViewModel;
        }
        Intrinsics.k("cashAppPayViewModel");
        throw null;
    }

    public final void handleBackPressed$oppwa_mobile_6_16_1_release() {
        getOnBackPressedDispatcher().a(this, new y() { // from class: com.oppwa.mobile.connect.payment.processor.cashapppay.CashAppPayProcessorActivity$handleBackPressed$1
            {
                super(true);
            }

            @Override // e.y
            public void handleOnBackPressed() {
                CashAppPayProcessorActivity cashAppPayProcessorActivity = CashAppPayProcessorActivity.this;
                Transaction transaction = cashAppPayProcessorActivity.getCashAppPayViewModel$oppwa_mobile_6_16_1_release().getTransaction();
                PaymentError cashAppPayError = PaymentError.getCashAppPayError("Transaction state is unknown, request payment status to get the actual state.");
                Intrinsics.c(cashAppPayError, "getCashAppPayError(\n    …e.\"\n                    )");
                cashAppPayProcessorActivity.onError$oppwa_mobile_6_16_1_release(transaction, cashAppPayError);
            }
        });
    }

    public final void handleOnNewIntent$oppwa_mobile_6_16_1_release(Intent intent) {
        this.isDeepLinkIntentReceived = Intrinsics.areEqual(getString(R.string.oppwa_scheme), intent != null ? intent.getScheme() : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.os.Parcelable] */
    public final boolean isCashAppAvailable$oppwa_mobile_6_16_1_release() {
        Object obj;
        if (LibraryHelper.isCashAppPayAvailable && LibraryHelper.isAfterpayPacificAvailable) {
            return true;
        }
        Intent intent = getIntent();
        if (intent != null) {
            Extensions extensions = Extensions.INSTANCE;
            if (Build.VERSION.SDK_INT >= 33) {
                obj = intent.getParcelableExtra(TRANSACTION_EXTRA, Transaction.class);
            } else {
                ?? parcelableExtra = intent.getParcelableExtra(TRANSACTION_EXTRA);
                obj = parcelableExtra instanceof Transaction ? parcelableExtra : null;
            }
            r1 = (Transaction) obj;
        }
        PaymentError cashAppPayError = PaymentError.getCashAppPayError("The 'com.afterpay:afterpay-android' and 'app.cash.paykit:core' dependencies are required to use Cash App Pay");
        Intrinsics.c(cashAppPayError, "getCashAppPayError(\"The …red to use Cash App Pay\")");
        onError$oppwa_mobile_6_16_1_release(r1, cashAppPayError);
        return false;
    }

    /* renamed from: isDeepLinkIntentReceived$oppwa_mobile_6_16_1_release, reason: from getter */
    public final boolean getIsDeepLinkIntentReceived() {
        return this.isDeepLinkIntentReceived;
    }

    public final boolean isStatusProcessing$oppwa_mobile_6_16_1_release() {
        return Intrinsics.areEqual((CashAppPayViewModel.CashAppPayResult) getCashAppPayViewModel$oppwa_mobile_6_16_1_release().getCashAppPayResult().getValue(), CashAppPayViewModel.CashAppPayResult.Initial.INSTANCE) ? getCashAppPayViewModel$oppwa_mobile_6_16_1_release().isStatusProcessing() : Intrinsics.areEqual(getCashAppPayViewModel$oppwa_mobile_6_16_1_release().getCashAppPayResult().getValue(), CashAppPayViewModel.CashAppPayResult.Processing.INSTANCE);
    }

    public final void onComplete$oppwa_mobile_6_16_1_release(Transaction transaction) {
        Intrinsics.d(transaction, "transaction");
        transaction.setTransactionType(TransactionType.SYNC);
        Logger.sendLogs();
        Intent intent = new Intent();
        intent.putExtra(TRANSACTION_EXTRA, transaction);
        setResult(-1, intent);
        finish();
    }

    @Override // androidx.fragment.app.N, e.n, E1.AbstractActivityC0268h, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (isCashAppAvailable$oppwa_mobile_6_16_1_release()) {
            m0 store = getViewModelStore();
            i0 factory = getDefaultViewModelProviderFactory();
            AbstractC4845c defaultCreationExtras = getDefaultViewModelCreationExtras();
            Intrinsics.d(store, "store");
            Intrinsics.d(factory, "factory");
            Intrinsics.d(defaultCreationExtras, "defaultCreationExtras");
            X x10 = new X(store, factory, defaultCreationExtras);
            InterfaceC0848d D10 = k.D(CashAppPayViewModel.class);
            String u = D10.u();
            if (u == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            setCashAppPayViewModel$oppwa_mobile_6_16_1_release((CashAppPayViewModel) x10.h(D10, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(u)));
            getCashAppPayViewModel$oppwa_mobile_6_16_1_release().initCashAppPay();
            handleBackPressed$oppwa_mobile_6_16_1_release();
        }
    }

    public final void onError$oppwa_mobile_6_16_1_release(Transaction transaction, PaymentError error) {
        Intrinsics.d(error, "error");
        if (transaction != null) {
            transaction.setTransactionType(TransactionType.SYNC);
        }
        Logger.error(error.getErrorCode() + " - " + error.getErrorMessage());
        Logger.sendLogs();
        Intent intent = new Intent();
        intent.putExtra(TRANSACTION_EXTRA, transaction);
        intent.putExtra(ERROR_EXTRA, error);
        setResult(1002, intent);
        finish();
    }

    @Override // e.n, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        handleOnNewIntent$oppwa_mobile_6_16_1_release(intent);
    }

    @Override // androidx.fragment.app.N, android.app.Activity
    public void onResume() {
        super.onResume();
        checkForDeepLinkIntent$oppwa_mobile_6_16_1_release();
    }

    @Override // l.AbstractActivityC4104k, androidx.fragment.app.N, android.app.Activity
    public void onStart() {
        super.onStart();
        J.x(g0.d(this), null, null, new a(null), 3);
    }

    public final void setCashAppPayViewModel$oppwa_mobile_6_16_1_release(CashAppPayViewModel cashAppPayViewModel) {
        Intrinsics.d(cashAppPayViewModel, "<set-?>");
        this.cashAppPayViewModel = cashAppPayViewModel;
    }

    public final void setDeepLinkIntentReceived$oppwa_mobile_6_16_1_release(boolean z5) {
        this.isDeepLinkIntentReceived = z5;
    }
}
