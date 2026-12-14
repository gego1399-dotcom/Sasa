package com.checkout.components.rememberme;

import B9.t;
import F9.b;
import F9.c;
import K8.a;
import Tc.e;
import android.content.Context;
import com.checkout.components.interfaces.Environment;
import com.checkout.components.interfaces.component.CardCvvComponentFactory;
import com.checkout.components.interfaces.error.CheckoutError;
import com.checkout.components.interfaces.localisation.ComponentTranslationKey;
import com.checkout.components.interfaces.localisation.Locale;
import com.checkout.components.interfaces.model.CardTypeName;
import com.checkout.components.interfaces.model.PayRequestPayload;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.ui.model.CardScheme;
import dl.G;
import gl.InterfaceC3432T;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryEvent;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ¿\u0001\u0010-\u001a\u00020,2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00102\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u001a\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001aj\u0004\u0018\u0001`\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/checkout/components/rememberme/CheckoutRememberMeFactory;", "", "", "publicKey", "Lcom/checkout/components/interfaces/Environment;", SentryBaseEvent.JsonKeys.ENVIRONMENT, "Lcom/checkout/components/interfaces/uicustomisation/designtoken/DesignTokens;", "designTokens", "<init>", "(Ljava/lang/String;Lcom/checkout/components/interfaces/Environment;Lcom/checkout/components/interfaces/uicustomisation/designtoken/DesignTokens;)V", "LF9/c;", "config", "Lkotlin/Function1;", "Lcom/checkout/components/interfaces/model/PayRequestPayload$RememberMe;", "", "onPayRememberMe", "", "Lcom/checkout/components/ui/model/CardScheme;", "supportedSchemes", "Lcom/checkout/components/interfaces/model/CardTypeName;", "supportedTypes", "Lgl/T;", "Lcom/checkout/components/interfaces/model/PaymentState;", "paymentStateFlow", "Lcom/checkout/components/interfaces/localisation/Locale;", "locale", "", "Lcom/checkout/components/interfaces/localisation/ComponentTranslationKey;", "Lcom/checkout/components/interfaces/localisation/Translation;", "translation", "Landroid/content/Context;", "context", "LF9/b;", "callback", "Lcom/checkout/components/interfaces/error/CheckoutError;", "onError", "LK8/a;", "logDetails", "LK8/c;", SentryEvent.JsonKeys.LOGGER, "Ldl/G;", "networkScope", "Lcom/checkout/components/interfaces/component/CardCvvComponentFactory;", "cvvComponentFactory", "Lcom/checkout/components/rememberme/CheckoutRememberMe;", "create", "(LF9/c;Lkotlin/jvm/functions/Function1;Ljava/util/List;Ljava/util/List;Lgl/T;Lcom/checkout/components/interfaces/localisation/Locale;Ljava/util/Map;Landroid/content/Context;LF9/b;Lkotlin/jvm/functions/Function1;LK8/a;LK8/c;Ldl/G;Lcom/checkout/components/interfaces/component/CardCvvComponentFactory;)Lcom/checkout/components/rememberme/CheckoutRememberMe;", "rememberme_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CheckoutRememberMeFactory {
    public static final int $stable = DesignTokens.$stable;

    /* renamed from: a, reason: collision with root package name */
    private final String f26330a;

    /* renamed from: b, reason: collision with root package name */
    private final Environment f26331b;

    /* renamed from: c, reason: collision with root package name */
    private final DesignTokens f26332c;

    public CheckoutRememberMeFactory(String publicKey, Environment environment, DesignTokens designTokens) {
        Intrinsics.d(publicKey, "publicKey");
        Intrinsics.d(environment, "environment");
        this.f26330a = publicKey;
        this.f26331b = environment;
        this.f26332c = designTokens;
    }

    public final CheckoutRememberMe create(c config, Function1<? super PayRequestPayload.RememberMe, Unit> onPayRememberMe, List<? extends CardScheme> supportedSchemes, List<? extends CardTypeName> supportedTypes, InterfaceC3432T paymentStateFlow, Locale locale, Map<ComponentTranslationKey, String> translation, Context context, b callback, Function1<? super CheckoutError, Unit> onError, a logDetails, K8.c logger, G networkScope, CardCvvComponentFactory cvvComponentFactory) {
        Intrinsics.d(onPayRememberMe, "onPayRememberMe");
        Intrinsics.d(supportedSchemes, "supportedSchemes");
        Intrinsics.d(supportedTypes, "supportedTypes");
        Intrinsics.d(paymentStateFlow, "paymentStateFlow");
        Intrinsics.d(locale, "locale");
        Intrinsics.d(context, "context");
        Intrinsics.d(callback, "callback");
        Intrinsics.d(logDetails, "logDetails");
        Intrinsics.d(logger, "logger");
        Intrinsics.d(networkScope, "networkScope");
        Intrinsics.d(cvvComponentFactory, "cvvComponentFactory");
        Environment environment = this.f26331b;
        environment.getClass();
        String str = this.f26330a;
        str.getClass();
        return new CheckoutRememberMe(new t(new e(16), new e(21), new e(11), new e(18), new e(22), new e(17), new e(14), new e(10), str, environment, context, config, supportedSchemes, supportedTypes, this.f26332c, onPayRememberMe, paymentStateFlow, translation, logger, callback, locale, onError, logDetails, networkScope, cvvComponentFactory));
    }
}
