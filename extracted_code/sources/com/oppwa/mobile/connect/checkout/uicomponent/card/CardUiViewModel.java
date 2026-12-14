package com.oppwa.mobile.connect.checkout.uicomponent.card;

import Rj.InterfaceC0848d;
import android.content.Context;
import androidx.lifecycle.J;
import androidx.lifecycle.f0;
import androidx.lifecycle.i0;
import com.oppwa.mobile.connect.checkout.meta.CheckoutSettings;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.payment.BrandsValidation;
import com.oppwa.mobile.connect.provider.OppPaymentProvider;
import com.oppwa.mobile.connect.provider.model.BinInfo;
import io.sentry.android.core.w0;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import t2.AbstractC4845c;

/* loaded from: classes4.dex */
public class CardUiViewModel extends f0 {

    /* renamed from: b, reason: collision with root package name */
    private final CheckoutSettings f39400b;

    /* renamed from: c, reason: collision with root package name */
    private final BrandsValidation f39401c;

    /* renamed from: d, reason: collision with root package name */
    private final OppPaymentProvider f39402d;

    /* renamed from: a, reason: collision with root package name */
    private final J f39399a = new J();

    /* renamed from: e, reason: collision with root package name */
    private final HashMap<String, Set<String>> f39403e = new HashMap<>();

    /* loaded from: classes.dex */
    public static class Factory implements i0 {

        /* renamed from: a, reason: collision with root package name */
        private final Context f39404a;

        /* renamed from: b, reason: collision with root package name */
        private final CheckoutSettings f39405b;

        /* renamed from: c, reason: collision with root package name */
        private final BrandsValidation f39406c;

        public Factory(Context context, CheckoutSettings checkoutSettings, BrandsValidation brandsValidation) {
            this.f39404a = context;
            this.f39405b = checkoutSettings;
            this.f39406c = brandsValidation;
        }

        @Override // androidx.lifecycle.i0
        public /* bridge */ /* synthetic */ f0 create(InterfaceC0848d interfaceC0848d, AbstractC4845c abstractC4845c) {
            return super.create(interfaceC0848d, abstractC4845c);
        }

        @Override // androidx.lifecycle.i0
        public /* bridge */ /* synthetic */ f0 create(Class cls, AbstractC4845c abstractC4845c) {
            return super.create(cls, abstractC4845c);
        }

        @Override // androidx.lifecycle.i0
        public <T extends f0> T create(Class<T> cls) {
            return new CardUiViewModel(this.f39404a, this.f39405b, this.f39406c);
        }
    }

    public CardUiViewModel(Context context, CheckoutSettings checkoutSettings, BrandsValidation brandsValidation) {
        this.f39400b = checkoutSettings;
        this.f39401c = brandsValidation;
        this.f39402d = new OppPaymentProvider(context, checkoutSettings.getProviderMode());
    }

    public void detectCardBrandsByBin(String str) {
        if (!this.f39403e.containsKey(str)) {
            this.f39403e.put(str, Collections.EMPTY_SET);
            this.f39402d.requestBinInfo(this.f39400b.getCheckoutId(), str, new w0(17, this, str));
            return;
        }
        Set<String> set = this.f39403e.get(str);
        if (set == null || set.equals(this.f39399a.getValue())) {
            return;
        }
        this.f39399a.postValue(this.f39403e.get(str));
    }

    public void detectCardBrandsByRegex(String str) {
        Set<String> detectCardBrandsByRegex = this.f39401c.detectCardBrandsByRegex(str);
        if (detectCardBrandsByRegex.equals(this.f39399a.getValue())) {
            return;
        }
        this.f39399a.postValue(detectCardBrandsByRegex);
    }

    public J getDetectedCardBrandsLiveData() {
        return this.f39399a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, BinInfo binInfo, PaymentError paymentError) {
        a(str, binInfo);
    }

    private void a(String str, BinInfo binInfo) {
        Set<String> set;
        if (binInfo != null) {
            set = new LinkedHashSet<>(Arrays.asList(this.f39401c.filterOutUnconfiguredBrands(binInfo.getBrands())));
            this.f39403e.put(str, set);
        } else {
            set = Collections.EMPTY_SET;
        }
        this.f39399a.postValue(set);
    }
}
