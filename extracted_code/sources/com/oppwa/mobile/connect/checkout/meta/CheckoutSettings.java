package com.oppwa.mobile.connect.checkout.meta;

import A.B;
import android.content.ComponentName;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import com.oppwa.mobile.connect.checkout.dialog.IPaymentFormListener;
import com.oppwa.mobile.connect.checkout.uicomponent.meta.UiComponentsConfig;
import com.oppwa.mobile.connect.payment.BillingAddress;
import com.oppwa.mobile.connect.provider.Connect;
import com.oppwa.mobile.connect.provider.threeds.v2.model.ThreeDSConfig;
import com.oppwa.mobile.connect.utils.ParcelUtils;
import com.oppwa.mobile.connect.utils.Utils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;

/* loaded from: classes4.dex */
public class CheckoutSettings implements Parcelable {
    public static final Parcelable.Creator<CheckoutSettings> CREATOR = new a();

    /* renamed from: A, reason: collision with root package name */
    private UiComponentsConfig f39291A;

    /* renamed from: B, reason: collision with root package name */
    private MbWayConfig f39292B;

    /* renamed from: C, reason: collision with root package name */
    private EnumSet<GooglePaySubmitType> f39293C;

    /* renamed from: D, reason: collision with root package name */
    private AfterpayPacificConfig f39294D;

    /* renamed from: E, reason: collision with root package name */
    private CheckoutPaymentBrandConfig f39295E;

    /* renamed from: F, reason: collision with root package name */
    private int f39296F;

    /* renamed from: G, reason: collision with root package name */
    private double f39297G;

    /* renamed from: H, reason: collision with root package name */
    private double f39298H;

    /* renamed from: I, reason: collision with root package name */
    private boolean f39299I;

    /* renamed from: J, reason: collision with root package name */
    private boolean f39300J;

    /* renamed from: K, reason: collision with root package name */
    private boolean f39301K;

    /* renamed from: L, reason: collision with root package name */
    private boolean f39302L;

    /* renamed from: M, reason: collision with root package name */
    private boolean f39303M;

    /* renamed from: N, reason: collision with root package name */
    private boolean f39304N;

    /* renamed from: O, reason: collision with root package name */
    private boolean f39305O;

    /* renamed from: P, reason: collision with root package name */
    private boolean f39306P;

    /* renamed from: Q, reason: collision with root package name */
    private boolean f39307Q;

    /* renamed from: R, reason: collision with root package name */
    private boolean f39308R;

    /* renamed from: S, reason: collision with root package name */
    private boolean f39309S;

    /* renamed from: T, reason: collision with root package name */
    private boolean f39310T;

    /* renamed from: a, reason: collision with root package name */
    private String f39311a;

    /* renamed from: b, reason: collision with root package name */
    private String f39312b;

    /* renamed from: c, reason: collision with root package name */
    private String f39313c;

    /* renamed from: d, reason: collision with root package name */
    private String f39314d;

    /* renamed from: e, reason: collision with root package name */
    private String f39315e;

    /* renamed from: f, reason: collision with root package name */
    private String f39316f;

    /* renamed from: g, reason: collision with root package name */
    private String f39317g;

    /* renamed from: h, reason: collision with root package name */
    private Connect.ProviderMode f39318h;

    /* renamed from: i, reason: collision with root package name */
    private Set<String> f39319i;

    /* renamed from: j, reason: collision with root package name */
    private CheckoutStorePaymentDetailsMode f39320j;

    /* renamed from: k, reason: collision with root package name */
    private CheckoutSkipCVVMode f39321k;

    /* renamed from: l, reason: collision with root package name */
    private CheckoutCardBrandsDisplayMode f39322l;
    private Map<String, CheckoutSecurityPolicyMode> m;
    private CheckoutSecurityPolicyMode n;

    /* renamed from: o, reason: collision with root package name */
    private IPaymentFormListener f39323o;

    /* renamed from: p, reason: collision with root package name */
    private OnBeforeSubmitCallback f39324p;

    /* renamed from: q, reason: collision with root package name */
    private Integer[] f39325q;

    /* renamed from: r, reason: collision with root package name */
    private CheckoutBrandDetectionType f39326r;

    /* renamed from: s, reason: collision with root package name */
    private CheckoutBrandDetectionAppearanceStyle f39327s;

    /* renamed from: t, reason: collision with root package name */
    private List<String> f39328t;
    private SamsungPayConfig u;

    /* renamed from: v, reason: collision with root package name */
    private Map<String, Integer> f39329v;

    /* renamed from: w, reason: collision with root package name */
    private BillingAddress f39330w;

    /* renamed from: x, reason: collision with root package name */
    private ComponentName f39331x;

    /* renamed from: y, reason: collision with root package name */
    private ThreeDSConfig f39332y;

