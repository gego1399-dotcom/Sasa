package fa;

import com.checkout.components.ui.model.CardScheme;

/* renamed from: fa.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC3292g {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f44649a;

    static {
        int[] iArr = new int[CardScheme.values().length];
        try {
            iArr[CardScheme.AMERICAN_EXPRESS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[CardScheme.DISCOVER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[CardScheme.JCB.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[CardScheme.VISA.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[CardScheme.MASTERCARD.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f44649a = iArr;
    }
}
