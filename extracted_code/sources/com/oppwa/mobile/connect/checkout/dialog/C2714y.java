package com.oppwa.mobile.connect.checkout.dialog;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import com.oppwa.mobile.connect.checkout.meta.AfterpayPacificConfig;
import com.oppwa.mobile.connect.checkout.meta.CheckoutSecurityPolicyMode;
import com.oppwa.mobile.connect.checkout.meta.CheckoutSettings;
import com.oppwa.mobile.connect.checkout.meta.WpwlOptions;
import com.oppwa.mobile.connect.exception.ErrorCode;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.BrandInfo;
import com.oppwa.mobile.connect.payment.BrandsValidation;
import com.oppwa.mobile.connect.payment.CheckoutInfo;
import com.oppwa.mobile.connect.payment.token.Token;
import com.oppwa.mobile.connect.provider.Connect;
import com.oppwa.mobile.connect.utils.LibraryHelper;
import com.oppwa.mobile.connect.utils.Logger;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

/* renamed from: com.oppwa.mobile.connect.checkout.dialog.y, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
class C2714y implements Parcelable {
    public static final Parcelable.Creator<C2714y> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private Set<String> f39269a;

    /* renamed from: b, reason: collision with root package name */
    private Token[] f39270b;

    /* renamed from: com.oppwa.mobile.connect.checkout.dialog.y$a */
    public class a implements Parcelable.Creator<C2714y> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C2714y createFromParcel(Parcel parcel) {
            return new C2714y(parcel, (a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C2714y[] newArray(int i10) {
            return new C2714y[i10];
        }
    }

    public /* synthetic */ C2714y(Parcel parcel, a aVar) {
        this(parcel);
    }

    public void a(String str, Connect.ProviderMode providerMode) throws PaymentException {
        if ((this.f39269a.contains(CheckoutConstants.PaymentBrands.KLARNA_INVOICE) || this.f39269a.contains(CheckoutConstants.PaymentBrands.KLARNA_INSTALLMENTS)) && !C2708s.a(str)) {
            if (providerMode == Connect.ProviderMode.TEST) {
                throw new PaymentException(new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_METHOD_NOT_AVAILABLE, "Klarna country is not supported."));
            }
            this.f39269a.remove(CheckoutConstants.PaymentBrands.KLARNA_INVOICE);
            this.f39269a.remove(CheckoutConstants.PaymentBrands.KLARNA_INSTALLMENTS);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C2714y c2714y = (C2714y) obj;
            if (com.oppwa.mobile.connect.utils.Utils.compare(this.f39269a, c2714y.f39269a) && Arrays.equals(this.f39270b, c2714y.d())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.f39269a.hashCode();
        return (hashCode * 31) + Arrays.hashCode(this.f39270b) + hashCode;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStringArray(c());
        parcel.writeTypedArray(this.f39270b, i10);
    }

    public C2714y(Set<String> set, Token[] tokenArr) {
        this.f39269a = set == null ? new LinkedHashSet<>() : set;
        this.f39270b = tokenArr;
    }

    public Set<String> b() {
        return this.f39269a;
    }

    public String[] c() {
        return (String[]) this.f39269a.toArray(new String[0]);
    }

    public Token[] d() {
        return this.f39270b;
    }

    private boolean d(BrandsValidation brandsValidation) {
        Iterator<String> it = this.f39269a.iterator();
        while (it.hasNext()) {
            if (!brandsValidation.isCardBrand(it.next())) {
                return true;
            }
        }
        return false;
    }

    public String[] b(BrandsValidation brandsValidation) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str : this.f39269a) {
            if (brandsValidation.isCardBrand(str)) {
                linkedHashSet.add(str);
            }
        }
        return (String[]) linkedHashSet.toArray(new String[0]);
    }

    public boolean c(BrandsValidation brandsValidation) {
        Token[] tokenArr = this.f39270b;
        return (tokenArr == null || tokenArr.length == 0) && !d(brandsValidation);
    }

    private C2714y(Parcel parcel) {
        this.f39269a = new LinkedHashSet(Arrays.asList(parcel.createStringArray()));
        this.f39270b = (Token[]) parcel.createTypedArray(Token.CREATOR);
    }

    public void a(Connect.ProviderMode providerMode, String str) throws PaymentException {
        PaymentError paymentError = ((this.f39269a.contains(CheckoutConstants.PaymentBrands.KLARNA_PAYMENTS_PAYNOW) || this.f39269a.contains(CheckoutConstants.PaymentBrands.KLARNA_PAYMENTS_PAYLATER) || this.f39269a.contains(CheckoutConstants.PaymentBrands.KLARNA_PAYMENTS_SLICEIT) || this.f39269a.contains(CheckoutConstants.PaymentBrands.KLARNA_PAYMENTS_ONE)) && TextUtils.isEmpty(str)) ? new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_METHOD_NOT_AVAILABLE, "The shopperResult URL is required for Klarna Payments proper configuration.") : null;
        if (paymentError != null) {
            if (providerMode != Connect.ProviderMode.TEST) {
                this.f39269a.remove(CheckoutConstants.PaymentBrands.KLARNA_PAYMENTS_PAYNOW);
                this.f39269a.remove(CheckoutConstants.PaymentBrands.KLARNA_PAYMENTS_PAYLATER);
                this.f39269a.remove(CheckoutConstants.PaymentBrands.KLARNA_PAYMENTS_SLICEIT);
                this.f39269a.remove(CheckoutConstants.PaymentBrands.KLARNA_PAYMENTS_ONE);
                return;
            }
            throw new PaymentException(paymentError);
        }
    }

    public void b(CheckoutSettings checkoutSettings) throws PaymentException {
        String a2;
        if (this.f39269a.contains(CheckoutConstants.PaymentBrands.CASH_APP_PAY) && (a2 = a(checkoutSettings)) != null) {
            if (checkoutSettings.getProviderMode() == Connect.ProviderMode.LIVE) {
                Logger.error(a2);
                this.f39269a.remove(CheckoutConstants.PaymentBrands.CASH_APP_PAY);
                return;
            }
            throw new PaymentException(new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_METHOD_NOT_AVAILABLE, a2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean b(String str, Map map) {
        return Boolean.valueOf(map.get(str) == null);
    }

    private void b(CheckoutSettings checkoutSettings, boolean z5) {
        CheckoutSecurityPolicyMode securityPolicyModeForTokens = checkoutSettings.getSecurityPolicyModeForTokens();
        if (z5 || securityPolicyModeForTokens != CheckoutSecurityPolicyMode.DEVICE_AUTH_REQUIRED) {
            return;
        }
        this.f39270b = null;
    }

    public void a(CheckoutInfo checkoutInfo, boolean z5) {
        Token[] tokenArr;
        if (checkoutInfo.isBrandsActivated() && checkoutInfo.getBrands() != null) {
            List asList = Arrays.asList(checkoutInfo.getBrands());
            if (checkoutInfo.isShopBrandsOverridden()) {
                this.f39269a = new LinkedHashSet(asList);
            } else {
                this.f39269a.retainAll(asList);
            }
        }
        if (!z5 || (tokenArr = this.f39270b) == null || tokenArr.length <= 0) {
            return;
        }
        a(this.f39269a, tokenArr);
    }

    private void a(Set<String> set, Token[] tokenArr) {
        final LinkedList linkedList = new LinkedList(set);
        Arrays.sort(tokenArr, new Comparator() { // from class: com.oppwa.mobile.connect.checkout.dialog.t0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int a2;
                a2 = C2714y.a(linkedList, (Token) obj, (Token) obj2);
                return a2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int a(LinkedList linkedList, Token token, Token token2) {
        String paymentBrand = token.getPaymentBrand();
        String paymentBrand2 = token2.getPaymentBrand();
        if (linkedList.contains(paymentBrand) && linkedList.contains(paymentBrand2)) {
            return linkedList.indexOf(paymentBrand) - linkedList.indexOf(paymentBrand2);
        }
        if (linkedList.contains(paymentBrand2)) {
            return 1;
        }
        return linkedList.contains(paymentBrand) ? -1 : 0;
    }

    public void a(CheckoutSettings checkoutSettings, boolean z5) {
        a();
        Token[] tokenArr = this.f39270b;
        if (tokenArr != null && tokenArr.length > 0) {
            b(checkoutSettings, z5);
        }
        Iterator<String> it = this.f39269a.iterator();
        while (it.hasNext()) {
            if (checkoutSettings.getSecurityPolicyModeForBrand(it.next()) == CheckoutSecurityPolicyMode.DEVICE_AUTH_REQUIRED && !z5) {
                it.remove();
            }
        }
    }

    public void a(BrandsValidation brandsValidation) {
        for (Map.Entry<String, BrandInfo> entry : brandsValidation.getBrandInfoMap().entrySet()) {
            String key = entry.getKey();
            if (entry.getValue().isCustomUiRequired() && !brandsValidation.isCardBrand(key) && !C2713x.a(key)) {
                this.f39269a.remove(key);
            }
        }
    }

    public void a(Task task, Connect.ProviderMode providerMode) throws PaymentException {
        try {
            if (((Boolean) task.k(Fb.c.class)).booleanValue()) {
                return;
            }
            this.f39269a.remove(CheckoutConstants.PaymentBrands.GOOGLEPAY);
        } catch (Fb.c e10) {
            if (providerMode == Connect.ProviderMode.LIVE) {
                this.f39269a.remove(CheckoutConstants.PaymentBrands.GOOGLEPAY);
                return;
            }
            throw new PaymentException(new PaymentError(ErrorCode.ERROR_CODE_GOOGLEPAY, e10.getMessage()));
        }
    }

    private static String a(CheckoutSettings checkoutSettings) {
        String str = (checkoutSettings.getBrandConfig() == null || checkoutSettings.getBrandConfig().getCashAppPayConfig() == null) ? "The PaymentBrandConfig must be set in CheckoutSettings in order to use CASH_APP_PAY payment method." : null;
        if (LibraryHelper.isCashAppPayAvailable && LibraryHelper.isAfterpayPacificAvailable) {
            return str;
        }
        return j0.f.h(str != null ? str.concat("\n") : "", "The 'com.afterpay:afterpay-android' and 'app.cash.paykit:core' dependencies are required to use Cash App Pay");
    }

    public void a(Map<String, WpwlOptions> map, AfterpayPacificConfig afterpayPacificConfig, Connect.ProviderMode providerMode) throws PaymentException {
        String[] strArr = {CheckoutConstants.PaymentBrands.AFTERPAY_PACIFIC, CheckoutConstants.PaymentBrands.CLEARPAY};
        for (int i10 = 0; i10 < 2; i10++) {
            a(strArr[i10], map, afterpayPacificConfig, providerMode);
        }
    }

    private void a(String str, Map<String, WpwlOptions> map, AfterpayPacificConfig afterpayPacificConfig, Connect.ProviderMode providerMode) throws PaymentException {
        if (this.f39269a.contains(str)) {
            if (LibraryHelper.isAfterpayPacificAvailable) {
                if (afterpayPacificConfig == null) {
                    if (providerMode == Connect.ProviderMode.LIVE) {
                        Logger.error("Missing AfterpayPacificConfig.");
                        this.f39269a.remove(str);
                    } else {
                        throw new PaymentException(new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_METHOD_NOT_AVAILABLE, A.B.m("The AfterpayPacificConfig must be set in CheckoutSettings in order to use ", str, " payment method.")));
                    }
                }
                Optional.ofNullable(map).ifPresent(new N(str, 1));
                return;
            }
            if (((Boolean) Optional.ofNullable(map).map(new s0(str, 0)).orElse(Boolean.TRUE)).booleanValue()) {
                this.f39269a.remove(str);
            }
        }
    }

    public void a(Connect.ProviderMode providerMode) throws PaymentException {
        if (this.f39269a.contains(CheckoutConstants.PaymentBrands.AFFIRM) && !LibraryHelper.isAffirmAvailable) {
            if (providerMode == Connect.ProviderMode.LIVE) {
                this.f39269a.remove(CheckoutConstants.PaymentBrands.AFFIRM);
                return;
            }
            throw new PaymentException(new PaymentError(ErrorCode.ERROR_CODE_AFFIRM, "Affirm dependency not found."));
        }
    }

    private void a() {
        if (!LibraryHelper.isPlayServicesWalletAvailable) {
            this.f39269a.remove(CheckoutConstants.PaymentBrands.GOOGLEPAY);
        }
        this.f39269a.remove(CheckoutConstants.PaymentBrands.APPLEPAY);
        this.f39269a.remove("CARD");
    }
}
