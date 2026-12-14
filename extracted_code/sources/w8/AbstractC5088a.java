package w8;

import com.checkout.components.interfaces.Environment;

/* renamed from: w8.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC5088a {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f56938a;

    static {
        int[] iArr = new int[Environment.values().length];
        try {
            iArr[Environment.PRODUCTION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[Environment.SANDBOX.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f56938a = iArr;
    }
}
