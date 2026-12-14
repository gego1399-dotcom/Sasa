package l8;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: l8.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC4145a {

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC4145a f51341b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC4145a[] f51342c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ Dj.b f51343d;

    /* renamed from: a, reason: collision with root package name */
    public final String f51344a;

    static {
        EnumC4145a enumC4145a = new EnumC4145a("NotEnoughFunds", 0, "not_enough_funds");
        EnumC4145a enumC4145a2 = new EnumC4145a("InvalidPaymentSessionData", 1, "invalid_payment_session_data");
        EnumC4145a enumC4145a3 = new EnumC4145a("InvalidCustomerData", 2, "invalid_customer_data");
        EnumC4145a enumC4145a4 = new EnumC4145a("CustomerMisconfiguration", 3, "customer_misconfiguration");
        EnumC4145a enumC4145a5 = new EnumC4145a("MerchantMisconfiguration", 4, "merchant_misconfiguration");
        EnumC4145a enumC4145a6 = new EnumC4145a("TryAgain", 5, "try_again");
        f51341b = enumC4145a6;
        EnumC4145a[] enumC4145aArr = {enumC4145a, enumC4145a2, enumC4145a3, enumC4145a4, enumC4145a5, enumC4145a6, new EnumC4145a("PaymentCancelled", 6, "payment_cancelled"), new EnumC4145a("PaymentExpiredTypo", 7, "paymnet_expired"), new EnumC4145a("PaymentExpired", 8, "payment_expired")};
        f51342c = enumC4145aArr;
        f51343d = y.P(enumC4145aArr);
    }

    public EnumC4145a(String str, int i10, String str2) {
        this.f51344a = str2;
    }

    public static EnumC4145a valueOf(String str) {
        return (EnumC4145a) Enum.valueOf(EnumC4145a.class, str);
    }

    public static EnumC4145a[] values() {
        return (EnumC4145a[]) f51342c.clone();
    }
}
