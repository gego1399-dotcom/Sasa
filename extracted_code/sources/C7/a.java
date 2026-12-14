package C7;

import com.checkout.components.ui.model.CardScheme;

/* loaded from: classes3.dex */
public abstract /* synthetic */ class a {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f2634a;

    static {
        int[] iArr = new int[CardScheme.values().length];
        try {
            iArr[CardScheme.CARTES_BANCAIRES.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[CardScheme.VISA.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[CardScheme.MASTERCARD.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f2634a = iArr;
    }
}
