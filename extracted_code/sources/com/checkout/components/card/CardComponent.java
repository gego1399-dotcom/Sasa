package com.checkout.components.card;

import B.C0164u0;
import B5.A;
import Bj.h;
import D.I;
import G8.o;
import K8.a;
import K8.c;
import O7.g;
import T0.C0929t0;
import U.f;
import U9.b;
import V7.K;
import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import com.bumptech.glide.d;
import com.checkout.components.card.CardComponent;
import com.checkout.components.interfaces.Environment;
import com.checkout.components.interfaces.component.BasePaymentMethodComponent;
import com.checkout.components.interfaces.component.CardScanner;
import com.checkout.components.interfaces.component.PaymentButtonAction;
import com.checkout.components.interfaces.component.PaymentStateWriter;
import com.checkout.components.interfaces.error.CheckoutError;
import com.checkout.components.interfaces.localisation.ComponentTranslationKey;
import com.checkout.components.interfaces.model.CallbackResult;
import com.checkout.components.interfaces.model.CardMetadata;
import com.checkout.components.interfaces.model.ComponentName;
import com.checkout.components.interfaces.model.PaymentMethodName;
import com.checkout.components.interfaces.model.UpdateDetails;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.rememberme.CheckoutRememberMe;
import com.checkout.components.rememberme.model.SubmitAddCardPayload;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import gh.C3377a;
import gl.InterfaceC3447i;
import gl.a0;
import gl.j0;
import gl.l0;
import h0.C3474b;
import h0.C3497m0;
import h0.C3507s;
import h0.InterfaceC3500o;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryEvent;
import j6.C3927b;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import m7.C4214d;
import m7.e;
import m7.i;
import n7.InterfaceC4344b;
import nf.C4430a;
import o7.C4490a;
import o7.C4491b;
import p0.C4557b;
import s7.C4784a;

