package com.oppwa.mobile.connect.utils;

import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import io.card.payment.CardIOActivity;
import java.util.Optional;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'd' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes4.dex */
final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f39957d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f39958e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f39959f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f39960g;

    /* renamed from: h, reason: collision with root package name */
    public static final a f39961h;

    /* renamed from: i, reason: collision with root package name */
    public static final a f39962i;

    /* renamed from: j, reason: collision with root package name */
    public static final a f39963j;

    /* renamed from: k, reason: collision with root package name */
    public static final a f39964k;

    /* renamed from: l, reason: collision with root package name */
    public static final a f39965l;
    public static final a m;
    private static final /* synthetic */ a[] n;

    /* renamed from: a, reason: collision with root package name */
    private final String f39966a;

    /* renamed from: b, reason: collision with root package name */
    private String f39967b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f39968c;

    static {
        final int i10 = 0;
        a aVar = new a("CARD_IO", 0, "CardIO", "io.card.payment.CardIOActivity", new b() { // from class: com.oppwa.mobile.connect.utils.h
            @Override // com.oppwa.mobile.connect.utils.b
            public final String a() {
                String sdkVersion;
                String versionName;
                switch (i10) {
                    case 0:
                        sdkVersion = CardIOActivity.sdkVersion();
                        return sdkVersion;
                    default:
                        versionName = SpaySdk.getVersionName();
                        return versionName;
                }
            }
        });
        f39957d = aVar;
        a aVar2 = new a("GOOGLE_PLAY_SERVICES_BASE", 1, "Google Play Services", "com.google.android.gms.security.ProviderInstaller");
        f39958e = aVar2;
        a aVar3 = new a("GOOGLE_PLAY_SERVICES_WALLET", 2, "Google Play Wallet", "com.google.android.gms.wallet.PaymentsClient");
        f39959f = aVar3;
        a aVar4 = new a("IOVATION", 3, "FraudForce", "com.iovation.mobile.android.FraudForceManager");
        f39960g = aVar4;
        a aVar5 = new a("KLARNA", 4, "Klarna", "com.klarna.mobile.sdk.api.payments.KlarnaPaymentView");
        f39961h = aVar5;
        a aVar6 = new a("THREEDS_IPWORKS", 5, "ThreeDS2 IPWorks", "com.nsoftware.ipworks3ds.sdk.ThreeDS2Service");
        f39962i = aVar6;
        final int i11 = 1;
        a aVar7 = new a(CheckoutConstants.PaymentBrands.SAMSUNGPAY, 6, "Samsung Pay", "com.samsung.android.sdk.samsungpay.v2.SamsungPay", new b() { // from class: com.oppwa.mobile.connect.utils.h
            @Override // com.oppwa.mobile.connect.utils.b
            public final String a() {
                String sdkVersion;
                String versionName;
                switch (i11) {
                    case 0:
                        sdkVersion = CardIOActivity.sdkVersion();
                        return sdkVersion;
                    default:
                        versionName = SpaySdk.getVersionName();
                        return versionName;
                }
            }
        });
        f39963j = aVar7;
        a aVar8 = new a(CheckoutConstants.PaymentBrands.AFTERPAY_PACIFIC, 7, "Afterpay Pacific", "com.afterpay.android.Afterpay");
        f39964k = aVar8;
        a aVar9 = new a(CheckoutConstants.PaymentBrands.CASH_APP_PAY, 8, "CashAppPay", "app.cash.paykit.core.CashAppPay");
        f39965l = aVar9;
        a aVar10 = new a(CheckoutConstants.PaymentBrands.AFFIRM, 9, "Affirm", "com.affirm.android.Affirm");
        m = aVar10;
        n = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10};
    }

    private a(String str, int i10, String str2, String str3) {
        this(str, i10, str2, str3, null);
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) n.clone();
    }

    public String a() {
        return this.f39966a;
    }

    public String b() {
        return this.f39967b;
    }

    public boolean c() {
        return this.f39968c;
    }

    private a(String str, int i10, String str2, String str3, b bVar) {
        this.f39966a = str2;
        boolean a2 = a(str3);
        this.f39968c = a2;
        if (a2) {
            try {
                this.f39967b = (String) Optional.ofNullable(bVar).map(new i(0)).orElse(null);
            } catch (Error | Exception e10) {
                Logger.error(e10);
            }
        }
    }

    private boolean a(String str) {
        Class<?> cls;
        try {
            cls = Class.forName(str, false, a.class.getClassLoader());
        } catch (Exception unused) {
            cls = null;
        }
        return cls != null;
    }
}
