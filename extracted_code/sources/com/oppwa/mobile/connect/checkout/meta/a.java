package com.oppwa.mobile.connect.checkout.meta;

import Rh.C;
import com.oppwa.mobile.connect.utils.Utils;
import com.samsung.android.sdk.samsungpay.v2.payment.CardInfo;
import com.samsung.android.sdk.samsungpay.v2.payment.CustomSheetPaymentInfo;
import com.samsung.android.sdk.samsungpay.v2.payment.sheet.CustomSheet;
import com.samsung.android.sdk.samsungpay.v2.payment.sheet.SheetControl;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import java.util.function.Function;

/* loaded from: classes4.dex */
class a {

    /* renamed from: a, reason: collision with root package name */
    private final CustomSheetPaymentInfo f39363a;

    public a(CustomSheetPaymentInfo customSheetPaymentInfo) {
        this.f39363a = customSheetPaymentInfo;
    }

    private boolean a(CustomSheetPaymentInfo customSheetPaymentInfo, CustomSheetPaymentInfo customSheetPaymentInfo2) {
        if (customSheetPaymentInfo == customSheetPaymentInfo2) {
            return true;
        }
        return customSheetPaymentInfo != null && customSheetPaymentInfo2 != null && Objects.equals(customSheetPaymentInfo.getVersion(), customSheetPaymentInfo2.getVersion()) && Objects.equals(customSheetPaymentInfo.getMerchantId(), customSheetPaymentInfo2.getMerchantId()) && Objects.equals(customSheetPaymentInfo.getMerchantName(), customSheetPaymentInfo2.getMerchantName()) && Objects.equals(customSheetPaymentInfo.getOrderNumber(), customSheetPaymentInfo2.getOrderNumber()) && customSheetPaymentInfo.getPaymentProtocol() == customSheetPaymentInfo2.getPaymentProtocol() && customSheetPaymentInfo.getAddressInPaymentSheet() == customSheetPaymentInfo2.getAddressInPaymentSheet() && Objects.equals(customSheetPaymentInfo.getAllowedCardBrands(), customSheetPaymentInfo2.getAllowedCardBrands()) && a(customSheetPaymentInfo.getCardInfo(), customSheetPaymentInfo2.getCardInfo()) && customSheetPaymentInfo.getIsCardHolderNameRequired() == customSheetPaymentInfo2.getIsCardHolderNameRequired() && customSheetPaymentInfo.getIsRecurring() == customSheetPaymentInfo2.getIsRecurring() && Objects.equals(customSheetPaymentInfo.getMerchantCountryCode(), customSheetPaymentInfo2.getMerchantCountryCode()) && a(customSheetPaymentInfo.getCustomSheet(), customSheetPaymentInfo2.getCustomSheet()) && Utils.equals(customSheetPaymentInfo.getExtraPaymentInfo(), customSheetPaymentInfo2.getExtraPaymentInfo());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer b(CardInfo cardInfo) {
        return Integer.valueOf(((Integer) Optional.ofNullable(cardInfo.getCardMetaData()).map(new f(5)).orElse(0)).intValue() + Objects.hash(cardInfo.getCardId(), cardInfo.getBrand()));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return a(this.f39363a, ((a) obj).f39363a);
    }

    public int hashCode() {
        return Objects.hash(this.f39363a.getVersion(), this.f39363a.getMerchantId(), this.f39363a.getMerchantName(), this.f39363a.getOrderNumber(), this.f39363a.getPaymentProtocol(), this.f39363a.getAddressInPaymentSheet(), this.f39363a.getAllowedCardBrands(), Boolean.valueOf(this.f39363a.getIsCardHolderNameRequired()), Boolean.valueOf(this.f39363a.getIsRecurring()), this.f39363a.getMerchantCountryCode()) + a() + c() + e();
    }

    public String toString() {
        return "CustomSheetPaymentInfo{version='" + this.f39363a.getVersion() + "', merchantId='" + this.f39363a.getMerchantId() + "', merchantName='" + this.f39363a.getMerchantName() + "', orderNumber='" + this.f39363a.getOrderNumber() + "', paymentProtocol=" + this.f39363a.getPaymentProtocol() + ", addressInPaymentSheet=" + this.f39363a.getAddressInPaymentSheet() + ", allowedCardBrand=" + this.f39363a.getAllowedCardBrands() + ", cardInfo=" + b() + ", isCardHolderNameRequired=" + this.f39363a.getIsCardHolderNameRequired() + ", isRecurring=" + this.f39363a.getIsRecurring() + ", merchantCountryCode='" + this.f39363a.getMerchantCountryCode() + "', customSheet=" + d() + ", extraPaymentInfo=" + this.f39363a.getExtraPaymentInfo() + '}';
    }

    private int c() {
        return ((Integer) Optional.ofNullable(this.f39363a.getCustomSheet()).map(new e()).orElse(0)).intValue();
    }

    private String d() {
        return (String) Optional.ofNullable(this.f39363a.getCustomSheet()).map(new Function() { // from class: com.oppwa.mobile.connect.checkout.meta.j
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                String a2;
                a2 = a.this.a((CustomSheet) obj);
                return a2;
            }
        }).orElse("null");
    }

