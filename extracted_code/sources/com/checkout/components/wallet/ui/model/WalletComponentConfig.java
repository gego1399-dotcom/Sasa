package com.checkout.components.wallet.ui.model;

import A.B;
import A0.C0076u;
import G8.o;
import G8.q;
import G8.r;
import K8.a;
import K8.c;
import Rh.C;
import android.content.Context;
import com.checkout.components.interfaces.Environment;
import com.checkout.components.interfaces.component.PaymentStateWriter;
import com.checkout.components.interfaces.model.CardTypeName;
import com.checkout.components.interfaces.model.UpdateDetails;
import com.checkout.components.interfaces.model.paymentsession.PaymentSession;
import com.checkout.components.wallet.wrapper.GooglePayFlowCoordinator;
import gl.j0;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;

@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0010\b\n\u0002\b;\b\u0087\b\u0018\u00002\u00020\u0001BË\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0016\b\u0002\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001b\u0012\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u001f\u0012\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u001f\u0012\b\b\u0002\u0010$\u001a\u00020#\u0012\b\b\u0002\u0010&\u001a\u00020%\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b3\u00104J\u0012\u00105\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b5\u00106J\u0016\u00107\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b9\u0010:J\u0010\u0010;\u001a\u00020\u0013HÆ\u0003¢\u0006\u0004\b;\u0010<J\u0010\u0010?\u001a\u00020\u0015HÆ\u0003¢\u0006\u0004\b=\u0010>J\u0010\u0010@\u001a\u00020\u0017HÆ\u0003¢\u0006\u0004\b@\u0010AJ\u0010\u0010D\u001a\u00020\u0019HÀ\u0003¢\u0006\u0004\bB\u0010CJ\u001e\u0010G\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001bHÀ\u0003¢\u0006\u0004\bE\u0010FJ\u0018\u0010J\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u001fHÀ\u0003¢\u0006\u0004\bH\u0010IJ\u0018\u0010L\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u001fHÀ\u0003¢\u0006\u0004\bK\u0010IJ\u0010\u0010O\u001a\u00020#HÀ\u0003¢\u0006\u0004\bM\u0010NJ\u0010\u0010R\u001a\u00020%HÀ\u0003¢\u0006\u0004\bP\u0010QJ\u0012\u0010U\u001a\u0004\u0018\u00010'HÀ\u0003¢\u0006\u0004\bS\u0010TJì\u0001\u0010X\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00192\u0016\b\u0002\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001b2\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u001f2\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u001f2\b\b\u0002\u0010$\u001a\u00020#2\b\b\u0002\u0010&\u001a\u00020%2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'HÆ\u0001¢\u0006\u0004\bV\u0010WJ\u0010\u0010Y\u001a\u00020\bHÖ\u0001¢\u0006\u0004\bY\u00102J\u0010\u0010[\u001a\u00020ZHÖ\u0001¢\u0006\u0004\b[\u0010\\J\u001a\u0010^\u001a\u00020\u00192\b\u0010]\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b^\u0010_R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010,R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010.R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bh\u00100R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bk\u00102R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u00104R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u00106R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u00108R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bw\u0010:R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bz\u0010<R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b{\u0010|\u001a\u0004\b}\u0010>R\u0018\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\r\n\u0004\b~\u0010\u007f\u001a\u0005\b\u0080\u0001\u0010AR\u001d\u0010\u001a\u001a\u00020\u00198\u0000X\u0080\u0004¢\u0006\u000f\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0005\b\u0083\u0001\u0010CR+\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001b8\u0000X\u0080\u0004¢\u0006\u000f\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0005\b\u0086\u0001\u0010FR%\u0010 \u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u001f8\u0000X\u0080\u0004¢\u0006\u000f\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0005\b\u0089\u0001\u0010IR%\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u001f8\u0000X\u0080\u0004¢\u0006\u000f\n\u0006\b\u008a\u0001\u0010\u0088\u0001\u001a\u0005\b\u008b\u0001\u0010IR\u001d\u0010$\u001a\u00020#8\u0000X\u0080\u0004¢\u0006\u000f\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0005\b\u008e\u0001\u0010NR\u001d\u0010&\u001a\u00020%8\u0000X\u0080\u0004¢\u0006\u000f\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0005\b\u0091\u0001\u0010QR\u001f\u0010(\u001a\u0004\u0018\u00010'8\u0000X\u0080\u0004¢\u0006\u000f\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0005\b\u0094\u0001\u0010T¨\u0006\u0095\u0001"}, d2 = {"Lcom/checkout/components/wallet/ui/model/WalletComponentConfig;", "", "Landroid/content/Context;", "context", "Lcom/checkout/components/interfaces/Environment;", SentryBaseEvent.JsonKeys.ENVIRONMENT, "Lcom/checkout/components/interfaces/model/paymentsession/PaymentSession;", "paymentSession", "", "publicKey", "LG8/o;", "componentCallback", "Lcom/checkout/components/wallet/wrapper/GooglePayFlowCoordinator;", "googlePayFlowCoordinator", "Lgl/j0;", "Lcom/checkout/components/interfaces/model/PaymentState;", "paymentStateFlow", "LK8/c;", SentryEvent.JsonKeys.LOGGER, "LK8/a;", "logDetails", "LA0/u;", "errorTextColor", "Lcom/checkout/components/interfaces/component/PaymentStateWriter;", "paymentStateWriter", "", "shouldInvokeOnReady", "Lkotlin/Function1;", "Lcom/checkout/components/interfaces/model/UpdateDetails;", "", "onUpdateDetails", "", "supportedCardSchemes", "Lcom/checkout/components/interfaces/model/CardTypeName;", "supportedCardTypes", "LG8/q;", "buttonTheme", "LG8/r;", "buttonType", "LJ8/a;", "hostActivityProvider", "<init>", "(Landroid/content/Context;Lcom/checkout/components/interfaces/Environment;Lcom/checkout/components/interfaces/model/paymentsession/PaymentSession;Ljava/lang/String;LG8/o;Lcom/checkout/components/wallet/wrapper/GooglePayFlowCoordinator;Lgl/j0;LK8/c;LK8/a;JLcom/checkout/components/interfaces/component/PaymentStateWriter;ZLkotlin/jvm/functions/Function1;Ljava/util/List;Ljava/util/List;LG8/q;LG8/r;LJ8/a;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1", "()Landroid/content/Context;", "component2", "()Lcom/checkout/components/interfaces/Environment;", "component3", "()Lcom/checkout/components/interfaces/model/paymentsession/PaymentSession;", "component4", "()Ljava/lang/String;", "component5", "()LG8/o;", "component6", "()Lcom/checkout/components/wallet/wrapper/GooglePayFlowCoordinator;", "component7", "()Lgl/j0;", "component8", "()LK8/c;", "component9", "()LK8/a;", "component10-0d7_KjU", "()J", "component10", "component11", "()Lcom/checkout/components/interfaces/component/PaymentStateWriter;", "component12$wallet_standardRelease", "()Z", "component12", "component13$wallet_standardRelease", "()Lkotlin/jvm/functions/Function1;", "component13", "component14$wallet_standardRelease", "()Ljava/util/List;", "component14", "component15$wallet_standardRelease", "component15", "component16$wallet_standardRelease", "()LG8/q;", "component16", "component17$wallet_standardRelease", "()LG8/r;", "component17", "component18$wallet_standardRelease", "()LJ8/a;", "component18", "copy-lAynsjw", "(Landroid/content/Context;Lcom/checkout/components/interfaces/Environment;Lcom/checkout/components/interfaces/model/paymentsession/PaymentSession;Ljava/lang/String;LG8/o;Lcom/checkout/components/wallet/wrapper/GooglePayFlowCoordinator;Lgl/j0;LK8/c;LK8/a;JLcom/checkout/components/interfaces/component/PaymentStateWriter;ZLkotlin/jvm/functions/Function1;Ljava/util/List;Ljava/util/List;LG8/q;LG8/r;LJ8/a;)Lcom/checkout/components/wallet/ui/model/WalletComponentConfig;", "copy", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/content/Context;", "getContext", "b", "Lcom/checkout/components/interfaces/Environment;", "getEnvironment", "c", "Lcom/checkout/components/interfaces/model/paymentsession/PaymentSession;", "getPaymentSession", "d", "Ljava/lang/String;", "getPublicKey", "e", "LG8/o;", "getComponentCallback", "f", "Lcom/checkout/components/wallet/wrapper/GooglePayFlowCoordinator;", "getGooglePayFlowCoordinator", "g", "Lgl/j0;", "getPaymentStateFlow", "h", "LK8/c;", "getLogger", "i", "LK8/a;", "getLogDetails", "j", "J", "getErrorTextColor-0d7_KjU", "k", "Lcom/checkout/components/interfaces/component/PaymentStateWriter;", "getPaymentStateWriter", "l", "Z", "getShouldInvokeOnReady$wallet_standardRelease", "m", "Lkotlin/jvm/functions/Function1;", "getOnUpdateDetails$wallet_standardRelease", "n", "Ljava/util/List;", "getSupportedCardSchemes$wallet_standardRelease", "o", "getSupportedCardTypes$wallet_standardRelease", "p", "LG8/q;", "getButtonTheme$wallet_standardRelease", "q", "LG8/r;", "getButtonType$wallet_standardRelease", "r", "LJ8/a;", "getHostActivityProvider$wallet_standardRelease", "wallet_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class WalletComponentConfig {
    public static final int $stable = 8;

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Environment environment;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final PaymentSession paymentSession;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String publicKey;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final o componentCallback;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final GooglePayFlowCoordinator googlePayFlowCoordinator;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final j0 paymentStateFlow;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final c logger;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final a logDetails;

    /* renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final long errorTextColor;

    /* renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final PaymentStateWriter paymentStateWriter;

    /* renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final boolean shouldInvokeOnReady;

    /* renamed from: m, reason: from kotlin metadata */
    private final Function1 onUpdateDetails;

    /* renamed from: n, reason: from kotlin metadata */
    private final List supportedCardSchemes;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final List supportedCardTypes;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final q buttonTheme;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final r buttonType;

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final J8.a hostActivityProvider;

    public WalletComponentConfig(Context context, Environment environment, PaymentSession paymentSession, String publicKey, o componentCallback, GooglePayFlowCoordinator googlePayFlowCoordinator, j0 paymentStateFlow, c logger, a logDetails, long j10, PaymentStateWriter paymentStateWriter, boolean z5, Function1 function1, List list, List list2, q buttonTheme, r buttonType, J8.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        Intrinsics.d(context, "context");
        Intrinsics.d(environment, "environment");
        Intrinsics.d(paymentSession, "paymentSession");
        Intrinsics.d(publicKey, "publicKey");
        Intrinsics.d(componentCallback, "componentCallback");
        Intrinsics.d(paymentStateFlow, "paymentStateFlow");
        Intrinsics.d(logger, "logger");
        Intrinsics.d(logDetails, "logDetails");
        Intrinsics.d(paymentStateWriter, "paymentStateWriter");
        Intrinsics.d(buttonTheme, "buttonTheme");
        Intrinsics.d(buttonType, "buttonType");
        this.context = context;
        this.environment = environment;
        this.paymentSession = paymentSession;
        this.publicKey = publicKey;
        this.componentCallback = componentCallback;
        this.googlePayFlowCoordinator = googlePayFlowCoordinator;
        this.paymentStateFlow = paymentStateFlow;
        this.logger = logger;
        this.logDetails = logDetails;
        this.errorTextColor = j10;
        this.paymentStateWriter = paymentStateWriter;
        this.shouldInvokeOnReady = z5;
        this.onUpdateDetails = function1;
        this.supportedCardSchemes = list;
        this.supportedCardTypes = list2;
        this.buttonTheme = buttonTheme;
        this.buttonType = buttonType;
        this.hostActivityProvider = aVar;
    }

    /* renamed from: copy-lAynsjw$default, reason: not valid java name */
    public static /* synthetic */ WalletComponentConfig m17copylAynsjw$default(WalletComponentConfig walletComponentConfig, Context context, Environment environment, PaymentSession paymentSession, String str, o oVar, GooglePayFlowCoordinator googlePayFlowCoordinator, j0 j0Var, c cVar, a aVar, long j10, PaymentStateWriter paymentStateWriter, boolean z5, Function1 function1, List list, List list2, q qVar, r rVar, J8.a aVar2, int i10, Object obj) {
        J8.a aVar3;
        r rVar2;
        Context context2 = (i10 & 1) != 0 ? walletComponentConfig.context : context;
        Environment environment2 = (i10 & 2) != 0 ? walletComponentConfig.environment : environment;
        PaymentSession paymentSession2 = (i10 & 4) != 0 ? walletComponentConfig.paymentSession : paymentSession;
        String str2 = (i10 & 8) != 0 ? walletComponentConfig.publicKey : str;
        o oVar2 = (i10 & 16) != 0 ? walletComponentConfig.componentCallback : oVar;
        GooglePayFlowCoordinator googlePayFlowCoordinator2 = (i10 & 32) != 0 ? walletComponentConfig.googlePayFlowCoordinator : googlePayFlowCoordinator;
        j0 j0Var2 = (i10 & 64) != 0 ? walletComponentConfig.paymentStateFlow : j0Var;
        c cVar2 = (i10 & 128) != 0 ? walletComponentConfig.logger : cVar;
        a aVar4 = (i10 & 256) != 0 ? walletComponentConfig.logDetails : aVar;
        long j11 = (i10 & 512) != 0 ? walletComponentConfig.errorTextColor : j10;
        PaymentStateWriter paymentStateWriter2 = (i10 & 1024) != 0 ? walletComponentConfig.paymentStateWriter : paymentStateWriter;
        boolean z6 = (i10 & 2048) != 0 ? walletComponentConfig.shouldInvokeOnReady : z5;
        Function1 function12 = (i10 & 4096) != 0 ? walletComponentConfig.onUpdateDetails : function1;
        Context context3 = context2;
        List list3 = (i10 & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) != 0 ? walletComponentConfig.supportedCardSchemes : list;
        List list4 = (i10 & 16384) != 0 ? walletComponentConfig.supportedCardTypes : list2;
        q qVar2 = (i10 & 32768) != 0 ? walletComponentConfig.buttonTheme : qVar;
        r rVar3 = (i10 & 65536) != 0 ? walletComponentConfig.buttonType : rVar;
        if ((i10 & 131072) != 0) {
            rVar2 = rVar3;
            aVar3 = walletComponentConfig.hostActivityProvider;
        } else {
            aVar3 = aVar2;
            rVar2 = rVar3;
        }
        return walletComponentConfig.m19copylAynsjw(context3, environment2, paymentSession2, str2, oVar2, googlePayFlowCoordinator2, j0Var2, cVar2, aVar4, j11, paymentStateWriter2, z6, function12, list3, list4, qVar2, rVar2, aVar3);
    }

    /* renamed from: component1, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* renamed from: component10-0d7_KjU, reason: not valid java name and from getter */
    public final long getErrorTextColor() {
        return this.errorTextColor;
    }

    /* renamed from: component11, reason: from getter */
    public final PaymentStateWriter getPaymentStateWriter() {
        return this.paymentStateWriter;
    }

    /* renamed from: component12$wallet_standardRelease, reason: from getter */
    public final boolean getShouldInvokeOnReady() {
        return this.shouldInvokeOnReady;
    }

    public final Function1<UpdateDetails, Unit> component13$wallet_standardRelease() {
        return this.onUpdateDetails;
    }

    public final List<String> component14$wallet_standardRelease() {
        return this.supportedCardSchemes;
    }

    public final List<CardTypeName> component15$wallet_standardRelease() {
        return this.supportedCardTypes;
    }

    /* renamed from: component16$wallet_standardRelease, reason: from getter */
    public final q getButtonTheme() {
        return this.buttonTheme;
    }

    /* renamed from: component17$wallet_standardRelease, reason: from getter */
    public final r getButtonType() {
        return this.buttonType;
    }

    /* renamed from: component18$wallet_standardRelease, reason: from getter */
    public final J8.a getHostActivityProvider() {
        return this.hostActivityProvider;
    }

    /* renamed from: component2, reason: from getter */
    public final Environment getEnvironment() {
        return this.environment;
    }

    /* renamed from: component3, reason: from getter */
    public final PaymentSession getPaymentSession() {
        return this.paymentSession;
    }

    /* renamed from: component4, reason: from getter */
    public final String getPublicKey() {
        return this.publicKey;
    }

    /* renamed from: component5, reason: from getter */
    public final o getComponentCallback() {
        return this.componentCallback;
    }

    /* renamed from: component6, reason: from getter */
    public final GooglePayFlowCoordinator getGooglePayFlowCoordinator() {
        return this.googlePayFlowCoordinator;
    }

    /* renamed from: component7, reason: from getter */
    public final j0 getPaymentStateFlow() {
        return this.paymentStateFlow;
    }

    /* renamed from: component8, reason: from getter */
    public final c getLogger() {
        return this.logger;
    }

    /* renamed from: component9, reason: from getter */
    public final a getLogDetails() {
        return this.logDetails;
    }

    /* renamed from: copy-lAynsjw, reason: not valid java name */
    public final WalletComponentConfig m19copylAynsjw(Context context, Environment environment, PaymentSession paymentSession, String publicKey, o componentCallback, GooglePayFlowCoordinator googlePayFlowCoordinator, j0 paymentStateFlow, c logger, a logDetails, long errorTextColor, PaymentStateWriter paymentStateWriter, boolean shouldInvokeOnReady, Function1<? super UpdateDetails, Unit> onUpdateDetails, List<String> supportedCardSchemes, List<? extends CardTypeName> supportedCardTypes, q buttonTheme, r buttonType, J8.a hostActivityProvider) {
        Intrinsics.d(context, "context");
        Intrinsics.d(environment, "environment");
        Intrinsics.d(paymentSession, "paymentSession");
        Intrinsics.d(publicKey, "publicKey");
        Intrinsics.d(componentCallback, "componentCallback");
        Intrinsics.d(paymentStateFlow, "paymentStateFlow");
        Intrinsics.d(logger, "logger");
        Intrinsics.d(logDetails, "logDetails");
        Intrinsics.d(paymentStateWriter, "paymentStateWriter");
        Intrinsics.d(buttonTheme, "buttonTheme");
        Intrinsics.d(buttonType, "buttonType");
        return new WalletComponentConfig(context, environment, paymentSession, publicKey, componentCallback, googlePayFlowCoordinator, paymentStateFlow, logger, logDetails, errorTextColor, paymentStateWriter, shouldInvokeOnReady, onUpdateDetails, supportedCardSchemes, supportedCardTypes, buttonTheme, buttonType, hostActivityProvider, null);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WalletComponentConfig)) {
            return false;
        }
        WalletComponentConfig walletComponentConfig = (WalletComponentConfig) other;
        return Intrinsics.areEqual(this.context, walletComponentConfig.context) && this.environment == walletComponentConfig.environment && Intrinsics.areEqual(this.paymentSession, walletComponentConfig.paymentSession) && Intrinsics.areEqual(this.publicKey, walletComponentConfig.publicKey) && Intrinsics.areEqual(this.componentCallback, walletComponentConfig.componentCallback) && Intrinsics.areEqual(this.googlePayFlowCoordinator, walletComponentConfig.googlePayFlowCoordinator) && Intrinsics.areEqual(this.paymentStateFlow, walletComponentConfig.paymentStateFlow) && Intrinsics.areEqual(this.logger, walletComponentConfig.logger) && Intrinsics.areEqual(this.logDetails, walletComponentConfig.logDetails) && C0076u.c(this.errorTextColor, walletComponentConfig.errorTextColor) && Intrinsics.areEqual(this.paymentStateWriter, walletComponentConfig.paymentStateWriter) && this.shouldInvokeOnReady == walletComponentConfig.shouldInvokeOnReady && Intrinsics.areEqual(this.onUpdateDetails, walletComponentConfig.onUpdateDetails) && Intrinsics.areEqual(this.supportedCardSchemes, walletComponentConfig.supportedCardSchemes) && Intrinsics.areEqual(this.supportedCardTypes, walletComponentConfig.supportedCardTypes) && this.buttonTheme == walletComponentConfig.buttonTheme && this.buttonType == walletComponentConfig.buttonType && Intrinsics.areEqual(this.hostActivityProvider, walletComponentConfig.hostActivityProvider);
    }

    public final q getButtonTheme$wallet_standardRelease() {
        return this.buttonTheme;
    }

    public final r getButtonType$wallet_standardRelease() {
        return this.buttonType;
    }

    public final o getComponentCallback() {
        return this.componentCallback;
    }

    public final Context getContext() {
        return this.context;
    }

    public final Environment getEnvironment() {
        return this.environment;
    }

    /* renamed from: getErrorTextColor-0d7_KjU, reason: not valid java name */
    public final long m20getErrorTextColor0d7_KjU() {
        return this.errorTextColor;
    }

    public final GooglePayFlowCoordinator getGooglePayFlowCoordinator() {
        return this.googlePayFlowCoordinator;
    }

    public final J8.a getHostActivityProvider$wallet_standardRelease() {
        return this.hostActivityProvider;
    }

    public final a getLogDetails() {
        return this.logDetails;
    }

    public final c getLogger() {
        return this.logger;
    }

    public final Function1<UpdateDetails, Unit> getOnUpdateDetails$wallet_standardRelease() {
        return this.onUpdateDetails;
    }

    public final PaymentSession getPaymentSession() {
        return this.paymentSession;
    }

    public final j0 getPaymentStateFlow() {
        return this.paymentStateFlow;
    }

    public final PaymentStateWriter getPaymentStateWriter() {
        return this.paymentStateWriter;
    }

    public final String getPublicKey() {
        return this.publicKey;
    }

    public final boolean getShouldInvokeOnReady$wallet_standardRelease() {
        return this.shouldInvokeOnReady;
    }

    public final List<String> getSupportedCardSchemes$wallet_standardRelease() {
        return this.supportedCardSchemes;
    }

    public final List<CardTypeName> getSupportedCardTypes$wallet_standardRelease() {
        return this.supportedCardTypes;
    }

    public final int hashCode() {
        int hashCode = (this.componentCallback.hashCode() + C.e((this.paymentSession.hashCode() + ((this.environment.hashCode() + (this.context.hashCode() * 31)) * 31)) * 31, 31, this.publicKey)) * 31;
        GooglePayFlowCoordinator googlePayFlowCoordinator = this.googlePayFlowCoordinator;
        int hashCode2 = (this.logDetails.hashCode() + ((this.logger.hashCode() + ((this.paymentStateFlow.hashCode() + ((hashCode + (googlePayFlowCoordinator == null ? 0 : googlePayFlowCoordinator.hashCode())) * 31)) * 31)) * 31)) * 31;
        long j10 = this.errorTextColor;
        int i10 = C0076u.f327i;
        int h6 = B.h((this.paymentStateWriter.hashCode() + B.f(hashCode2, 31, j10)) * 31, 31, this.shouldInvokeOnReady);
        Function1 function1 = this.onUpdateDetails;
        int hashCode3 = (h6 + (function1 == null ? 0 : function1.hashCode())) * 31;
        List list = this.supportedCardSchemes;
        int hashCode4 = (hashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.supportedCardTypes;
        int hashCode5 = (this.buttonType.hashCode() + ((this.buttonTheme.hashCode() + ((hashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31)) * 31)) * 31;
        J8.a aVar = this.hostActivityProvider;
        return hashCode5 + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        return "WalletComponentConfig(context=" + this.context + ", environment=" + this.environment + ", paymentSession=" + this.paymentSession + ", publicKey=" + this.publicKey + ", componentCallback=" + this.componentCallback + ", googlePayFlowCoordinator=" + this.googlePayFlowCoordinator + ", paymentStateFlow=" + this.paymentStateFlow + ", logger=" + this.logger + ", logDetails=" + this.logDetails + ", errorTextColor=" + C0076u.i(this.errorTextColor) + ", paymentStateWriter=" + this.paymentStateWriter + ", shouldInvokeOnReady=" + this.shouldInvokeOnReady + ", onUpdateDetails=" + this.onUpdateDetails + ", supportedCardSchemes=" + this.supportedCardSchemes + ", supportedCardTypes=" + this.supportedCardTypes + ", buttonTheme=" + this.buttonTheme + ", buttonType=" + this.buttonType + ", hostActivityProvider=" + this.hostActivityProvider + ")";
    }

    public /* synthetic */ WalletComponentConfig(Context context, Environment environment, PaymentSession paymentSession, String str, o oVar, GooglePayFlowCoordinator googlePayFlowCoordinator, j0 j0Var, c cVar, a aVar, long j10, PaymentStateWriter paymentStateWriter, boolean z5, Function1 function1, List list, List list2, q qVar, r rVar, J8.a aVar2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, environment, paymentSession, str, oVar, googlePayFlowCoordinator, j0Var, cVar, aVar, j10, paymentStateWriter, z5, (i10 & 4096) != 0 ? null : function1, (i10 & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) != 0 ? null : list, (i10 & 16384) != 0 ? null : list2, (32768 & i10) != 0 ? q.f5642a : qVar, (65536 & i10) != 0 ? r.f5644a : rVar, (i10 & 131072) != 0 ? null : aVar2, null);
    }
}
