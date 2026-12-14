package fa;

import com.checkout.components.interfaces.uicustomisation.font.FontWeight;

/* renamed from: fa.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC3288c {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f44644a;

    static {
        int[] iArr = new int[FontWeight.values().length];
        try {
            iArr[FontWeight.Light.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[FontWeight.Normal.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[FontWeight.Medium.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[FontWeight.SemiBold.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[FontWeight.Bold.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[FontWeight.ExtraBold.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        f44644a = iArr;
    }
}