    /* renamed from: z, reason: collision with root package name */
    private Map<String, WpwlOptions> f39333z;

    public class a implements Parcelable.Creator<CheckoutSettings> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CheckoutSettings createFromParcel(Parcel parcel) {
            return new CheckoutSettings(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CheckoutSettings[] newArray(int i10) {
            return new CheckoutSettings[i10];
        }
    }

    public /* synthetic */ CheckoutSettings(Parcel parcel, a aVar) {
        this(parcel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalStateException a() {
        return new IllegalStateException("CheckoutId can't be null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalStateException c() {
        return new IllegalStateException("CheckoutSkipCVVMode can't be null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalStateException d() {
        return new IllegalStateException("CheckoutCardBrandsDisplayMode can't be null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalStateException e() {
        return new IllegalStateException("BrandDetectionType can't be null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalStateException f() {
        return new IllegalStateException("BrandDetectionAppearanceStyle can't be null");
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
            CheckoutSettings checkoutSettings = (CheckoutSettings) obj;
            if (this.f39307Q == checkoutSettings.f39307Q && this.f39304N == checkoutSettings.f39304N && this.f39296F == checkoutSettings.f39296F && this.f39300J == checkoutSettings.f39300J && this.f39306P == checkoutSettings.f39306P && this.f39305O == checkoutSettings.f39305O && this.f39299I == checkoutSettings.f39299I && this.f39301K == checkoutSettings.f39301K && this.f39308R == checkoutSettings.f39308R && Double.compare(checkoutSettings.f39297G, this.f39297G) == 0 && Double.compare(checkoutSettings.f39298H, this.f39298H) == 0 && Arrays.equals(this.f39325q, checkoutSettings.f39325q) && Utils.compare(this.f39311a, checkoutSettings.f39311a) && Utils.compare(this.f39318h, checkoutSettings.f39318h) && Utils.compare(this.f39319i, checkoutSettings.f39319i) && Utils.compare(this.f39320j, checkoutSettings.f39320j) && Utils.compare(this.f39321k, checkoutSettings.f39321k) && Utils.compare(this.f39322l, checkoutSettings.f39322l) && Utils.compare(this.n, checkoutSettings.n) && Utils.compare(this.f39326r, checkoutSettings.f39326r) && Utils.compare(this.f39327s, checkoutSettings.f39327s) && Utils.compare(this.f39328t, checkoutSettings.f39328t) && Utils.compare(this.f39312b, checkoutSettings.f39312b) && Utils.compare(this.f39313c, checkoutSettings.f39313c) && Utils.compare(this.f39314d, checkoutSettings.f39314d) && Utils.compare(this.m, checkoutSettings.m) && Utils.compare(this.f39329v, checkoutSettings.f39329v) && Utils.compare(this.f39330w, checkoutSettings.f39330w) && Utils.compare(Boolean.valueOf(this.f39309S), Boolean.valueOf(checkoutSettings.f39309S)) && Utils.compare(Boolean.valueOf(this.f39303M), Boolean.valueOf(checkoutSettings.f39303M)) && Utils.compare(Boolean.valueOf(this.f39310T), Boolean.valueOf(checkoutSettings.f39310T)) && Utils.compare(this.f39331x, checkoutSettings.f39331x) && Utils.compare(this.f39316f, checkoutSettings.f39316f) && Utils.compare(this.f39315e, checkoutSettings.f39315e) && Utils.compare(this.u, checkoutSettings.u) && Utils.compare(this.f39332y, checkoutSettings.f39332y) && Utils.compare(this.f39333z, checkoutSettings.f39333z) && Utils.compare(this.f39291A, checkoutSettings.f39291A) && Utils.compare(this.f39292B, checkoutSettings.f39292B) && Utils.compare(Boolean.valueOf(this.f39302L), Boolean.valueOf(checkoutSettings.f39302L)) && Utils.compare(this.f39293C, checkoutSettings.f39293C) && Utils.compare(this.f39317g, checkoutSettings.f39317g) && Utils.compare(this.f39294D, checkoutSettings.f39294D) && Utils.compare(this.f39295E, checkoutSettings.f39295E)) {
                return true;
            }
        }
        return false;
    }

    public String getAciInstantPayCountry() {
        return this.f39314d;
    }

    public AfterpayPacificConfig getAfterpayPacificConfig() {
        return this.f39294D;
    }

    public BillingAddress getBillingAddress() {
        return this.f39330w;
    }

    public CheckoutPaymentBrandConfig getBrandConfig() {
        return this.f39295E;
    }

    public CheckoutBrandDetectionAppearanceStyle getBrandDetectionAppearanceStyle() {
        return this.f39327s;
    }

    public List<String> getBrandDetectionPriority() {
        return this.f39328t;
    }

    public CheckoutBrandDetectionType getBrandDetectionType() {
        return this.f39326r;
    }

    public CheckoutCardBrandsDisplayMode getCardBrandsDisplayMode() {
        return this.f39322l;
    }

    public String getCheckoutId() {
        return this.f39311a;
    }

    public ComponentName getComponentName() {
        return this.f39331x;
    }

    public Map<String, Integer> getCustomLogos() {
        return this.f39329v;
    }

    public String getGooglePayPaymentDataRequestJson() {
        return this.f39315e;
    }

    public EnumSet<GooglePaySubmitType> getGooglePaySubmit() {
        return this.f39293C;
    }

    public String getIdealBankAccountCountry() {
        return this.f39317g;
    }

    public Integer[] getInstallmentOptions() {
        return this.f39325q;
    }

    public String getKlarnaCountry() {
        return this.f39313c;
    }

    public double getKlarnaInstallmentsFee() {
        return this.f39298H;
    }

    public double getKlarnaInvoiceFee() {
        return this.f39297G;
    }

    public String getLocale() {
        return this.f39312b;
    }

    public MbWayConfig getMbWayConfig() {
        return this.f39292B;
    }

    public OnBeforeSubmitCallback getOnBeforeSubmitCallback() {
        return this.f39324p;
    }

    public Set<String> getPaymentBrands() {
        return this.f39319i;
    }

    public String getPaymentButtonBrand() {
        return this.f39316f;
    }

    public IPaymentFormListener getPaymentFormListener() {
        return this.f39323o;
    }

    public Connect.ProviderMode getProviderMode() {
        return this.f39318h;
    }

    public SamsungPayConfig getSamsungPayConfig() {
        return this.u;
    }

    public CheckoutSecurityPolicyMode getSecurityPolicyModeForBrand(String str) {
        return this.m.get(str);
    }

    public CheckoutSecurityPolicyMode getSecurityPolicyModeForTokens() {
        return this.n;
    }

    public CheckoutSkipCVVMode getSkipCVVMode() {
        return this.f39321k;
    }

    public CheckoutStorePaymentDetailsMode getStorePaymentDetailsMode() {
        return this.f39320j;
    }

    public int getThemeResId() {
        return this.f39296F;
    }

    public ThreeDSConfig getThreeDS2Config() {
        return this.f39332y;
    }

    public UiComponentsConfig getUiComponentsConfig() {
        return this.f39291A;
    }

    public Map<String, WpwlOptions> getWpwlOptions() {
        return this.f39333z;
    }

    public int hashCode() {
        int hashCode = (this.f39318h.hashCode() + (this.f39311a.hashCode() * 31)) * 31;
        Set<String> set = this.f39319i;
        int hashCode2 = (this.m.hashCode() + ((((((((((this.f39322l.hashCode() + ((this.f39321k.hashCode() + ((this.f39320j.hashCode() + ((hashCode + (set != null ? set.hashCode() : 0)) * 31)) * 31)) * 31)) * 31) + (this.f39306P ? 1 : 0)) * 31) + (this.f39307Q ? 1 : 0)) * 31) + (this.f39308R ? 1 : 0)) * 31) + (this.f39304N ? 1 : 0)) * 31)) * 31;
        CheckoutSecurityPolicyMode checkoutSecurityPolicyMode = this.n;
        int hashCode3 = (this.f39327s.hashCode() + ((this.f39326r.hashCode() + ((hashCode2 + (checkoutSecurityPolicyMode != null ? checkoutSecurityPolicyMode.hashCode() : 0)) * 31)) * 31)) * 31;
        List<String> list = this.f39328t;
        int hashCode4 = (((hashCode3 + (list != null ? list.hashCode() : 0)) * 31) + this.f39296F) * 31;
        String str = this.f39312b;
        int hashCode5 = (((hashCode4 + (str != null ? str.hashCode() : 0)) * 31) + (this.f39300J ? 1 : 0)) * 31;
        String str2 = this.f39313c;
        int hashCode6 = this.f39314d.hashCode() + ((hashCode5 + (str2 != null ? str2.hashCode() : 0)) * 31);
        long doubleToLongBits = Double.doubleToLongBits(this.f39297G);
        int i10 = (hashCode6 * 31) + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
        long doubleToLongBits2 = Double.doubleToLongBits(this.f39298H);
        int hashCode7 = (((this.f39329v.hashCode() + (((((((((i10 * 31) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)))) * 31) + (this.f39305O ? 1 : 0)) * 31) + (this.f39299I ? 1 : 0)) * 31) + Arrays.hashCode(this.f39325q)) * 31)) * 31) + (this.f39301K ? 1 : 0)) * 31;
        BillingAddress billingAddress = this.f39330w;
        int hashCode8 = (hashCode7 + (billingAddress != null ? billingAddress.hashCode() : 0)) * 31;
        ComponentName componentName = this.f39331x;
        int hashCode9 = (hashCode8 + (componentName != null ? componentName.hashCode() : 0)) * 31;
        String str3 = this.f39316f;
        int hashCode10 = (hashCode9 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f39315e;
        int hashCode11 = (hashCode10 + (str4 != null ? str4.hashCode() : 0)) * 31;
        SamsungPayConfig samsungPayConfig = this.u;
        int hashCode12 = (((((((hashCode11 + (samsungPayConfig != null ? samsungPayConfig.hashCode() : 0)) * 31) + (this.f39309S ? 1 : 0)) * 31) + (this.f39303M ? 1 : 0)) * 31) + (this.f39310T ? 1 : 0)) * 31;
        ThreeDSConfig threeDSConfig = this.f39332y;
        int hashCode13 = (hashCode12 + (threeDSConfig != null ? threeDSConfig.hashCode() : 0)) * 31;
        Map<String, WpwlOptions> map = this.f39333z;
        int hashCode14 = (hashCode13 + (map != null ? map.hashCode() : 0)) * 31;
        UiComponentsConfig uiComponentsConfig = this.f39291A;
        int hashCode15 = (hashCode14 + (uiComponentsConfig != null ? uiComponentsConfig.hashCode() : 0)) * 31;
        MbWayConfig mbWayConfig = this.f39292B;
        int intValue = (((Integer) Optional.ofNullable(this.f39295E).map(new f(1)).orElse(0)).intValue() + ((((Integer) Optional.ofNullable(this.f39294D).map(new f(4)).orElse(0)).intValue() + ((((hashCode15 + (mbWayConfig != null ? mbWayConfig.hashCode() : 0)) * 31) + (this.f39302L ? 1 : 0)) * 31)) * 31)) * 31;
        EnumSet<GooglePaySubmitType> enumSet = this.f39293C;
        return ((Integer) Optional.ofNullable(this.f39317g).map(new f(2)).orElse(0)).intValue() + ((intValue + (enumSet != null ? enumSet.hashCode() : 0)) * 31);
    }

    public boolean isBackButtonAvailable() {
        return this.f39299I;
    }

    public boolean isCardExpiryDateValidationDisabled() {
        return this.f39310T;
    }

    public boolean isCardHolderVisible() {
        return this.f39304N;
    }

    public boolean isCardScanningEnabled() {
        return this.f39303M;
    }

    public boolean isIBANRequired() {
        return this.f39307Q;
    }

    public boolean isInstallmentEnabled() {
        return this.f39305O;
    }

    public boolean isPaymentBrandsOrderUsedForTokens() {
        return this.f39308R;
    }

    public boolean isSTCPayQrCodeRequired() {
        return this.f39301K;
    }

    public boolean isShowBirthDate() {
        return this.f39309S;
    }

    public boolean isShowOtpEnabled() {
        return this.f39302L;
    }

    public boolean isTotalAmountRequired() {
        return this.f39306P;
    }

    public boolean isWindowSecurityEnabled() {
        return this.f39300J;
    }

    public CheckoutSettings setAciInstantPayCountry(String str) {
        this.f39314d = str;
        return this;
    }

    public CheckoutSettings setAfterpayPacificConfig(AfterpayPacificConfig afterpayPacificConfig) {
        this.f39294D = afterpayPacificConfig;
        return this;
    }

    public CheckoutSettings setBackButtonAvailable(boolean z5) {
        this.f39299I = z5;
        return this;
    }

    public CheckoutSettings setBillingAddress(BillingAddress billingAddress) {
        this.f39330w = billingAddress;
        return this;
    }

    public CheckoutSettings setBrandConfig(CheckoutPaymentBrandConfig checkoutPaymentBrandConfig) {
        this.f39295E = checkoutPaymentBrandConfig;
        return this;
    }

    public CheckoutSettings setBrandDetectionAppearanceStyle(CheckoutBrandDetectionAppearanceStyle checkoutBrandDetectionAppearanceStyle) {
        this.f39327s = checkoutBrandDetectionAppearanceStyle;
        return this;
    }

    public CheckoutSettings setBrandDetectionPriority(List<String> list) {
        this.f39328t = list;
        return this;
    }

    public CheckoutSettings setBrandDetectionType(CheckoutBrandDetectionType checkoutBrandDetectionType) {
        this.f39326r = checkoutBrandDetectionType;
        return this;
    }

    public CheckoutSettings setCardBrandsDisplayMode(CheckoutCardBrandsDisplayMode checkoutCardBrandsDisplayMode) {
        this.f39322l = checkoutCardBrandsDisplayMode;
        return this;
    }

    public CheckoutSettings setCardExpiryDateValidationDisabled(boolean z5) {
        this.f39310T = z5;
        return this;
    }

    public CheckoutSettings setCardHolderVisible(boolean z5) {
        this.f39304N = z5;
        return this;
    }

    public CheckoutSettings setCardScanningEnabled(boolean z5) {
        this.f39303M = z5;
        return this;
    }

    public void setCheckoutId(String str) {
        this.f39311a = str;
    }

    public CheckoutSettings setComponentName(ComponentName componentName) {
        this.f39331x = componentName;
        return this;
    }

    public CheckoutSettings setCustomLogo(String str, int i10) {
        if (!TextUtils.isEmpty(str)) {
            this.f39329v.put(str, Integer.valueOf(i10));
        }
        return this;
    }

    public CheckoutSettings setGooglePayPaymentDataRequestJson(String str) {
        this.f39315e = str;
        return this;
    }

    public CheckoutSettings setGooglePaySubmit(EnumSet<GooglePaySubmitType> enumSet) {
        this.f39293C = enumSet;
        return this;
    }

    public CheckoutSettings setIBANRequired(boolean z5) {
        this.f39307Q = z5;
        return this;
    }

    public CheckoutSettings setIdealBankAccountCountry(String str) {
        this.f39317g = str;
        return this;
    }

    public CheckoutSettings setInstallmentEnabled(boolean z5) {
        this.f39305O = z5;
        return this;
    }

    public CheckoutSettings setInstallmentOptions(Integer[] numArr) {
        this.f39325q = numArr;
        return this;
    }

    public CheckoutSettings setKlarnaCountry(String str) {
        this.f39313c = str;
        return this;
    }

    public CheckoutSettings setKlarnaInstallmentsFee(double d7) {
        this.f39298H = d7;
        return this;
    }

    public CheckoutSettings setKlarnaInvoiceFee(double d7) {
        this.f39297G = d7;
        return this;
    }

    public CheckoutSettings setLocale(String str) {
        this.f39312b = str;
        return this;
    }

    public CheckoutSettings setMbWayConfig(MbWayConfig mbWayConfig) {
        this.f39292B = mbWayConfig;
        return this;
    }

    public CheckoutSettings setOnBeforeSubmitCallback(OnBeforeSubmitCallback onBeforeSubmitCallback) {
        this.f39324p = onBeforeSubmitCallback;
        return this;
    }

    public CheckoutSettings setPaymentBrands(Set<String> set) {
        this.f39319i = set;
        return this;
    }

    public CheckoutSettings setPaymentBrandsOrderUsedForTokens(boolean z5) {
        this.f39308R = z5;
        return this;
    }

    public CheckoutSettings setPaymentButtonBrand(String str) {
        this.f39316f = str;
        return this;
    }

    public CheckoutSettings setPaymentFormListener(IPaymentFormListener iPaymentFormListener) {
        this.f39323o = iPaymentFormListener;
        return this;
    }

    public CheckoutSettings setProviderMode(Connect.ProviderMode providerMode) {
        this.f39318h = providerMode;
        return this;
    }

    public CheckoutSettings setSTCPayQrCodeRequired(boolean z5) {
        this.f39301K = z5;
        return this;
    }

    public CheckoutSettings setSamsungPayConfig(SamsungPayConfig samsungPayConfig) {
        this.u = samsungPayConfig;
        return this;
    }

    public CheckoutSettings setSecurityPolicyModeForBrand(String str, CheckoutSecurityPolicyMode checkoutSecurityPolicyMode) {
        this.m.put(str, checkoutSecurityPolicyMode);
        return this;
    }

    public CheckoutSettings setSecurityPolicyModeForTokens(CheckoutSecurityPolicyMode checkoutSecurityPolicyMode) {
        this.n = checkoutSecurityPolicyMode;
        return this;
    }

    public CheckoutSettings setShowBirthDate(boolean z5) {
        this.f39309S = z5;
        return this;
    }

    public CheckoutSettings setShowOtpEnabled(boolean z5) {
        this.f39302L = z5;
        return this;
    }

    public CheckoutSettings setSkipCVVMode(CheckoutSkipCVVMode checkoutSkipCVVMode) {
        this.f39321k = checkoutSkipCVVMode;
        return this;
    }

    public CheckoutSettings setStorePaymentDetailsMode(CheckoutStorePaymentDetailsMode checkoutStorePaymentDetailsMode) {
        this.f39320j = checkoutStorePaymentDetailsMode;
        return this;
    }

    public CheckoutSettings setThemeResId(int i10) {
        this.f39296F = i10;
        return this;
    }

    public CheckoutSettings setThreeDS2Config(ThreeDSConfig threeDSConfig) {
        this.f39332y = threeDSConfig;
        return this;
    }

    public CheckoutSettings setTotalAmountRequired(boolean z5) {
        this.f39306P = z5;
        return this;
    }

    public CheckoutSettings setUiComponentsConfig(UiComponentsConfig uiComponentsConfig) {
        this.f39291A = uiComponentsConfig;
        return this;
    }

    public CheckoutSettings setWindowSecurityEnabled(boolean z5) {
        this.f39300J = z5;
        return this;
    }

    public CheckoutSettings setWpwlOptions(Map<String, WpwlOptions> map) {
        this.f39333z = map;
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("CheckoutSettings{checkoutId=");
        sb2.append(this.f39311a);
        sb2.append(", providerMode=");
        sb2.append(this.f39318h);
        sb2.append(", paymentBrands=");
        sb2.append(this.f39319i);
        sb2.append(", storePaymentDetailsMode=");
        sb2.append(this.f39320j);
        sb2.append(", skipCVVMode=");
        sb2.append(this.f39321k);
        sb2.append(", cardBrandsDisplayMode=");
        sb2.append(this.f39322l);
        sb2.append(", isTotalAmountRequired=");
        sb2.append(this.f39306P);
        sb2.append(", isCardHolderVisible=");
        sb2.append(this.f39304N);
        sb2.append(", isIBANRequired=");
        sb2.append(this.f39307Q);
        sb2.append(", securityPolicies=");
        sb2.append(this.m);
        sb2.append(", securityPolicyModeForTokens=");
        sb2.append(this.n);
        sb2.append(", themeResId=");
        sb2.append(this.f39296F);
        sb2.append(", locale=");
        sb2.append(this.f39312b);
        sb2.append(", isWindowSecurityEnabled=");
        sb2.append(this.f39300J);
        sb2.append(", klarnaCountry=");
        sb2.append(this.f39313c);
        sb2.append(", aciInstantPayCountry=");
        sb2.append(this.f39314d);
        sb2.append(", klarnaInvoiceFee=");
        sb2.append(this.f39297G);
        sb2.append(", klarnaInstallmentsFee=");
        sb2.append(this.f39298H);
        sb2.append(", paymentFormListener=");
        sb2.append(this.f39323o);
        sb2.append(", onBeforeSubmitCallback=");
        sb2.append(this.f39324p);
        sb2.append(", isInstallmentEnabled=");
        sb2.append(this.f39305O);
        sb2.append(", isBackButtonAvailable=");
        sb2.append(this.f39299I);
        sb2.append(", installmentOptions=");
        sb2.append(Arrays.toString(this.f39325q));
        sb2.append(", brandDetectionType=");
        sb2.append(this.f39326r);
        sb2.append(", brandDetectionAppearanceStyle=");
        sb2.append(this.f39327s);
        sb2.append(", brandDetectionPriority=");
        sb2.append(this.f39328t);
        sb2.append(", googlePayPaymentDataRequestJson=");
        sb2.append(this.f39315e);
        sb2.append(", samsungPayConfig=");
        sb2.append(this.u);
        sb2.append(", isSTCPayQrCodeRequired=");
        sb2.append(this.f39301K);
        sb2.append(", customLogos=");
        sb2.append(this.f39329v.keySet());
        sb2.append(", billingAddress=");
        sb2.append(this.f39330w);
        sb2.append(", componentName=");
        sb2.append(this.f39331x);
        sb2.append(", paymentButtonBrand=");
        sb2.append(this.f39316f);
        sb2.append(", isPaymentBrandsOrderUsedForTokens=");
        sb2.append(this.f39308R);
        sb2.append(", isShowBirthDate=");
        sb2.append(this.f39309S);
        sb2.append(", isCardScanningEnabled=");
        sb2.append(this.f39303M);
        sb2.append(", isCardExpiryDateValidationDisabled=");
        sb2.append(this.f39310T);
        sb2.append(", threeDS2Config=");
        sb2.append(this.f39332y);
        sb2.append(", wpwlOptions=");
        sb2.append(this.f39333z);
        sb2.append(", uiComponentsConfig=");
        sb2.append(this.f39291A);
        sb2.append(", mbWayConfig=");
        sb2.append(this.f39292B);
        sb2.append(", afterpayPacificConfig=");
        sb2.append(this.f39294D);
        sb2.append(", brandConfig=");
        sb2.append(this.f39295E);
        sb2.append(", isShowOtpEnabled=");
        sb2.append(this.f39302L);
        sb2.append(", idealBankAccountCountry='");
        return B.q(sb2, this.f39317g, "'}");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(final Parcel parcel, int i10) {
        parcel.writeString(this.f39311a);
        parcel.writeString(this.f39318h.name());
        parcel.writeStringArray((String[]) this.f39319i.toArray(new String[0]));
        parcel.writeParcelable(this.f39320j, 0);
        parcel.writeParcelable(this.f39321k, 0);
        parcel.writeParcelable(this.f39322l, 0);
        parcel.writeByte(this.f39306P ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f39307Q ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f39304N ? (byte) 1 : (byte) 0);
        ParcelUtils.writeParcelableMap(parcel, this.m);
        ParcelUtils.writeIntegerMap(parcel, this.f39329v);
        parcel.writeParcelable(this.n, 0);
        parcel.writeInt(this.f39296F);
        parcel.writeString(this.f39312b);
        parcel.writeString(this.f39313c);
        parcel.writeString(this.f39314d);
        parcel.writeDouble(this.f39297G);
        parcel.writeDouble(this.f39298H);
        parcel.writeByte(this.f39300J ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f39323o, 0);
        parcel.writeParcelable(this.f39324p, 0);
        parcel.writeByte(this.f39305O ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f39299I ? (byte) 1 : (byte) 0);
        parcel.writeArray(this.f39325q);
        parcel.writeParcelable(this.f39326r, 0);
        parcel.writeParcelable(this.f39327s, 0);
        parcel.writeByte((byte) (this.f39328t != null ? 1 : 0));
        List<String> list = this.f39328t;
        if (list != null) {
            parcel.writeStringList(list);
        }
        parcel.writeByte(this.f39301K ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f39330w, 0);
        parcel.writeParcelable(this.f39331x, 0);
        parcel.writeString(this.f39316f);
        parcel.writeString(this.f39315e);
        parcel.writeParcelable(this.u, 0);
        parcel.writeByte(this.f39308R ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f39309S ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f39303M ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f39310T ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f39332y, 0);
        ParcelUtils.writeParcelableMap(parcel, this.f39333z);
        parcel.writeParcelable(this.f39291A, 0);
        parcel.writeParcelable(this.f39292B, 0);
        parcel.writeByte(this.f39302L ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f39294D, 0);
        parcel.writeParcelable(this.f39295E, 0);
        EnumSet<GooglePaySubmitType> enumSet = this.f39293C;
        parcel.writeByte((byte) (enumSet != null ? enumSet.size() : -1));
        EnumSet<GooglePaySubmitType> enumSet2 = this.f39293C;
        if (enumSet2 != null) {
            enumSet2.forEach(new Consumer() { // from class: com.oppwa.mobile.connect.checkout.meta.c
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    parcel.writeParcelable((GooglePaySubmitType) obj, 0);
                }
            });
        }
        parcel.writeString(this.f39317g);
    }

    public CheckoutSettings(String str, Set<String> set, Connect.ProviderMode providerMode) {
        this.f39314d = CheckoutConstants.DEFAULT_ACI_INSTANT_PAY_COUNTRY;
        this.f39320j = CheckoutStorePaymentDetailsMode.NEVER;
        this.f39321k = CheckoutSkipCVVMode.NEVER;
        this.f39322l = CheckoutCardBrandsDisplayMode.GROUPED;
        this.m = new HashMap();
        this.f39325q = new Integer[]{1, 3, 5};
        this.f39326r = CheckoutBrandDetectionType.REGEX;
        this.f39327s = CheckoutBrandDetectionAppearanceStyle.ACTIVE;
        this.f39329v = new HashMap();
        this.f39299I = true;
        this.f39300J = true;
        this.f39301K = true;
        this.f39302L = true;
        this.f39303M = true;
        this.f39304N = true;
        this.f39311a = str;
        this.f39319i = set;
        if (set != null) {
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                setSecurityPolicyModeForBrand(it.next(), CheckoutSecurityPolicyMode.DEVICE_AUTH_NOT_REQUIRED);
            }
        } else {
            this.f39319i = new LinkedHashSet();
        }
        this.f39318h = providerMode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ LinkedHashSet a(String[] strArr) {
        return new LinkedHashSet(Arrays.asList(strArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalStateException b() {
        return new IllegalStateException("StorePaymentDetailsMode can't be null");
    }

    private CheckoutSettings(Parcel parcel) {
        this.f39314d = CheckoutConstants.DEFAULT_ACI_INSTANT_PAY_COUNTRY;
        this.f39320j = CheckoutStorePaymentDetailsMode.NEVER;
        this.f39321k = CheckoutSkipCVVMode.NEVER;
        this.f39322l = CheckoutCardBrandsDisplayMode.GROUPED;
        this.m = new HashMap();
        this.f39325q = new Integer[]{1, 3, 5};
        this.f39326r = CheckoutBrandDetectionType.REGEX;
        this.f39327s = CheckoutBrandDetectionAppearanceStyle.ACTIVE;
        this.f39329v = new HashMap();
        this.f39299I = true;
        this.f39300J = true;
        this.f39301K = true;
        this.f39302L = true;
        this.f39303M = true;
        this.f39304N = true;
        int i10 = 3;
        this.f39311a = (String) Optional.ofNullable(parcel.readString()).orElseThrow(new b(i10));
        this.f39318h = Connect.ProviderMode.valueOf(parcel.readString());
        this.f39319i = (Set) Optional.ofNullable(parcel.createStringArray()).map(new f(i10)).orElse(null);
        this.f39320j = (CheckoutStorePaymentDetailsMode) Optional.ofNullable((CheckoutStorePaymentDetailsMode) parcel.readParcelable(CheckoutStorePaymentDetailsMode.class.getClassLoader())).orElseThrow(new b(4));
        this.f39321k = (CheckoutSkipCVVMode) Optional.ofNullable((CheckoutSkipCVVMode) parcel.readParcelable(CheckoutSkipCVVMode.class.getClassLoader())).orElseThrow(new b(5));
        this.f39322l = (CheckoutCardBrandsDisplayMode) Optional.ofNullable((CheckoutCardBrandsDisplayMode) parcel.readParcelable(CheckoutCardBrandsDisplayMode.class.getClassLoader())).orElseThrow(new b(6));
        this.f39306P = parcel.readByte() != 0;
        this.f39307Q = parcel.readByte() != 0;
        this.f39304N = parcel.readByte() != 0;
        int i11 = 7;
        this.m = (Map) Optional.ofNullable(ParcelUtils.readParcelableMap(parcel)).orElseGet(new b(i11));
        this.f39329v = (Map) Optional.ofNullable(ParcelUtils.readIntegerMap(parcel)).orElseGet(new b(i11));
        this.n = (CheckoutSecurityPolicyMode) parcel.readParcelable(CheckoutSecurityPolicyMode.class.getClassLoader());
        this.f39296F = parcel.readInt();
        this.f39312b = parcel.readString();
        this.f39313c = parcel.readString();
        this.f39314d = (String) Optional.ofNullable(parcel.readString()).orElse(CheckoutConstants.DEFAULT_ACI_INSTANT_PAY_COUNTRY);
        this.f39297G = parcel.readDouble();
        this.f39298H = parcel.readDouble();
        this.f39300J = parcel.readByte() != 0;
        this.f39323o = (IPaymentFormListener) parcel.readParcelable(IPaymentFormListener.class.getClassLoader());
        this.f39324p = (OnBeforeSubmitCallback) parcel.readParcelable(OnBeforeSubmitCallback.class.getClassLoader());
        this.f39305O = parcel.readByte() != 0;
        this.f39299I = parcel.readByte() != 0;
        this.f39325q = (Integer[]) Optional.ofNullable(ParcelUtils.readIntegerArray(parcel)).orElse(new Integer[0]);
        this.f39326r = (CheckoutBrandDetectionType) Optional.ofNullable((CheckoutBrandDetectionType) parcel.readParcelable(CheckoutBrandDetectionType.class.getClassLoader())).orElseThrow(new b(8));
        this.f39327s = (CheckoutBrandDetectionAppearanceStyle) Optional.ofNullable((CheckoutBrandDetectionAppearanceStyle) parcel.readParcelable(CheckoutBrandDetectionAppearanceStyle.class.getClassLoader())).orElseThrow(new b(9));
        if (parcel.readByte() > 0) {
            ArrayList arrayList = new ArrayList();
            this.f39328t = arrayList;
            parcel.readStringList(arrayList);
        }
        this.f39301K = parcel.readByte() != 0;
        this.f39330w = (BillingAddress) parcel.readParcelable(BillingAddress.class.getClassLoader());
        this.f39331x = (ComponentName) parcel.readParcelable(ComponentName.class.getClassLoader());
        this.f39316f = parcel.readString();
        this.f39315e = parcel.readString();
        this.u = (SamsungPayConfig) parcel.readParcelable(SamsungPayConfig.class.getClassLoader());
        this.f39308R = parcel.readByte() != 0;
        this.f39309S = parcel.readByte() != 0;
        this.f39303M = parcel.readByte() != 0;
        this.f39310T = parcel.readByte() != 0;
        this.f39332y = (ThreeDSConfig) parcel.readParcelable(ThreeDSConfig.class.getClassLoader());
        this.f39333z = ParcelUtils.readParcelableMap(parcel);
        this.f39291A = (UiComponentsConfig) parcel.readParcelable(UiComponentsConfig.class.getClassLoader());
        this.f39292B = (MbWayConfig) parcel.readParcelable(MbWayConfig.class.getClassLoader());
        this.f39302L = parcel.readByte() != 0;
        this.f39294D = (AfterpayPacificConfig) parcel.readParcelable(AfterpayPacificConfig.class.getClassLoader());
        this.f39295E = (CheckoutPaymentBrandConfig) parcel.readParcelable(CheckoutPaymentBrandConfig.class.getClassLoader());
        int readInt = parcel.readInt();
        if (readInt > -1) {
            this.f39293C = EnumSet.noneOf(GooglePaySubmitType.class);
            for (int i12 = 0; i12 < readInt; i12++) {
                this.f39293C.add((GooglePaySubmitType) parcel.readParcelable(GooglePaySubmitType.class.getClassLoader()));
            }
        }
        this.f39317g = parcel.readString();
    }
}
