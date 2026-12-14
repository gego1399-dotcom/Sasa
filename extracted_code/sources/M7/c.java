package M7;

import com.checkout.components.interfaces.component.PaymentButtonAction;

/* loaded from: classes3.dex */
public abstract /* synthetic */ class c {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f10212a;

    static {
        int[] iArr = new int[PaymentButtonAction.values().length];
        try {
            iArr[PaymentButtonAction.PAYMENT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PaymentButtonAction.TOKENIZE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f10212a = iArr;
    }
}
