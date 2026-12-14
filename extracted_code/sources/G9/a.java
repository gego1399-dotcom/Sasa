package G9;

import com.checkout.components.interfaces.model.rememberme.HintType;

/* loaded from: classes3.dex */
public abstract /* synthetic */ class a {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f5674a;

    static {
        int[] iArr = new int[HintType.values().length];
        try {
            iArr[HintType.EMAIL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[HintType.PHONE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[HintType.WHATSAPP.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f5674a = iArr;
    }
}
