package com.checkout.components.interfaces.model;

import android.content.Context;
import com.checkout.components.interfaces.component.CardCvvTokenizeHandler;
import com.checkout.components.interfaces.localisation.ComponentTranslationKey;
import com.checkout.components.interfaces.model.ComponentName;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import q1.t;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u001c\b\u0002\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bj\u0004\u0018\u0001`\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ$\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bj\u0004\u0018\u0001`\u000bHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b!\u0010\"Jl\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u001c\b\u0002\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bj\u0004\u0018\u0001`\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0011HÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010(\u001a\u00020'HÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010-\u001a\u00020,2\b\u0010+\u001a\u0004\u0018\u00010*HÖ\u0003¢\u0006\u0004\b-\u0010.R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u0010\u001aR+\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bj\u0004\u0018\u0001`\u000b8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010\u001cR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010\u001eR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010 R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010\"¨\u0006D"}, d2 = {"Lcom/checkout/components/interfaces/model/CardCvvComponentConfig;", "Lcom/checkout/components/interfaces/model/ComponentConfig;", "Lcom/checkout/components/interfaces/model/ComponentName$CardCvv;", "name", "Landroid/content/Context;", "context", "Ljava/util/Locale;", "locale", "", "Lcom/checkout/components/interfaces/localisation/ComponentTranslationKey;", "", "Lcom/checkout/components/interfaces/localisation/Translation;", "translation", "Lcom/checkout/components/interfaces/uicustomisation/designtoken/DesignTokens;", "appearance", "Lcom/checkout/components/interfaces/component/CardCvvTokenizeHandler;", "cardCvvTokenizeHandler", "Lq1/t;", "layoutDirection", "<init>", "(Lcom/checkout/components/interfaces/model/ComponentName$CardCvv;Landroid/content/Context;Ljava/util/Locale;Ljava/util/Map;Lcom/checkout/components/interfaces/uicustomisation/designtoken/DesignTokens;Lcom/checkout/components/interfaces/component/CardCvvTokenizeHandler;Lq1/t;)V", "component1", "()Lcom/checkout/components/interfaces/model/ComponentName$CardCvv;", "component2", "()Landroid/content/Context;", "component3", "()Ljava/util/Locale;", "component4", "()Ljava/util/Map;", "component5", "()Lcom/checkout/components/interfaces/uicustomisation/designtoken/DesignTokens;", "component6", "()Lcom/checkout/components/interfaces/component/CardCvvTokenizeHandler;", "component7", "()Lq1/t;", "copy", "(Lcom/checkout/components/interfaces/model/ComponentName$CardCvv;Landroid/content/Context;Ljava/util/Locale;Ljava/util/Map;Lcom/checkout/components/interfaces/uicustomisation/designtoken/DesignTokens;Lcom/checkout/components/interfaces/component/CardCvvTokenizeHandler;Lq1/t;)Lcom/checkout/components/interfaces/model/CardCvvComponentConfig;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/checkout/components/interfaces/model/ComponentName$CardCvv;", "getName", "b", "Landroid/content/Context;", "getContext", "c", "Ljava/util/Locale;", "getLocale", "d", "Ljava/util/Map;", "getTranslation", "e", "Lcom/checkout/components/interfaces/uicustomisation/designtoken/DesignTokens;", "getAppearance", "f", "Lcom/checkout/components/interfaces/component/CardCvvTokenizeHandler;", "getCardCvvTokenizeHandler", "g", "Lq1/t;", "getLayoutDirection", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CardCvvComponentConfig implements ComponentConfig {
    public static final int $stable = 8;

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ComponentName.CardCvv name;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Locale locale;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Map translation;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final DesignTokens appearance;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final CardCvvTokenizeHandler cardCvvTokenizeHandler;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final t layoutDirection;

    public CardCvvComponentConfig(ComponentName.CardCvv name, Context context, Locale locale, Map<ComponentTranslationKey, String> map, DesignTokens designTokens, CardCvvTokenizeHandler cardCvvTokenizeHandler, t layoutDirection) {
        Intrinsics.d(name, "name");
        Intrinsics.d(context, "context");
        Intrinsics.d(locale, "locale");
        Intrinsics.d(cardCvvTokenizeHandler, "cardCvvTokenizeHandler");
        Intrinsics.d(layoutDirection, "layoutDirection");
        this.name = name;
        this.context = context;
        this.locale = locale;
        this.translation = map;
        this.appearance = designTokens;
        this.cardCvvTokenizeHandler = cardCvvTokenizeHandler;
        this.layoutDirection = layoutDirection;
    }

    public static /* synthetic */ CardCvvComponentConfig copy$default(CardCvvComponentConfig cardCvvComponentConfig, ComponentName.CardCvv cardCvv, Context context, Locale locale, Map map, DesignTokens designTokens, CardCvvTokenizeHandler cardCvvTokenizeHandler, t tVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cardCvv = cardCvvComponentConfig.name;
        }
        if ((i10 & 2) != 0) {
            context = cardCvvComponentConfig.context;
        }
        if ((i10 & 4) != 0) {
            locale = cardCvvComponentConfig.locale;
        }
        if ((i10 & 8) != 0) {
            map = cardCvvComponentConfig.translation;
        }
        if ((i10 & 16) != 0) {
            designTokens = cardCvvComponentConfig.appearance;
        }
        if ((i10 & 32) != 0) {
            cardCvvTokenizeHandler = cardCvvComponentConfig.cardCvvTokenizeHandler;
        }
        if ((i10 & 64) != 0) {
            tVar = cardCvvComponentConfig.layoutDirection;
        }
        CardCvvTokenizeHandler cardCvvTokenizeHandler2 = cardCvvTokenizeHandler;
        t tVar2 = tVar;
        DesignTokens designTokens2 = designTokens;
        Locale locale2 = locale;
        return cardCvvComponentConfig.copy(cardCvv, context, locale2, map, designTokens2, cardCvvTokenizeHandler2, tVar2);
    }

    /* renamed from: component1, reason: from getter */
    public final ComponentName.CardCvv getName() {
        return this.name;
    }

    /* renamed from: component2, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* renamed from: component3, reason: from getter */
    public final Locale getLocale() {
        return this.locale;
    }

    public final Map<ComponentTranslationKey, String> component4() {
        return this.translation;
    }

    /* renamed from: component5, reason: from getter */
    public final DesignTokens getAppearance() {
        return this.appearance;
    }

    /* renamed from: component6, reason: from getter */
    public final CardCvvTokenizeHandler getCardCvvTokenizeHandler() {
        return this.cardCvvTokenizeHandler;
    }

    /* renamed from: component7, reason: from getter */
    public final t getLayoutDirection() {
        return this.layoutDirection;
    }

    public final CardCvvComponentConfig copy(ComponentName.CardCvv name, Context context, Locale locale, Map<ComponentTranslationKey, String> translation, DesignTokens appearance, CardCvvTokenizeHandler cardCvvTokenizeHandler, t layoutDirection) {
        Intrinsics.d(name, "name");
        Intrinsics.d(context, "context");
        Intrinsics.d(locale, "locale");
        Intrinsics.d(cardCvvTokenizeHandler, "cardCvvTokenizeHandler");
        Intrinsics.d(layoutDirection, "layoutDirection");
        return new CardCvvComponentConfig(name, context, locale, translation, appearance, cardCvvTokenizeHandler, layoutDirection);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardCvvComponentConfig)) {
            return false;
        }
        CardCvvComponentConfig cardCvvComponentConfig = (CardCvvComponentConfig) other;
        return Intrinsics.areEqual(this.name, cardCvvComponentConfig.name) && Intrinsics.areEqual(this.context, cardCvvComponentConfig.context) && Intrinsics.areEqual(this.locale, cardCvvComponentConfig.locale) && Intrinsics.areEqual(this.translation, cardCvvComponentConfig.translation) && Intrinsics.areEqual(this.appearance, cardCvvComponentConfig.appearance) && Intrinsics.areEqual(this.cardCvvTokenizeHandler, cardCvvComponentConfig.cardCvvTokenizeHandler) && this.layoutDirection == cardCvvComponentConfig.layoutDirection;
    }

    public final DesignTokens getAppearance() {
        return this.appearance;
    }

    public final CardCvvTokenizeHandler getCardCvvTokenizeHandler() {
        return this.cardCvvTokenizeHandler;
    }

    public final Context getContext() {
        return this.context;
    }

    public final t getLayoutDirection() {
        return this.layoutDirection;
    }

    public final Locale getLocale() {
        return this.locale;
    }

    public final ComponentName.CardCvv getName() {
        return this.name;
    }

    public final Map<ComponentTranslationKey, String> getTranslation() {
        return this.translation;
    }

    public final int hashCode() {
        int hashCode = (this.locale.hashCode() + ((this.context.hashCode() + (this.name.hashCode() * 31)) * 31)) * 31;
        Map map = this.translation;
        int hashCode2 = (hashCode + (map == null ? 0 : map.hashCode())) * 31;
        DesignTokens designTokens = this.appearance;
        return this.layoutDirection.hashCode() + ((this.cardCvvTokenizeHandler.hashCode() + ((hashCode2 + (designTokens != null ? designTokens.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        return "CardCvvComponentConfig(name=" + this.name + ", context=" + this.context + ", locale=" + this.locale + ", translation=" + this.translation + ", appearance=" + this.appearance + ", cardCvvTokenizeHandler=" + this.cardCvvTokenizeHandler + ", layoutDirection=" + this.layoutDirection + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ CardCvvComponentConfig(com.checkout.components.interfaces.model.ComponentName.CardCvv r2, android.content.Context r3, java.util.Locale r4, java.util.Map r5, com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens r6, com.checkout.components.interfaces.component.CardCvvTokenizeHandler r7, q1.t r8, int r9, kotlin.jvm.internal.DefaultConstructorMarker r10) {
        /*
            r1 = this;
            r10 = r9 & 8
            r0 = 0
            if (r10 == 0) goto L6
            r5 = r0
        L6:
            r10 = r9 & 16
            if (r10 == 0) goto Lb
            r6 = r0
        Lb:
            r10 = r9 & 32
            if (r10 == 0) goto L16
            G8.k r7 = com.checkout.components.interfaces.component.CardCvvTokenizeHandler.Companion
            r7.getClass()
            G8.y r7 = G8.y.f5673a
        L16:
            r9 = r9 & 64
            if (r9 == 0) goto L1e
            q1.t r8 = com.checkout.components.interfaces.model.CardCvvComponentConfigKt.access$toLayoutDirection(r4)
        L1e:
            r9 = r8
            r8 = r7
            r7 = r6
            r6 = r5
            r5 = r4
            r4 = r3
            r3 = r2
            r2 = r1
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.checkout.components.interfaces.model.CardCvvComponentConfig.<init>(com.checkout.components.interfaces.model.ComponentName$CardCvv, android.content.Context, java.util.Locale, java.util.Map, com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens, com.checkout.components.interfaces.component.CardCvvTokenizeHandler, q1.t, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
