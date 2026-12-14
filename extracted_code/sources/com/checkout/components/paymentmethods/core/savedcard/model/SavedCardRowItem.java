package com.checkout.components.paymentmethods.core.savedcard.model;

import A.B;
import W9.p;
import Z9.c;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.huawei.hms.push.constant.RemoteMessageConst;
import io.sentry.protocol.User;
import j0.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000b\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b \u0010\u001fJ\u0010\u0010!\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b!\u0010\u001fJ\u0010\u0010\"\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b$\u0010#J\u0010\u0010%\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b%\u0010#J\u0010\u0010&\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b(\u0010#J\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012HÆ\u0003¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b+\u0010\u001fJ\u0018\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b,\u0010-J¬\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000b2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00072\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012HÆ\u0001¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b0\u0010\u001aJ\u0010\u00102\u001a\u000201HÖ\u0001¢\u0006\u0004\b2\u00103J\u001a\u00105\u001a\u00020\u00072\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b5\u00106R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00107\u001a\u0004\b8\u0010\u001aR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00107\u001a\u0004\b9\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010:\u001a\u0004\b;\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010<\u001a\u0004\b\b\u0010\u001fR\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010<\u001a\u0004\b\t\u0010\u001fR\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\n\u0010<\u001a\u0004\b\n\u0010\u001fR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010=\u001a\u0004\b>\u0010#R\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010=\u001a\u0004\b?\u0010#R\u0017\u0010\u000e\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010=\u001a\u0004\b@\u0010#R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010A\u001a\u0004\bB\u0010'R\u0017\u0010\u0011\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010=\u001a\u0004\bC\u0010#R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\f\n\u0004\b\u0014\u0010D\u001a\u0004\bE\u0010*R\u0017\u0010\u0015\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010<\u001a\u0004\bF\u0010\u001fR\u001f\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0016\u0010G\u001a\u0004\bH\u0010-¨\u0006I"}, d2 = {"Lcom/checkout/components/paymentmethods/core/savedcard/model/SavedCardRowItem;", "", "", User.JsonKeys.ID, "bin", "Lcom/checkout/components/paymentmethods/core/savedcard/model/SchemeImageStyle;", "cardImageStyles", "", "isDefault", "isSupported", "isExpired", "LW9/p;", "expiredLabelViewItem", "defaultLabelViewItem", "textLabelItem", "LZ9/c;", "infoImageStyle", "infoLabelItem", "Lkotlin/Function0;", "", "onClick", "showCvvInputField", RemoteMessageConst.Notification.CONTENT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/checkout/components/paymentmethods/core/savedcard/model/SchemeImageStyle;ZZZLW9/p;LW9/p;LW9/p;LZ9/c;LW9/p;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function2;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/checkout/components/paymentmethods/core/savedcard/model/SchemeImageStyle;", "component4", "()Z", "component5", "component6", "component7", "()LW9/p;", "component8", "component9", "component10", "()LZ9/c;", "component11", "component12", "()Lkotlin/jvm/functions/Function0;", "component13", "component14", "()Lkotlin/jvm/functions/Function2;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/checkout/components/paymentmethods/core/savedcard/model/SchemeImageStyle;ZZZLW9/p;LW9/p;LW9/p;LZ9/c;LW9/p;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function2;)Lcom/checkout/components/paymentmethods/core/savedcard/model/SavedCardRowItem;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getBin", "Lcom/checkout/components/paymentmethods/core/savedcard/model/SchemeImageStyle;", "getCardImageStyles", "Z", "LW9/p;", "getExpiredLabelViewItem", "getDefaultLabelViewItem", "getTextLabelItem", "LZ9/c;", "getInfoImageStyle", "getInfoLabelItem", "Lkotlin/jvm/functions/Function0;", "getOnClick", "getShowCvvInputField", "Lkotlin/jvm/functions/Function2;", "getContent", "payment-methods-core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class SavedCardRowItem {
    public static final int $stable = 0;
    private final String bin;
    private final SchemeImageStyle cardImageStyles;
    private final Function2 content;
    private final p defaultLabelViewItem;
    private final p expiredLabelViewItem;
    private final String id;
    private final c infoImageStyle;
    private final p infoLabelItem;
    private final boolean isDefault;
    private final boolean isExpired;
    private final boolean isSupported;
    private final Function0<Unit> onClick;
    private final boolean showCvvInputField;
    private final p textLabelItem;

    public SavedCardRowItem(String id2, String str, SchemeImageStyle cardImageStyles, boolean z5, boolean z6, boolean z10, p expiredLabelViewItem, p defaultLabelViewItem, p textLabelItem, c infoImageStyle, p infoLabelItem, Function0<Unit> onClick, boolean z11, Function2 function2) {
        Intrinsics.d(id2, "id");
        Intrinsics.d(cardImageStyles, "cardImageStyles");
        Intrinsics.d(expiredLabelViewItem, "expiredLabelViewItem");
        Intrinsics.d(defaultLabelViewItem, "defaultLabelViewItem");
        Intrinsics.d(textLabelItem, "textLabelItem");
        Intrinsics.d(infoImageStyle, "infoImageStyle");
        Intrinsics.d(infoLabelItem, "infoLabelItem");
        Intrinsics.d(onClick, "onClick");
        this.id = id2;
        this.bin = str;
        this.cardImageStyles = cardImageStyles;
        this.isDefault = z5;
        this.isSupported = z6;
        this.isExpired = z10;
        this.expiredLabelViewItem = expiredLabelViewItem;
        this.defaultLabelViewItem = defaultLabelViewItem;
        this.textLabelItem = textLabelItem;
        this.infoImageStyle = infoImageStyle;
        this.infoLabelItem = infoLabelItem;
        this.onClick = onClick;
        this.showCvvInputField = z11;
        this.content = function2;
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final c getInfoImageStyle() {
        return this.infoImageStyle;
    }

    /* renamed from: component11, reason: from getter */
    public final p getInfoLabelItem() {
        return this.infoLabelItem;
    }

    public final Function0<Unit> component12() {
        return this.onClick;
    }

    /* renamed from: component13, reason: from getter */
    public final boolean getShowCvvInputField() {
        return this.showCvvInputField;
    }

    /* renamed from: component14, reason: from getter */
    public final Function2 getContent() {
        return this.content;
    }

    /* renamed from: component2, reason: from getter */
    public final String getBin() {
        return this.bin;
    }

    /* renamed from: component3, reason: from getter */
    public final SchemeImageStyle getCardImageStyles() {
        return this.cardImageStyles;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsDefault() {
        return this.isDefault;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsSupported() {
        return this.isSupported;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getIsExpired() {
        return this.isExpired;
    }

    /* renamed from: component7, reason: from getter */
    public final p getExpiredLabelViewItem() {
        return this.expiredLabelViewItem;
    }

    /* renamed from: component8, reason: from getter */
    public final p getDefaultLabelViewItem() {
        return this.defaultLabelViewItem;
    }

    /* renamed from: component9, reason: from getter */
    public final p getTextLabelItem() {
        return this.textLabelItem;
    }

    public final SavedCardRowItem copy(String id2, String bin, SchemeImageStyle cardImageStyles, boolean isDefault, boolean isSupported, boolean isExpired, p expiredLabelViewItem, p defaultLabelViewItem, p textLabelItem, c infoImageStyle, p infoLabelItem, Function0<Unit> onClick, boolean showCvvInputField, Function2 content) {
        Intrinsics.d(id2, "id");
        Intrinsics.d(cardImageStyles, "cardImageStyles");
        Intrinsics.d(expiredLabelViewItem, "expiredLabelViewItem");
        Intrinsics.d(defaultLabelViewItem, "defaultLabelViewItem");
        Intrinsics.d(textLabelItem, "textLabelItem");
        Intrinsics.d(infoImageStyle, "infoImageStyle");
        Intrinsics.d(infoLabelItem, "infoLabelItem");
        Intrinsics.d(onClick, "onClick");
        return new SavedCardRowItem(id2, bin, cardImageStyles, isDefault, isSupported, isExpired, expiredLabelViewItem, defaultLabelViewItem, textLabelItem, infoImageStyle, infoLabelItem, onClick, showCvvInputField, content);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SavedCardRowItem)) {
            return false;
        }
        SavedCardRowItem savedCardRowItem = (SavedCardRowItem) other;
        return Intrinsics.areEqual(this.id, savedCardRowItem.id) && Intrinsics.areEqual(this.bin, savedCardRowItem.bin) && Intrinsics.areEqual(this.cardImageStyles, savedCardRowItem.cardImageStyles) && this.isDefault == savedCardRowItem.isDefault && this.isSupported == savedCardRowItem.isSupported && this.isExpired == savedCardRowItem.isExpired && Intrinsics.areEqual(this.expiredLabelViewItem, savedCardRowItem.expiredLabelViewItem) && Intrinsics.areEqual(this.defaultLabelViewItem, savedCardRowItem.defaultLabelViewItem) && Intrinsics.areEqual(this.textLabelItem, savedCardRowItem.textLabelItem) && Intrinsics.areEqual(this.infoImageStyle, savedCardRowItem.infoImageStyle) && Intrinsics.areEqual(this.infoLabelItem, savedCardRowItem.infoLabelItem) && Intrinsics.areEqual(this.onClick, savedCardRowItem.onClick) && this.showCvvInputField == savedCardRowItem.showCvvInputField && Intrinsics.areEqual(this.content, savedCardRowItem.content);
    }

    public final String getBin() {
        return this.bin;
    }

    public final SchemeImageStyle getCardImageStyles() {
        return this.cardImageStyles;
    }

    public final Function2 getContent() {
        return this.content;
    }

    public final p getDefaultLabelViewItem() {
        return this.defaultLabelViewItem;
    }

    public final p getExpiredLabelViewItem() {
        return this.expiredLabelViewItem;
    }

    public final String getId() {
        return this.id;
    }

    public final c getInfoImageStyle() {
        return this.infoImageStyle;
    }

    public final p getInfoLabelItem() {
        return this.infoLabelItem;
    }

    public final Function0<Unit> getOnClick() {
        return this.onClick;
    }

    public final boolean getShowCvvInputField() {
        return this.showCvvInputField;
    }

    public final p getTextLabelItem() {
        return this.textLabelItem;
    }

    public int hashCode() {
        int hashCode = this.id.hashCode() * 31;
        String str = this.bin;
        int h6 = B.h((this.onClick.hashCode() + AbstractC1704b.e(this.infoLabelItem, (this.infoImageStyle.hashCode() + AbstractC1704b.e(this.textLabelItem, AbstractC1704b.e(this.defaultLabelViewItem, AbstractC1704b.e(this.expiredLabelViewItem, B.h(B.h(B.h((this.cardImageStyles.hashCode() + ((hashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31, 31, this.isDefault), 31, this.isSupported), 31, this.isExpired), 31), 31), 31)) * 31, 31)) * 31, 31, this.showCvvInputField);
        Function2 function2 = this.content;
        return h6 + (function2 != null ? function2.hashCode() : 0);
    }

    public final boolean isDefault() {
        return this.isDefault;
    }

    public final boolean isExpired() {
        return this.isExpired;
    }

    public final boolean isSupported() {
        return this.isSupported;
    }

    public String toString() {
        String str = this.id;
        String str2 = this.bin;
        SchemeImageStyle schemeImageStyle = this.cardImageStyles;
        boolean z5 = this.isDefault;
        boolean z6 = this.isSupported;
        boolean z10 = this.isExpired;
        p pVar = this.expiredLabelViewItem;
        p pVar2 = this.defaultLabelViewItem;
        p pVar3 = this.textLabelItem;
        c cVar = this.infoImageStyle;
        p pVar4 = this.infoLabelItem;
        Function0<Unit> function0 = this.onClick;
        boolean z11 = this.showCvvInputField;
        Function2 function2 = this.content;
        StringBuilder p10 = f.p("SavedCardRowItem(id=", str, ", bin=", str2, ", cardImageStyles=");
        p10.append(schemeImageStyle);
        p10.append(", isDefault=");
        p10.append(z5);
        p10.append(", isSupported=");
        p10.append(z6);
        p10.append(", isExpired=");
        p10.append(z10);
        p10.append(", expiredLabelViewItem=");
        p10.append(pVar);
        p10.append(", defaultLabelViewItem=");
        p10.append(pVar2);
        p10.append(", textLabelItem=");
        p10.append(pVar3);
        p10.append(", infoImageStyle=");
        p10.append(cVar);
        p10.append(", infoLabelItem=");
        p10.append(pVar4);
        p10.append(", onClick=");
        p10.append(function0);
        p10.append(", showCvvInputField=");
        p10.append(z11);
        p10.append(", content=");
        p10.append(function2);
        p10.append(")");
        return p10.toString();
    }

    public /* synthetic */ SavedCardRowItem(String str, String str2, SchemeImageStyle schemeImageStyle, boolean z5, boolean z6, boolean z10, p pVar, p pVar2, p pVar3, c cVar, p pVar4, Function0 function0, boolean z11, Function2 function2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : str2, schemeImageStyle, z5, z6, z10, pVar, pVar2, pVar3, cVar, pVar4, function0, z11, (i10 & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) != 0 ? null : function2);
    }
}
