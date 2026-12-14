package R7;

import com.checkout.components.interfaces.Environment;
import com.checkout.components.interfaces.model.AddressField;

/* loaded from: classes3.dex */
public abstract /* synthetic */ class a {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f13784a;

    static {
        int[] iArr = new int[Environment.values().length];
        try {
            iArr[Environment.SANDBOX.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[Environment.PRODUCTION.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f13784a = iArr;
        int[] iArr2 = new int[AddressField.Companion.Name.values().length];
        try {
            iArr2[AddressField.Companion.Name.AddressLine1.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[AddressField.Companion.Name.AddressLine2.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[AddressField.Companion.Name.City.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[AddressField.Companion.Name.State.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[AddressField.Companion.Name.Zip.ordinal()] = 5;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[AddressField.Companion.Name.Country.ordinal()] = 6;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[AddressField.Companion.Name.Email.ordinal()] = 7;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr2[AddressField.Companion.Name.FirstName.ordinal()] = 8;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr2[AddressField.Companion.Name.LastName.ordinal()] = 9;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr2[AddressField.Companion.Name.Phone.ordinal()] = 10;
        } catch (NoSuchFieldError unused12) {
        }
    }
}
