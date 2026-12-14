package m7;

import com.checkout.components.rememberme.model.SelectedPaymentMethod;

/* loaded from: classes3.dex */
public abstract /* synthetic */ class g {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f51658a;

    static {
        int[] iArr = new int[SelectedPaymentMethod.values().length];
        try {
            iArr[SelectedPaymentMethod.ADD_CARD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SelectedPaymentMethod.SAVED_CARD.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[SelectedPaymentMethod.NONE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f51658a = iArr;
    }
}