@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B·\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u001a\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0006\u0018\u00010\nj\u0004\u0018\u0001`\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012(\u0010\u0018\u001a$\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0011j\u0002`\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0015H\u0096@¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0015H\u0096@¢\u0006\u0004\b+\u0010*J\u0017\u0010.\u001a\u00020\u00162\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0015H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0016H\u0017¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b4\u0010*J\u0010\u00105\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b5\u0010*J\u0017\u00108\u001a\u0002062\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010<\u001a\u00020\u0016H\u0001¢\u0006\u0004\b:\u0010;J\u000f\u0010=\u001a\u00020\u0016H\u0007¢\u0006\u0004\b=\u00103J\u000f\u0010>\u001a\u00020\u0016H\u0007¢\u0006\u0004\b>\u00103J.\u0010C\u001a\u00020\u00162\u0006\u0010?\u001a\u00020\u00062\u0006\u0010@\u001a\u00020\u00152\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00160AH\u0087@¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u0016H\u0007¢\u0006\u0004\bE\u0010;J\u001e\u0010K\u001a\b\u0012\u0004\u0012\u00020H0G2\u0006\u0010F\u001a\u00020\u0006H\u0087@¢\u0006\u0004\bI\u0010JJ\u000f\u0010L\u001a\u00020\u0015H\u0007¢\u0006\u0004\bL\u00101J\u0010\u0010M\u001a\u00020\u0015H\u0087@¢\u0006\u0004\bM\u0010*J\u0011\u0010N\u001a\u0004\u0018\u00010HH\u0007¢\u0006\u0004\bN\u0010OR!\u0010V\u001a\u00020P8@X\u0081\u0084\u0002¢\u0006\u0012\n\u0004\bQ\u0010R\u0012\u0004\bU\u0010;\u001a\u0004\bS\u0010TR!\u0010\\\u001a\u00020W8@X\u0081\u0084\u0002¢\u0006\u0012\n\u0004\bX\u0010R\u0012\u0004\b[\u0010;\u001a\u0004\bY\u0010ZR!\u0010b\u001a\u00020]8@X\u0081\u0084\u0002¢\u0006\u0012\n\u0004\b^\u0010R\u0012\u0004\ba\u0010;\u001a\u0004\b_\u0010`R\u0014\u0010f\u001a\u00020c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bd\u0010e¨\u0006g"}, d2 = {"Lcom/checkout/components/card/CardComponent;", "Lcom/checkout/components/interfaces/component/BasePaymentMethodComponent;", "Ls7/a;", "config", "Lcom/checkout/components/interfaces/Environment;", SentryBaseEvent.JsonKeys.ENVIRONMENT, "", "publicKey", "Landroid/content/Context;", "context", "", "Lcom/checkout/components/interfaces/localisation/ComponentTranslationKey;", "Lcom/checkout/components/interfaces/localisation/Translation;", "translation", "Lgl/j0;", "Lcom/checkout/components/interfaces/model/PaymentState;", "paymentStateFlow", "Lkotlin/Function2;", "Lcom/checkout/components/interfaces/model/ComponentResult;", "Lcom/checkout/components/interfaces/model/CardTokenDetails;", "Lcom/checkout/components/interfaces/error/CheckoutError;", "", "", "Lcom/checkout/components/card/model/OnTokenResult;", "onTokenResult", "LU9/b;", "supportedSchemesRepository", "LU9/a;", "displayCvvRepository", "Lcom/checkout/components/interfaces/uicustomisation/designtoken/DesignTokens;", "designTokens", "Ljava/util/Locale;", "locale", "LK8/c;", SentryEvent.JsonKeys.LOGGER, "LK8/a;", "logDetails", "Lcom/checkout/components/interfaces/component/PaymentButtonAction;", "paymentButtonAction", "<init>", "(Ls7/a;Lcom/checkout/components/interfaces/Environment;Ljava/lang/String;Landroid/content/Context;Ljava/util/Map;Lgl/j0;Lkotlin/jvm/functions/Function2;LU9/b;LU9/a;Lcom/checkout/components/interfaces/uicustomisation/designtoken/DesignTokens;Ljava/util/Locale;LK8/c;LK8/a;Lcom/checkout/components/interfaces/component/PaymentButtonAction;)V", "isValid", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isAvailable", "Lcom/checkout/components/interfaces/model/UpdateDetails;", "updateDetails", "update", "(Lcom/checkout/components/interfaces/model/UpdateDetails;)V", "isPayButtonRequired", "()Z", "Render", "(Lh0/o;I)V", "tokenize", "submit", "Landroid/view/View;", "container", "provideView", "(Landroid/view/View;)Landroid/view/View;", "triggerOnChange$card_standardRelease", "()V", "triggerOnChange", "RenderAddCardView", "RenderStoredCardNewCardView", "jwtToken", "setAsDefaultPaymentMethod", "Lkotlin/Function0;", "onReadyForTokenizationCheckFailed", "submitWithRememberMe", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearRememberMeToken", "bin", "Lkotlin/Result;", "Lcom/checkout/components/interfaces/model/CardMetadata;", "onSendCardMetaDataRequest-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onSendCardMetaDataRequest", "isTokenizationInProgress", "isReadyForTokenization", "getCurrentCardMetadata", "()Lcom/checkout/components/interfaces/model/CardMetadata;", "Lm7/i;", "l", "Lkotlin/Lazy;", "getRenderer$card_standardRelease", "()Lm7/i;", "getRenderer$card_standardRelease$annotations", "renderer", "Lt7/d;", "m", "getPaymentOperationManager$card_standardRelease", "()Lt7/d;", "getPaymentOperationManager$card_standardRelease$annotations", "paymentOperationManager", "Ln7/b;", "o", "getDiInjector$card_standardRelease", "()Ln7/b;", "getDiInjector$card_standardRelease$annotations", "diInjector", "Lcom/checkout/components/interfaces/model/ComponentName;", "getName", "()Lcom/checkout/components/interfaces/model/ComponentName;", "name", "card_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CardComponent extends BasePaymentMethodComponent {
    public static final int $stable = 8;

    /* renamed from: a, reason: collision with root package name */
    private final C4784a f25644a;

    /* renamed from: b, reason: collision with root package name */
    private final Environment f25645b;

    /* renamed from: c, reason: collision with root package name */
    private final String f25646c;

    /* renamed from: d, reason: collision with root package name */
    private final Map f25647d;

    /* renamed from: e, reason: collision with root package name */
    private final j0 f25648e;

    /* renamed from: f, reason: collision with root package name */
    private final Function2 f25649f;

    /* renamed from: g, reason: collision with root package name */
    private final DesignTokens f25650g;

    /* renamed from: h, reason: collision with root package name */
    private final Locale f25651h;

    /* renamed from: i, reason: collision with root package name */
    private final c f25652i;

    /* renamed from: j, reason: collision with root package name */
    private final a f25653j;

    /* renamed from: k, reason: collision with root package name */
    private final PaymentButtonAction f25654k;

    /* renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final Lazy renderer;

    /* renamed from: m, reason: from kotlin metadata */
    private final Lazy paymentOperationManager;
    private final Context n;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final Lazy diInjector;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardComponent(C4784a config, Environment environment, String publicKey, Context context, Map<ComponentTranslationKey, String> map, j0 paymentStateFlow, Function2 onTokenResult, b supportedSchemesRepository, U9.a displayCvvRepository, DesignTokens designTokens, Locale locale, c logger, a logDetails, PaymentButtonAction paymentButtonAction) {
        super(config.f54801a);
        Intrinsics.d(config, "config");
        Intrinsics.d(environment, "environment");
        Intrinsics.d(publicKey, "publicKey");
        Intrinsics.d(context, "context");
        Intrinsics.d(paymentStateFlow, "paymentStateFlow");
        Intrinsics.d(onTokenResult, "onTokenResult");
        Intrinsics.d(supportedSchemesRepository, "supportedSchemesRepository");
        Intrinsics.d(displayCvvRepository, "displayCvvRepository");
        Intrinsics.d(locale, "locale");
        Intrinsics.d(logger, "logger");
        Intrinsics.d(logDetails, "logDetails");
        Intrinsics.d(paymentButtonAction, "paymentButtonAction");
        this.f25644a = config;
        this.f25645b = environment;
        this.f25646c = publicKey;
        this.f25647d = map;
        this.f25648e = paymentStateFlow;
        this.f25649f = onTokenResult;
        this.f25650g = designTokens;
        this.f25651h = locale;
        this.f25652i = logger;
        this.f25653j = logDetails;
        this.f25654k = paymentButtonAction;
        final int i10 = 0;
        this.renderer = LazyKt.lazy(new Function0(this) { // from class: m7.f

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CardComponent f51657b;

            {
                this.f51657b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                i b7;
                t7.d a2;
                switch (i10) {
                    case 0:
                        b7 = CardComponent.b(this.f51657b);
                        return b7;
                    default:
                        a2 = CardComponent.a(this.f51657b);
                        return a2;
                }
            }
        });
        final int i11 = 1;
        this.paymentOperationManager = LazyKt.lazy(new Function0(this) { // from class: m7.f

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CardComponent f51657b;

            {
                this.f51657b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                i b7;
                t7.d a2;
                switch (i11) {
                    case 0:
                        b7 = CardComponent.b(this.f51657b);
                        return b7;
                    default:
                        a2 = CardComponent.a(this.f51657b);
                        return a2;
                }
            }
        });
        Configuration configuration = context.getResources().getConfiguration();
        configuration.setLocale(locale);
        Unit unit = Unit.INSTANCE;
        this.n = context.createConfigurationContext(configuration);
        this.diInjector = LazyKt.lazy(new A(this, supportedSchemesRepository, displayCvvRepository, 14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a(CardComponent cardComponent, int i10, InterfaceC3500o interfaceC3500o, int i11) {
        cardComponent.Render(interfaceC3500o, C3474b.t(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b(CardComponent cardComponent, int i10, InterfaceC3500o interfaceC3500o, int i11) {
        cardComponent.RenderAddCardView(interfaceC3500o, C3474b.t(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(CardComponent cardComponent, int i10, InterfaceC3500o interfaceC3500o, int i11) {
        cardComponent.RenderStoredCardNewCardView(interfaceC3500o, C3474b.t(i10 | 1));
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void getDiInjector$card_standardRelease$annotations() {
    }

    public static /* synthetic */ void getPaymentOperationManager$card_standardRelease$annotations() {
    }

    public static /* synthetic */ void getRenderer$card_standardRelease$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit provideView$lambda$18$lambda$17(CardComponent cardComponent, InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        if (c3507s.N(i10 & 1, (i10 & 3) != 2)) {
            cardComponent.Render(c3507s, 0);
        } else {
            c3507s.Q();
        }
        return Unit.INSTANCE;
    }

    @Override // com.checkout.components.interfaces.api.BaseComponent
    public void Render(InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(2048295767);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.h(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            AbstractC2205j0.g(this.f25644a.m, c3507s, 8);
            getRenderer$card_standardRelease().a(c3507s, 0);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C4214d(this, i10, 2);
        }
    }

    public final void RenderAddCardView(InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1074567767);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.h(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            getRenderer$card_standardRelease().b(c3507s, 0);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C4214d(this, i10, 0);
        }
    }

    public final void RenderStoredCardNewCardView(InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(2030569341);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.h(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            getRenderer$card_standardRelease().d(c3507s, 0);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C4214d(this, i10, 1);
        }
    }

    public final void clearRememberMeToken() {
        l0 l0Var = getPaymentOperationManager$card_standardRelease().f55136a.u;
        l0Var.getClass();
        l0Var.j(null, "save_card_unchecked");
    }

    public final CardMetadata getCurrentCardMetadata() {
        InterfaceC4344b diInjector$card_standardRelease = getDiInjector$card_standardRelease();
        Intrinsics.b(diInjector$card_standardRelease, "null cannot be cast to non-null type com.checkout.components.card.di.injector.CardInjector");
        return (CardMetadata) ((g) ((p7.a) diInjector$card_standardRelease).f53853a.u.get()).f11195i.getValue();
    }

    public final InterfaceC4344b getDiInjector$card_standardRelease() {
        return (InterfaceC4344b) this.diInjector.getValue();
    }

    @Override // com.checkout.components.interfaces.api.BaseComponent
    public ComponentName getName() {
        CheckoutRememberMe checkoutRememberMe = this.f25644a.f54805e;
        return d.H(checkoutRememberMe != null ? checkoutRememberMe.currentScreen() : null, PaymentMethodName.INSTANCE.getCard());
    }

    public final t7.d getPaymentOperationManager$card_standardRelease() {
        return (t7.d) this.paymentOperationManager.getValue();
    }

    public final i getRenderer$card_standardRelease() {
        return (i) this.renderer.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.checkout.components.interfaces.api.AvailabilityAware
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object isAvailable(kotlin.coroutines.Continuation<? super java.lang.Boolean> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof m7.o
            if (r0 == 0) goto L13
            r0 = r5
            m7.o r0 = (m7.o) r0
            int r1 = r0.f51685l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51685l = r1
            goto L18
        L13:
            m7.o r0 = new m7.o
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f51683j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f51685l
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r5)
            goto L43
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            kotlin.ResultKt.a(r5)
            s7.a r5 = r4.f25644a
            com.checkout.components.rememberme.CheckoutRememberMe r5 = r5.f54805e
            if (r5 == 0) goto L43
            r0.f51685l = r3
            java.lang.Object r5 = r5.checkPrefilledData(r0)
            if (r5 != r1) goto L43
            return r1
        L43:
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.checkout.components.card.CardComponent.isAvailable(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.checkout.components.interfaces.api.PaymentMethodComponent
    public boolean isPayButtonRequired() {
        if (!Intrinsics.areEqual(getName(), PaymentMethodName.INSTANCE.getRememberMe())) {
            return !this.f25644a.f54803c;
        }
        CheckoutRememberMe checkoutRememberMe = this.f25644a.f54805e;
        if (checkoutRememberMe != null) {
            return checkoutRememberMe.isPayButtonRequired();
        }
        return false;
    }

    public final Object isReadyForTokenization(Continuation<? super Boolean> continuation) {
        return a0.l((InterfaceC3447i) getPaymentOperationManager$card_standardRelease().f55136a.f11185A.getValue(), continuation);
    }

    public final boolean isTokenizationInProgress() {
        InterfaceC4344b diInjector$card_standardRelease = getDiInjector$card_standardRelease();
        Intrinsics.b(diInjector$card_standardRelease, "null cannot be cast to non-null type com.checkout.components.card.di.injector.CardInjector");
        return ((Boolean) ((g) ((p7.a) diInjector$card_standardRelease).f53853a.u.get()).f11203s.getValue()).booleanValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0088, code lost:
    
        if (r8 == r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0098, code lost:
    
        if (r8 == r1) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.checkout.components.interfaces.api.Validatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object isValid(kotlin.coroutines.Continuation<? super java.lang.Boolean> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof m7.p
            if (r0 == 0) goto L13
            r0 = r8
            m7.p r0 = (m7.p) r0
            int r1 = r0.f51688l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51688l = r1
            goto L18
        L13:
            m7.p r0 = new m7.p
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f51686j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f51688l
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3f
            if (r2 == r5) goto L3b
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.a(r8)
            goto L9b
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L37:
            kotlin.ResultKt.a(r8)
            goto L8b
        L3b:
            kotlin.ResultKt.a(r8)
            return r8
        L3f:
            kotlin.ResultKt.a(r8)
            com.checkout.components.interfaces.model.ComponentName r8 = r7.getName()
            com.checkout.components.interfaces.model.PaymentMethodName$Companion r2 = com.checkout.components.interfaces.model.PaymentMethodName.INSTANCE
            com.checkout.components.interfaces.model.PaymentMethodName r6 = r2.getCard()
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r6)
            if (r6 == 0) goto L60
            t7.d r8 = r7.getPaymentOperationManager$card_standardRelease()
            r0.f51688l = r5
            java.lang.Object r8 = r8.b(r0)
            if (r8 != r1) goto L5f
            goto L9a
        L5f:
            return r8
        L60:
            com.checkout.components.interfaces.model.PaymentMethodName r2 = r2.getRememberMe()
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r2)
            if (r8 == 0) goto La2
            s7.a r8 = r7.f25644a
            com.checkout.components.rememberme.CheckoutRememberMe r8 = r8.f54805e
            if (r8 == 0) goto La2
            com.checkout.components.rememberme.model.SelectedPaymentMethod r2 = r8.selectedPaymentMethod()
            int[] r6 = m7.g.f51658a
            int r2 = r2.ordinal()
            r2 = r6[r2]
            if (r2 != r5) goto L92
            t7.d r8 = r7.getPaymentOperationManager$card_standardRelease()
            r0.f51688l = r4
            java.lang.Object r8 = r8.b(r0)
            if (r8 != r1) goto L8b
            goto L9a
        L8b:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            goto La3
        L92:
            r0.f51688l = r3
            java.lang.Object r8 = r8.isValid(r0)
            if (r8 != r1) goto L9b
        L9a:
            return r1
        L9b:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            goto La3
        La2:
            r8 = 0
        La3:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.checkout.components.card.CardComponent.isValid(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: onSendCardMetaDataRequest-gIAlu-s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m13onSendCardMetaDataRequestgIAlus(java.lang.String r5, kotlin.coroutines.Continuation<? super kotlin.Result<com.checkout.components.interfaces.model.CardMetadata>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof m7.q
            if (r0 == 0) goto L13
            r0 = r6
            m7.q r0 = (m7.q) r0
            int r1 = r0.f51691l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51691l = r1
            goto L18
        L13:
            m7.q r0 = new m7.q
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f51689j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f51691l
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.a(r6)
            kotlin.Result r6 = (kotlin.Result) r6
            java.lang.Object r5 = r6.getValue()
            return r5
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            kotlin.ResultKt.a(r6)
            n7.b r6 = r4.getDiInjector$card_standardRelease()
            java.lang.String r2 = "null cannot be cast to non-null type com.checkout.components.card.di.injector.CardInjector"
            kotlin.jvm.internal.Intrinsics.b(r6, r2)
            p7.a r6 = (p7.a) r6
            o7.b r6 = r6.f53853a
            rh.d r6 = r6.f53428v
            java.lang.Object r6 = r6.get()
            y7.a r6 = (y7.C5324a) r6
            com.checkout.components.card.operations.network.model.CardMetaDataRequest r2 = new com.checkout.components.card.operations.network.model.CardMetaDataRequest
            r2.<init>(r5)
            r0.f51691l = r3
            java.lang.Object r5 = r6.d(r2, r0)
            if (r5 != r1) goto L5d
            return r1
        L5d:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.checkout.components.card.CardComponent.m13onSendCardMetaDataRequestgIAlus(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.checkout.components.interfaces.api.BaseComponent
    public View provideView(View container) {
        Intrinsics.d(container, "container");
        Context context = container.getContext();
        Intrinsics.c(context, "getContext(...)");
        C0929t0 c0929t0 = new C0929t0(context);
        c0929t0.setContent(new C4557b(true, 1920457457, new e(0, this)));
        return c0929t0;
    }

    @Override // com.checkout.components.interfaces.api.PaymentMethodComponent
    public Object submit(Continuation<? super Unit> continuation) {
        CheckoutRememberMe checkoutRememberMe;
        Function1 function1 = getComponentCallback().f5628c;
        if (function1 != null) {
            function1.invoke(this);
        }
        ComponentName name = getName();
        PaymentMethodName.Companion companion = PaymentMethodName.INSTANCE;
        if (Intrinsics.areEqual(name, companion.getCard())) {
            Object c2 = getPaymentOperationManager$card_standardRelease().c(continuation);
            return c2 == h.getCOROUTINE_SUSPENDED() ? c2 : Unit.INSTANCE;
        }
        if (Intrinsics.areEqual(name, companion.getRememberMe()) && (checkoutRememberMe = this.f25644a.f54805e) != null) {
            int i10 = m7.g.f51658a[checkoutRememberMe.selectedPaymentMethod().ordinal()];
            if (i10 == 1) {
                SubmitAddCardPayload submitAddCardPayload = checkoutRememberMe.getSubmitAddCardPayload();
                Object submitWithRememberMe = submitWithRememberMe(submitAddCardPayload.getJwtToken(), submitAddCardPayload.getSetAsDefaultPaymentMethod(), new C3377a(22), continuation);
                if (submitWithRememberMe == h.getCOROUTINE_SUSPENDED()) {
                    return submitWithRememberMe;
                }
            } else if (i10 == 2) {
                Object submitSavedCard = checkoutRememberMe.submitSavedCard(continuation);
                if (submitSavedCard == h.getCOROUTINE_SUSPENDED()) {
                    return submitSavedCard;
                }
            } else if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return Unit.INSTANCE;
    }

    public final Object submitWithRememberMe(String str, boolean z5, Function0<Unit> function0, Continuation<? super Unit> continuation) {
        t7.d paymentOperationManager$card_standardRelease = getPaymentOperationManager$card_standardRelease();
        paymentOperationManager$card_standardRelease.f55136a.u.i(str);
        Object a2 = paymentOperationManager$card_standardRelease.a(PaymentButtonAction.PAYMENT, Boolean.valueOf(z5), function0, false, continuation);
        if (a2 != h.getCOROUTINE_SUSPENDED()) {
            a2 = Unit.INSTANCE;
        }
        return a2 == h.getCOROUTINE_SUSPENDED() ? a2 : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.checkout.components.interfaces.api.Tokenizable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object tokenize(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof m7.r
            if (r0 == 0) goto L13
            r0 = r5
            m7.r r0 = (m7.r) r0
            int r1 = r0.f51694l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51694l = r1
            goto L18
        L13:
            m7.r r0 = new m7.r
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f51692j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f51694l
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r5)
            goto L51
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            kotlin.ResultKt.a(r5)
            com.checkout.components.interfaces.model.ComponentName r5 = r4.getName()
            com.checkout.components.interfaces.model.PaymentMethodName$Companion r2 = com.checkout.components.interfaces.model.PaymentMethodName.INSTANCE
            com.checkout.components.interfaces.model.PaymentMethodName r2 = r2.getCard()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r2)
            if (r5 == 0) goto L54
            t7.d r5 = r4.getPaymentOperationManager$card_standardRelease()
            r0.f51694l = r3
            java.lang.Object r5 = r5.d(r0)
            if (r5 != r1) goto L51
            return r1
        L51:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L54:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.checkout.components.card.CardComponent.tokenize(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void triggerOnChange$card_standardRelease() {
        Function1 function1 = getComponentCallback().f5627b;
        if (function1 != null) {
            function1.invoke(this);
        }
    }

    @Override // com.checkout.components.interfaces.api.PaymentMethodComponent
    public void update(UpdateDetails updateDetails) {
        Intrinsics.d(updateDetails, "updateDetails");
        Function2 function2 = getComponentCallback().f5630e;
        if (function2 != null) {
            function2.invoke(this, com.checkout.components.interfaces.error.a.d(this.f25653j));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a(C4784a c4784a, CardComponent cardComponent) {
        Function1 function1 = c4784a.f54801a.f5628c;
        if (function1 != null) {
            function1.invoke(cardComponent);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i b(CardComponent cardComponent) {
        return new i(cardComponent.f25644a, cardComponent, cardComponent.getDiInjector$card_standardRelease());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t7.d a(CardComponent cardComponent) {
        InterfaceC4344b diInjector$card_standardRelease = cardComponent.getDiInjector$card_standardRelease();
        Intrinsics.b(diInjector$card_standardRelease, "null cannot be cast to non-null type com.checkout.components.card.di.injector.CardInjector");
        p7.a aVar = (p7.a) diInjector$card_standardRelease;
        t7.d dVar = aVar.f53854b;
        if (dVar != null) {
            return dVar;
        }
        t7.b bVar = new t7.b();
        aVar.a(bVar);
        C4490a c4490a = bVar.f55134a;
        if (c4490a != null) {
            C4491b c4491b = ((C4490a) c4490a.get()).f53406b;
            t7.d dVar2 = new t7.d((g) c4491b.u.get(), (B7.a) c4491b.f53409C.get(), c4491b.f53417h, c4491b.f53416g, c4491b.f53414e, c4491b.f53415f);
            aVar.f53854b = dVar2;
            return dVar2;
        }
        Intrinsics.k("subComponentProvider");
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC4344b a(CardComponent cardComponent, b supportedSchemesRepository, U9.a displayCvvRepository) {
        int i10;
        String str;
        String str2;
        String str3;
        C4784a c4784a = cardComponent.f25644a;
        U9.c cVar = c4784a.f54810j;
        Environment environment = cardComponent.f25645b;
        String publicKey = cardComponent.f25646c;
        Context contextWithLocale = cardComponent.n;
        Intrinsics.c(contextWithLocale, "contextWithLocale");
        Map map = cardComponent.f25647d;
        j0 paymentStateFlow = cardComponent.f25648e;
        DesignTokens designTokens = cardComponent.f25650g;
        a logDetails = cardComponent.f25653j;
        c logger = cardComponent.f25652i;
        PaymentButtonAction paymentButtonAction = cardComponent.f25654k;
        cardComponent.f25644a.getClass();
        C4784a c4784a2 = cardComponent.f25644a;
        CheckoutRememberMe checkoutRememberMe = c4784a2.f54805e;
        Locale locale = cardComponent.f25651h;
        G8.g gVar = c4784a2.f54807g;
        CardScanner cardScanner = c4784a2.f54808h;
        o oVar = c4784a.f54801a;
        Function2 function2 = oVar.f5631f;
        K k10 = function2 != null ? new K(function2, null, 2) : null;
        Function1 function1 = oVar.f5632g;
        C0164u0 c0164u0 = function1 != null ? new C0164u0(4, function1) : null;
        I i11 = new I(0, cardComponent, CardComponent.class, "triggerOnChange", "triggerOnChange$card_standardRelease()V", 0, 23);
        Function2 onTokenResult = cardComponent.f25649f;
        Function2 function22 = oVar.f5630e;
        W7.h hVar = function22 != null ? new W7.h(19, function22, cardComponent) : null;
        Function2 function23 = oVar.f5634i;
        f fVar = function23 != null ? new f(function23, cardComponent, null, 9) : null;
        C3927b c3927b = new C3927b(7, c4784a, cardComponent);
        Intrinsics.d(onTokenResult, "onTokenResult");
        PaymentStateWriter paymentStateWriter = cardComponent.f25644a.f54812l;
        Intrinsics.d(supportedSchemesRepository, "supportedSchemesRepository");
        Intrinsics.d(displayCvvRepository, "displayCvvRepository");
        Intrinsics.d(environment, "environment");
        Intrinsics.d(publicKey, "publicKey");
        Intrinsics.d(paymentStateFlow, "paymentStateFlow");
        Intrinsics.d(logDetails, "logDetails");
        Intrinsics.d(logger, "logger");
        Intrinsics.d(paymentButtonAction, "paymentButtonAction");
        Intrinsics.d(locale, "locale");
        Intrinsics.d(paymentStateWriter, "paymentStateWriter");
        Regex regex = R7.b.f13785a;
        int[] iArr = R7.a.f13784a;
        int i12 = iArr[environment.ordinal()];
        if (i12 != 1) {
            i10 = 2;
            if (i12 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str = "https://api.checkout.com/tokens";
        } else {
            i10 = 2;
            str = "https://api.sandbox.checkout.com/tokens";
        }
        String str4 = str;
        int i13 = iArr[environment.ordinal()];
        if (i13 == 1) {
            str2 = "https://card-acquisition-gateway.sandbox.checkout.com/tokens";
        } else if (i13 == i10) {
            str2 = "https://card-acquisition-gateway.checkout.com/tokens";
        } else {
            throw new NoWhenBranchMatchedException();
        }
        int i14 = iArr[environment.ordinal()];
        if (i14 == 1) {
            str3 = "https://card-acquisition-gateway.sandbox.checkout.com/card-metadata";
        } else if (i14 == i10) {
            str3 = "https://card-acquisition-gateway.checkout.com/card-metadata";
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return new p7.a(new C4491b(new C4430a(18), new C4430a(20), new C4430a(19), new C4430a(21), new C4430a(16), new C4430a(17), new C4430a(15), cVar, supportedSchemesRepository, displayCvvRepository, str4, str2, str3, publicKey, contextWithLocale, map, onTokenResult, paymentStateFlow, designTokens, logDetails, logger, locale, gVar, cardScanner, paymentButtonAction, k10, c0164u0, i11, hVar, c3927b, fVar, paymentStateWriter, checkoutRememberMe));
    }

    public /* synthetic */ CardComponent(C4784a c4784a, Environment environment, String str, Context context, Map map, j0 j0Var, Function2 function2, b bVar, U9.a aVar, DesignTokens designTokens, Locale locale, c cVar, a aVar2, PaymentButtonAction paymentButtonAction, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(c4784a, environment, str, context, map, j0Var, function2, bVar, aVar, (i10 & 512) != 0 ? null : designTokens, locale, cVar, aVar2, paymentButtonAction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CallbackResult a(Function1 function1, CardMetadata cardMetadata) {
        Intrinsics.d(cardMetadata, "cardMetadata");
        return (CallbackResult) function1.invoke(cardMetadata);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a(Function2 function2, CardComponent cardComponent, CheckoutError error) {
        Intrinsics.d(error, "error");
        function2.invoke(cardComponent, error);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a() {
        return Unit.INSTANCE;
    }
}
