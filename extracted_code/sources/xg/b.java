package Xg;

import A.B;
import Sh.q;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.payment.card.CardPaymentParams;
import com.oppwa.mobile.connect.payment.token.TokenPaymentParams;
import com.oppwa.mobile.connect.provider.Connect;
import com.oppwa.mobile.connect.provider.ITransactionListener;
import com.oppwa.mobile.connect.provider.OppPaymentProvider;
import com.oppwa.mobile.connect.provider.ThreeDSWorkflowListener;
import com.oppwa.mobile.connect.provider.Transaction;
import com.oppwa.mobile.connect.provider.TransactionType;
import com.oppwa.mobile.connect.provider.threeds.v2.model.ThreeDSConfig;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006B\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LXg/b;", "LOh/b;", "Lio/flutter/plugin/common/d;", "Lcom/oppwa/mobile/connect/provider/ITransactionListener;", "LPh/a;", "LSh/q;", "Lcom/oppwa/mobile/connect/provider/ThreeDSWorkflowListener;", "<init>", "()V", "hyper_pay_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class b implements Oh.b, d, ITransactionListener, Ph.a, q, ThreeDSWorkflowListener {

    /* renamed from: a, reason: collision with root package name */
    public MethodChannel f18353a;

    /* renamed from: b, reason: collision with root package name */
    public Context f18354b;

    /* renamed from: c, reason: collision with root package name */
    public OppPaymentProvider f18355c;

    /* renamed from: d, reason: collision with root package name */
    public io.flutter.plugin.common.a f18356d;

    /* renamed from: e, reason: collision with root package name */
    public ActivityPluginBinding f18357e;

    /* renamed from: f, reason: collision with root package name */
    public Activity f18358f;

    @Override // Ph.a
    public final void onAttachedToActivity(ActivityPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        this.f18357e = binding;
        Activity activity = binding.getActivity();
        Intrinsics.c(activity, "getActivity(...)");
        this.f18358f = activity;
        binding.c(this);
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.d(flutterPluginBinding, "flutterPluginBinding");
        Context context = flutterPluginBinding.f47276a;
        Intrinsics.c(context, "getApplicationContext(...)");
        this.f18354b = context;
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.f47278c, "hyper_pay");
        this.f18353a = methodChannel;
        methodChannel.b(this);
    }

    @Override // Ph.a
    public final void onDetachedFromActivity() {
        ActivityPluginBinding activityPluginBinding = this.f18357e;
        if (activityPluginBinding != null) {
            activityPluginBinding.f(this);
        }
        this.f18357e = null;
    }

    @Override // Ph.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        MethodChannel methodChannel = this.f18353a;
        if (methodChannel != null) {
            methodChannel.b(null);
        } else {
            Intrinsics.k("channel");
            throw null;
        }
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall call, MethodChannel.Result result) {
        Intrinsics.d(call, "call");
        Object obj = call.f47338b;
        io.flutter.plugin.common.a aVar = (io.flutter.plugin.common.a) result;
        this.f18356d = aVar;
        String str = call.f47337a;
        if (!Intrinsics.areEqual(str, "initiateNewCardPayment")) {
            if (!Intrinsics.areEqual(str, "initiateSavedCardPayment")) {
                aVar.notImplemented();
                return;
            }
            HashMap hashMap = obj instanceof HashMap ? (HashMap) obj : null;
            if (hashMap == null) {
                aVar.error("invalidArgument", "Expected a HashMap", null);
                return;
            }
            ArrayList arrayList = new ArrayList();
            Object obj2 = hashMap.get("checkoutId");
            String str2 = obj2 instanceof String ? (String) obj2 : null;
            if (str2 == null) {
                arrayList.add("checkoutId");
            }
            Object obj3 = hashMap.get("tokenId");
            String str3 = obj3 instanceof String ? (String) obj3 : null;
            if (str3 == null) {
                arrayList.add("tokenId");
            }
            Object obj4 = hashMap.get("env");
            String str4 = obj4 instanceof String ? (String) obj4 : null;
            if (str4 == null) {
                arrayList.add("env");
            }
            Object obj5 = hashMap.get("cardBrand");
            String str5 = obj5 instanceof String ? (String) obj5 : null;
            if (str5 == null) {
                arrayList.add("cardBrand");
            }
            if (!arrayList.isEmpty()) {
                aVar.error("invalidArgument", B.m("Issues found: ", CollectionsKt.T(arrayList, ", ", null, null, null, 62), " are missing"), null);
                return;
            }
            try {
                Intrinsics.checkNotNull(str2);
                Intrinsics.checkNotNull(str3);
                Intrinsics.checkNotNull(str5);
                String upperCase = str5.toUpperCase(Locale.ROOT);
                Intrinsics.c(upperCase, "toUpperCase(...)");
                TokenPaymentParams tokenPaymentParams = new TokenPaymentParams(str2, str3, upperCase);
                Context context = this.f18354b;
                if (context == null) {
                    Intrinsics.k("context");
                    throw null;
                }
                Intrinsics.checkNotNull(str4);
                OppPaymentProvider oppPaymentProvider = new OppPaymentProvider(context, Intrinsics.areEqual(str4, "prod") ? Connect.ProviderMode.LIVE : Connect.ProviderMode.TEST);
                this.f18355c = oppPaymentProvider;
                final int i10 = 0;
                oppPaymentProvider.setThreeDSWorkflowListener(new ThreeDSWorkflowListener(this) { // from class: Xg.a

                    /* renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ b f18352b;

                    {
                        this.f18352b = this;
                    }

                    @Override // com.oppwa.mobile.connect.provider.ThreeDSWorkflowListener
                    public final Activity onThreeDSChallengeRequired() {
                        switch (i10) {
                            case 0:
                                Activity activity = this.f18352b.f18358f;
                                if (activity != null) {
                                    return activity;
                                }
                                Intrinsics.k("activity");
                                throw null;
                            default:
                                Activity activity2 = this.f18352b.f18358f;
                                if (activity2 != null) {
                                    return activity2;
                                }
                                Intrinsics.k("activity");
                                throw null;
                        }
                    }
                });
                tokenPaymentParams.setShopperResultUrl("com.talabat.hyperpay://THANKYOU");
                Transaction transaction = new Transaction(tokenPaymentParams);
                OppPaymentProvider oppPaymentProvider2 = this.f18355c;
                if (oppPaymentProvider2 != null) {
                    oppPaymentProvider2.submitTransaction(transaction, this);
                    return;
                } else {
                    Intrinsics.k("provider");
                    throw null;
                }
            } catch (Exception e10) {
                aVar.error("hyperPayException", e10.getMessage(), null);
                return;
            }
        }
        HashMap hashMap2 = obj instanceof HashMap ? (HashMap) obj : null;
        if (hashMap2 == null) {
            aVar.error("invalidArgument", "Expected a HashMap", null);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Object obj6 = hashMap2.get("number");
        String str6 = obj6 instanceof String ? (String) obj6 : null;
        if (str6 == null) {
            arrayList2.add("number");
        }
        Object obj7 = hashMap2.get("checkoutId");
        String str7 = obj7 instanceof String ? (String) obj7 : null;
        if (str7 == null) {
            arrayList2.add("checkoutId");
        }
        Object obj8 = hashMap2.get("expiryMonth");
        String str8 = obj8 instanceof String ? (String) obj8 : null;
        if (str8 == null) {
            arrayList2.add("expiryMonth");
        }
        Object obj9 = hashMap2.get("expiryYear");
        String str9 = obj9 instanceof String ? (String) obj9 : null;
        if (str9 == null) {
            arrayList2.add("expiryYear");
        }
        Object obj10 = hashMap2.get("cvv");
        String str10 = obj10 instanceof String ? (String) obj10 : null;
        if (str10 == null) {
            arrayList2.add("cvv");
        }
        Object obj11 = hashMap2.get("env");
        String str11 = obj11 instanceof String ? (String) obj11 : null;
        if (str11 == null) {
            arrayList2.add("env");
        }
        Object obj12 = hashMap2.get("keepCard");
        Boolean bool = obj12 instanceof Boolean ? (Boolean) obj12 : null;
        if (bool == null) {
            arrayList2.add("keepCard");
        }
        Object obj13 = hashMap2.get("holderName");
        String str12 = obj13 instanceof String ? (String) obj13 : null;
        if (str12 == null) {
            arrayList2.add("holderName");
        }
        Object obj14 = hashMap2.get("cardBrand");
        String str13 = obj14 instanceof String ? (String) obj14 : null;
        if (str13 == null) {
            arrayList2.add("cardBrand");
        }
        if (!arrayList2.isEmpty()) {
            aVar.error("invalidArgument", B.m("Issues found: ", CollectionsKt.T(arrayList2, ", ", null, null, null, 62), " are missing"), null);
            return;
        }
        try {
            Intrinsics.checkNotNull(str7);
            Intrinsics.checkNotNull(str13);
            String upperCase2 = str13.toUpperCase(Locale.ROOT);
            Intrinsics.c(upperCase2, "toUpperCase(...)");
            Intrinsics.checkNotNull(str6);
            Intrinsics.checkNotNull(str12);
            Intrinsics.checkNotNull(str8);
            Intrinsics.checkNotNull(str9);
            Intrinsics.checkNotNull(str10);
            CardPaymentParams cardPaymentParams = new CardPaymentParams(str7, upperCase2, str6, str12, str8, str9, str10);
            Context context2 = this.f18354b;
            if (context2 == null) {
                Intrinsics.k("context");
                throw null;
            }
            Intrinsics.checkNotNull(str11);
            OppPaymentProvider oppPaymentProvider3 = new OppPaymentProvider(context2, Intrinsics.areEqual(str11, "prod") ? Connect.ProviderMode.LIVE : Connect.ProviderMode.TEST);
            this.f18355c = oppPaymentProvider3;
            final int i11 = 1;
            oppPaymentProvider3.setThreeDSWorkflowListener(new ThreeDSWorkflowListener(this) { // from class: Xg.a

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ b f18352b;

                {
                    this.f18352b = this;
                }

                @Override // com.oppwa.mobile.connect.provider.ThreeDSWorkflowListener
                public final Activity onThreeDSChallengeRequired() {
                    switch (i11) {
                        case 0:
                            Activity activity = this.f18352b.f18358f;
                            if (activity != null) {
                                return activity;
                            }
                            Intrinsics.k("activity");
                            throw null;
                        default:
                            Activity activity2 = this.f18352b.f18358f;
                            if (activity2 != null) {
                                return activity2;
                            }
                            Intrinsics.k("activity");
                            throw null;
                    }
                }
            });
            cardPaymentParams.setShopperResultUrl("com.talabat.hyperpay://THANKYOU");
            Intrinsics.checkNotNull(bool);
            cardPaymentParams.setTokenizationEnabled(bool.booleanValue());
            Transaction transaction2 = new Transaction(cardPaymentParams);
            OppPaymentProvider oppPaymentProvider4 = this.f18355c;
            if (oppPaymentProvider4 != null) {
                oppPaymentProvider4.submitTransaction(transaction2, this);
            } else {
                Intrinsics.k("provider");
                throw null;
            }
        } catch (Exception e11) {
            aVar.error("hyperPayException", e11.getMessage(), null);
        }
    }

    @Override // Sh.q
    public final boolean onNewIntent(Intent intent) {
        Intrinsics.d(intent, "intent");
        if (intent.getScheme() == null || !Intrinsics.areEqual(intent.getScheme(), "com.talabat.hyperpay")) {
            return true;
        }
        io.flutter.plugin.common.a aVar = this.f18356d;
        if (aVar != null) {
            aVar.success("");
            return true;
        }
        Intrinsics.k("methodResult");
        throw null;
    }

    @Override // Ph.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        this.f18357e = binding;
        binding.c(this);
    }

    @Override // com.oppwa.mobile.connect.provider.ThreeDSWorkflowListener
    public final Activity onThreeDSChallengeRequired() {
        Activity activity = this.f18358f;
        if (activity != null) {
            return activity;
        }
        Intrinsics.k("activity");
        throw null;
    }

    @Override // com.oppwa.mobile.connect.provider.ThreeDSWorkflowListener
    public final ThreeDSConfig onThreeDSConfigRequired() {
        ThreeDSConfig onThreeDSConfigRequired = super.onThreeDSConfigRequired();
        Intrinsics.c(onThreeDSConfigRequired, "onThreeDSConfigRequired(...)");
        return onThreeDSConfigRequired;
    }

    @Override // com.oppwa.mobile.connect.provider.ITransactionListener
    public final void transactionCompleted(Transaction transaction) {
        Intrinsics.d(transaction, "transaction");
        if (transaction.getTransactionType() == TransactionType.SYNC) {
            io.flutter.plugin.common.a aVar = this.f18356d;
            if (aVar != null) {
                aVar.success("");
                return;
            } else {
                Intrinsics.k("methodResult");
                throw null;
            }
        }
        if (transaction.getTransactionType() == TransactionType.ASYNC) {
            if (transaction.getRedirectUrl() != null) {
                io.flutter.plugin.common.a aVar2 = this.f18356d;
                if (aVar2 != null) {
                    aVar2.success(String.valueOf(transaction.getRedirectUrl()));
                    return;
                } else {
                    Intrinsics.k("methodResult");
                    throw null;
                }
            }
            io.flutter.plugin.common.a aVar3 = this.f18356d;
            if (aVar3 != null) {
                aVar3.error("asyncWithoutRedirectUrl", "Async transaction without redirect URL", null);
            } else {
                Intrinsics.k("methodResult");
                throw null;
            }
        }
    }

    @Override // com.oppwa.mobile.connect.provider.ITransactionListener
    public final void transactionFailed(Transaction p02, PaymentError p1) {
        Intrinsics.d(p02, "p0");
        Intrinsics.d(p1, "p1");
        io.flutter.plugin.common.a aVar = this.f18356d;
        if (aVar != null) {
            aVar.error("hyperPayException", p1.getErrorMessage(), null);
        } else {
            Intrinsics.k("methodResult");
            throw null;
        }
    }
}
