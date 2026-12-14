package l7;

import com.checkout.components.ui.model.CountryPickerType;

/* loaded from: classes3.dex */
public abstract /* synthetic */ class s {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f51340a;

    static {
        int[] iArr = new int[CountryPickerType.values().length];
        try {
            iArr[CountryPickerType.Phone.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[CountryPickerType.Address.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f51340a = iArr;
    }
}