    private int e() {
        return ((Integer) Optional.ofNullable(this.f39363a.getExtraPaymentInfo()).map(new f(5)).orElse(0)).intValue();
    }

    public CustomSheetPaymentInfo f() {
        return this.f39363a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer b(CustomSheet customSheet) {
        return (Integer) Optional.ofNullable(customSheet.getSheetControls()).map(new f(0)).orElse(0);
    }

    private String b() {
        return (String) Optional.ofNullable(this.f39363a.getCardInfo()).map(new Function() { // from class: com.oppwa.mobile.connect.checkout.meta.k
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                String a2;
                a2 = a.this.a((CardInfo) obj);
                return a2;
            }
        }).orElse("null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b(List<SheetControl> list) {
        StringBuilder sb2 = new StringBuilder("[");
        for (SheetControl sheetControl : list) {
            sb2.append("{controlType=");
            sb2.append(sheetControl.getControltype());
            sb2.append(", controlId='");
            sb2.append(sheetControl.getControlId());
            sb2.append("'}");
        }
        sb2.append("]");
        return sb2.toString();
    }

    private boolean a(CardInfo cardInfo, CardInfo cardInfo2) {
        if (cardInfo == cardInfo2) {
            return true;
        }
        return cardInfo != null && cardInfo2 != null && cardInfo.getBrand() == cardInfo2.getBrand() && Objects.equals(cardInfo.getCardId(), cardInfo2.getCardId()) && Utils.equals(cardInfo.getCardMetaData(), cardInfo2.getCardMetaData());
    }

    private boolean a(CustomSheet customSheet, CustomSheet customSheet2) {
        if (customSheet == customSheet2) {
            return true;
        }
        if (customSheet == null || customSheet2 == null) {
            return false;
        }
        return Objects.equals(customSheet.getSheetControls(), customSheet2.getSheetControls());
    }

    private int a() {
        return ((Integer) Optional.ofNullable(this.f39363a.getCardInfo()).map(new h()).orElse(0)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer a(List list) {
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        list.forEach(new Consumer() { // from class: com.oppwa.mobile.connect.checkout.meta.g
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                a.a(atomicInteger, (SheetControl) obj);
            }
        });
        return Integer.valueOf(atomicInteger.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(AtomicInteger atomicInteger, SheetControl sheetControl) {
        atomicInteger.addAndGet(Objects.hash(sheetControl.getControlId(), sheetControl.getControltype()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(CardInfo cardInfo) {
        return "{brand=" + cardInfo.getBrand() + ", cardId='" + cardInfo.getCardId() + "', cardMetaData=" + cardInfo.getCardMetaData() + '}';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(CustomSheet customSheet) {
        return C.s(new StringBuilder("{sheetControls="), (String) Optional.ofNullable(customSheet.getSheetControls()).map(new Function() { // from class: com.oppwa.mobile.connect.checkout.meta.i
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                String b7;
                b7 = a.this.b((List<SheetControl>) obj);
                return b7;
            }
        }).orElse("null"), '}');
    }
}
