package Eg;

import com.shakebugs.shake.ShakeScreen;

/* loaded from: classes4.dex */
public abstract /* synthetic */ class a {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f4281a;

    static {
        int[] iArr = new int[ShakeScreen.values().length];
        try {
            iArr[ShakeScreen.HOME.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ShakeScreen.NEW.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ShakeScreen.CHAT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f4281a = iArr;
    }
}
