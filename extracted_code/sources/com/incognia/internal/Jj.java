package com.incognia.internal;

import com.incognia.CardInfo;
import com.incognia.EventLocation;
import com.incognia.EventProperties;
import com.incognia.PaymentAddress;
import com.incognia.PaymentCoupon;
import com.incognia.PaymentMethod;
import com.incognia.PaymentValue;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class Jj extends Lambda implements Function0 {
    public final /* synthetic */ String DOu;
    public final /* synthetic */ String IB;

    /* renamed from: J, reason: collision with root package name */
    public final /* synthetic */ PaymentCoupon f35745J;
    public final /* synthetic */ List PqK;

    /* renamed from: R, reason: collision with root package name */
    public final /* synthetic */ EventProperties f35746R;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ String f35747V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ String f35748W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zC f35749b;

    /* renamed from: f9, reason: collision with root package name */
    public final /* synthetic */ EventLocation f35750f9;
    public final /* synthetic */ PaymentValue gmP;
    public final /* synthetic */ String olU;
    public final /* synthetic */ List sVU;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Jj(zC zCVar, String str, EventLocation eventLocation, List list, PaymentValue paymentValue, PaymentCoupon paymentCoupon, List list2, String str2, String str3, EventProperties eventProperties, String str4, String str5) {
        super(0);
        this.f35749b = zCVar;
        this.f35748W = str;
        this.f35750f9 = eventLocation;
        this.sVU = list;
        this.gmP = paymentValue;
        this.f35745J = paymentCoupon;
        this.PqK = list2;
        this.f35747V = str2;
        this.olU = str3;
        this.f35746R = eventProperties;
        this.DOu = str4;
        this.IB = str5;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ArrayList arrayList;
        ArrayList arrayList2;
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        zC zCVar = this.f35749b;
        String str = this.f35748W;
        EventLocation eventLocation = this.f35750f9;
        List<PaymentAddress> list = this.sVU;
        PaymentValue paymentValue = this.gmP;
        PaymentCoupon paymentCoupon = this.f35745J;
        List<PaymentMethod> list2 = this.PqK;
        String str2 = this.f35747V;
        k7Q b7 = zCVar.olU.b(str, this.olU, this.f35746R, this.DOu, this.IB);
        if (list != null) {
            collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
            ArrayList arrayList3 = new ArrayList(collectionSizeOrDefault2);
            for (PaymentAddress paymentAddress : list) {
                zCVar.IB.getClass();
                arrayList3.add(new n52(paymentAddress.getType(), l66.b(paymentAddress.getAddress())));
            }
            arrayList = arrayList3;
        } else {
            arrayList = null;
        }
        if (list2 != null) {
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
            ArrayList arrayList4 = new ArrayList(collectionSizeOrDefault);
            for (PaymentMethod paymentMethod : list2) {
                zCVar.Qs.getClass();
                String type = paymentMethod.getType();
                String identifier = paymentMethod.getIdentifier();
                String brand = paymentMethod.getBrand();
                CardInfo creditCardInfo = paymentMethod.getCreditCardInfo();
                i3p i3pVar = creditCardInfo == null ? null : new i3p(creditCardInfo.getBin(), creditCardInfo.getLastFourDigits(), creditCardInfo.getExpiryYear(), creditCardInfo.getExpiryMonth());
                CardInfo debitCardInfo = paymentMethod.getDebitCardInfo();
                arrayList4.add(new Xqi(type, i3pVar, debitCardInfo == null ? null : new i3p(debitCardInfo.getBin(), debitCardInfo.getLastFourDigits(), debitCardInfo.getExpiryYear(), debitCardInfo.getExpiryMonth()), identifier, brand));
            }
            arrayList2 = arrayList4;
        } else {
            arrayList2 = null;
        }
        zCVar.DOu.getClass();
        zm zmVar = eventLocation == null ? null : new zm(eventLocation.getLatitude(), eventLocation.getLongitude(), eventLocation.getTimestamp());
        zCVar.f38724n9.getClass();
        JCV jcv = paymentValue == null ? null : new JCV(paymentValue.getAmount(), paymentValue.getCurrency(), paymentValue.getInstallments(), paymentValue.getDiscountAmount());
        zCVar.f38717E.getClass();
        this.f35749b.f38718J.f37447W.set(new EG7(b7, zmVar, arrayList, jcv, arrayList2, paymentCoupon == null ? null : new Xh(paymentCoupon.getType(), paymentCoupon.getValue(), paymentCoupon.getMaxDiscount(), paymentCoupon.getId(), paymentCoupon.getName()), str2));
        return Unit.INSTANCE;
    }
}
