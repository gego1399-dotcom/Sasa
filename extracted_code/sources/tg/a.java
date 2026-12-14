package Tg;

import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* loaded from: classes4.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final List f15818a = CollectionsKt.listOf(CheckoutConstants.PaymentBrands.AMEX, "MASTERCARD", "VISA");

    /* renamed from: b, reason: collision with root package name */
    public static final List f15819b = CollectionsKt.listOf("PAN_ONLY", "CRYPTOGRAM_3DS");

    public static List a() {
        return f15819b;
    }

    public static List b() {
        return f15818a;
    }
}
