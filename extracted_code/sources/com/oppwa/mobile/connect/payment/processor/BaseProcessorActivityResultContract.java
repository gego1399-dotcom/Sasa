package com.oppwa.mobile.connect.payment.processor;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.provider.Transaction;
import com.oppwa.mobile.connect.utils.Extensions;
import j.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b \u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\bJ\u0013\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/oppwa/mobile/connect/payment/processor/BaseProcessorActivityResultContract;", "Lj/b;", "Lcom/oppwa/mobile/connect/provider/Transaction;", "Lcom/oppwa/mobile/connect/payment/processor/ProcessorActivityResult;", "<init>", "()V", "", "getTransactionExtraKey", "()Ljava/lang/String;", "getPaymentErrorExtraKey", "Ljava/lang/Class;", "getActivityClass", "()Ljava/lang/Class;", "Landroid/content/Context;", "context", "input", "Landroid/content/Intent;", "createIntent", "(Landroid/content/Context;Lcom/oppwa/mobile/connect/provider/Transaction;)Landroid/content/Intent;", "", "resultCode", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "parseResult", "(ILandroid/content/Intent;)Lcom/oppwa/mobile/connect/payment/processor/ProcessorActivityResult;", "oppwa.mobile-6.16.1_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes4.dex */
public abstract class BaseProcessorActivityResultContract extends b {
    public abstract Class<?> getActivityClass();

    public abstract String getPaymentErrorExtraKey();

    public abstract String getTransactionExtraKey();

    @Override // j.b
    public Intent createIntent(Context context, Transaction input) {
        Intrinsics.d(context, "context");
        Intrinsics.d(input, "input");
        Intent intent = new Intent(context, getActivityClass());
        intent.putExtra(getTransactionExtraKey(), input);
        return intent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.os.Parcelable] */
    @Override // j.b
    public ProcessorActivityResult parseResult(int resultCode, Intent intent) {
        Transaction transaction;
        Object obj;
        Object obj2;
        if (intent != null) {
            Extensions extensions = Extensions.INSTANCE;
            String transactionExtraKey = getTransactionExtraKey();
            if (Build.VERSION.SDK_INT >= 33) {
                obj2 = intent.getParcelableExtra(transactionExtraKey, Transaction.class);
            } else {
                Object parcelableExtra = intent.getParcelableExtra(transactionExtraKey);
                if (!(parcelableExtra instanceof Transaction)) {
                    parcelableExtra = null;
                }
                obj2 = (Transaction) parcelableExtra;
            }
            transaction = (Transaction) obj2;
        } else {
            transaction = null;
        }
        if (intent != null) {
            Extensions extensions2 = Extensions.INSTANCE;
            String paymentErrorExtraKey = getPaymentErrorExtraKey();
            if (Build.VERSION.SDK_INT >= 33) {
                obj = intent.getParcelableExtra(paymentErrorExtraKey, PaymentError.class);
            } else {
                ?? parcelableExtra2 = intent.getParcelableExtra(paymentErrorExtraKey);
                obj = parcelableExtra2 instanceof PaymentError ? parcelableExtra2 : null;
            }
            r1 = (PaymentError) obj;
        }
        return new ProcessorActivityResult(transaction, r1);
    }
}
