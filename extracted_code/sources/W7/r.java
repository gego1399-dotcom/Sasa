package W7;

import com.checkout.components.interfaces.model.paymentsession.StoredCardConsentType;

/* loaded from: classes3.dex */
public abstract /* synthetic */ class r {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f17710a;

    static {
        int[] iArr = new int[StoredCardConsentType.values().length];
        try {
            iArr[StoredCardConsentType.IMPLICIT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[StoredCardConsentType.EXPLICIT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f17710a = iArr;
    }
}
