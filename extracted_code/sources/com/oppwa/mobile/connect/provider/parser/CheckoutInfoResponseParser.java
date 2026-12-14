package com.oppwa.mobile.connect.provider.parser;

import Ag.c;
import Cg.a;
import Cg.b;
import Cg.h;
import Cg.i;
import Cg.j;
import com.oppwa.mobile.connect.payment.CheckoutInfo;
import com.oppwa.mobile.connect.payment.processor.affirm.AffirmConfig;
import com.oppwa.mobile.connect.payment.token.BankAccount;
import com.oppwa.mobile.connect.payment.token.Card;
import com.oppwa.mobile.connect.payment.token.Token;
import com.oppwa.mobile.connect.payment.token.VirtualAccount;
import com.oppwa.mobile.connect.provider.model.response.CheckoutInfoResponse;
import com.oppwa.mobile.connect.utils.Logger;
import java.util.Arrays;
import java.util.Optional;

/* loaded from: classes4.dex */
public class CheckoutInfoResponseParser extends AbstractResponseParser<CheckoutInfo, CheckoutInfoResponse> {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalArgumentException c() {
        return new IllegalArgumentException("The holder can't be null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalArgumentException d() {
        return new IllegalArgumentException("The iban can't be null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalArgumentException e() {
        return new IllegalArgumentException("The last 4 digits can't be null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalArgumentException f() {
        return new IllegalArgumentException("The expiry month can't be null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalArgumentException g() {
        return new IllegalArgumentException("The expiry year can't be null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalArgumentException h() {
        return new IllegalArgumentException("The token id can't be null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalArgumentException i() {
        return new IllegalArgumentException("The token brand can't be null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalArgumentException j() {
        return new IllegalArgumentException("The account id can't be null");
    }

    @Override // com.oppwa.mobile.connect.provider.parser.AbstractResponseParser
    public CheckoutInfo a(CheckoutInfoResponse checkoutInfoResponse) {
        CheckoutInfo.Builder builder = new CheckoutInfo.Builder();
        a(checkoutInfoResponse, builder);
        return builder.build();
    }

    private void a(CheckoutInfoResponse checkoutInfoResponse, CheckoutInfo.Builder builder) {
        builder.setAmount(checkoutInfoResponse.getAmount()).setCurrencyCode(checkoutInfoResponse.getCurrency()).setCountryCode(checkoutInfoResponse.getBankAccountCountry()).setEndpoint(checkoutInfoResponse.getEndpoint()).setResourcePath(checkoutInfoResponse.getResourcePath());
        Optional.ofNullable(checkoutInfoResponse.getConfig()).ifPresent(new h(this, builder, 4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CheckoutInfoResponse.Config config, CheckoutInfo.Builder builder) {
        builder.setKlarnaMerchantIds(config.getKlarnaMerchantIds()).setCollectRedShieldDeviceId(config.isRedShieldDeviceIdInMsdkActive());
        Optional.ofNullable(config.getBrandConfig()).ifPresent(new h(this, builder, 0));
        Optional.ofNullable(config.getMsdkConfig()).ifPresent(new h(this, builder, 1));
        int i10 = 2;
        Optional.ofNullable(config.getRegistrations()).filter(new a(i10)).ifPresent(new h(this, builder, i10));
        Optional.ofNullable(config.getWorkflowSpecificConfig()).ifPresent(new h(this, builder, 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(CheckoutInfoResponse.Config.Registration[] registrationArr) {
        return registrationArr.length > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CheckoutInfoResponse.Config.WorkflowSpecificConfig workflowSpecificConfig, CheckoutInfo.Builder builder) {
        Optional.ofNullable(workflowSpecificConfig.getAffirmConfig()).ifPresent(new j(0, builder));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(CheckoutInfo.Builder builder, CheckoutInfoResponse.Config.WorkflowSpecificConfig.AffirmConfig affirmConfig) {
        builder.setAffirmConfig(new AffirmConfig(affirmConfig.getPublicKey(), affirmConfig.isActive()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CheckoutInfoResponse.Config.BrandConfig brandConfig, CheckoutInfo.Builder builder) {
        builder.setBrands(brandConfig.getBrands()).setShopBrandsOverridden(brandConfig.isOverrideShopBrands()).setBrandsActivated(brandConfig.isActivateBrands());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CheckoutInfoResponse.Config.MsdkConfig msdkConfig, CheckoutInfo.Builder builder) {
        builder.setMsdkUi(msdkConfig.getUi()).setLogLevel(msdkConfig.getLogLevel());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CheckoutInfoResponse.Config.Registration[] registrationArr, CheckoutInfo.Builder builder) {
        builder.setTokens((Token[]) Arrays.stream(registrationArr).map(new b(this, 2)).filter(new a(3)).toArray(new i()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Token[] a(int i10) {
        return new Token[i10];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Token a(CheckoutInfoResponse.Config.Registration registration) {
        try {
            String str = (String) Optional.ofNullable(registration.getId()).orElseThrow(new c(8));
            String str2 = (String) Optional.ofNullable(registration.getPaymentBrand()).orElseThrow(new c(9));
            CheckoutInfoResponse.Config.Registration.Card card = registration.getCard();
            if (card != null) {
                return new Token(str, str2, a(card));
            }
            CheckoutInfoResponse.Config.Registration.BankAccount bankAccount = registration.getBankAccount();
            if (bankAccount != null) {
                return new Token(str, str2, a(bankAccount));
            }
            CheckoutInfoResponse.Config.Registration.VirtualAccount virtualAccount = registration.getVirtualAccount();
            if (virtualAccount != null) {
                return new Token(str, str2, a(virtualAccount));
            }
            return null;
        } catch (Exception e10) {
            Logger.error(e10);
            return null;
        }
    }

    private Card a(CheckoutInfoResponse.Config.Registration.Card card) throws IllegalArgumentException {
        return new Card(card.getHolder(), (String) Optional.ofNullable(card.getLast4Digits()).orElseThrow(new c(4)), (String) Optional.ofNullable(card.getExpiryMonth()).orElseThrow(new c(5)), (String) Optional.ofNullable(card.getExpiryYear()).orElseThrow(new c(6)));
    }

    private BankAccount a(CheckoutInfoResponse.Config.Registration.BankAccount bankAccount) throws IllegalArgumentException {
        return new BankAccount((String) Optional.ofNullable(bankAccount.getHolder()).orElseThrow(new c(10)), (String) Optional.ofNullable(bankAccount.getIban()).orElseThrow(new c(11)));
    }

    private VirtualAccount a(CheckoutInfoResponse.Config.Registration.VirtualAccount virtualAccount) throws IllegalArgumentException {
        return new VirtualAccount(virtualAccount.getHolder(), (String) Optional.ofNullable(virtualAccount.getAccountId()).orElseThrow(new c(7)));
    }
}
