package Gg;

import com.shakebugs.shake.ShakeScreen;

/* loaded from: classes4.dex */
public abstract /* synthetic */ class a {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f5737a;

    static {
        int[] iArr = new int[ShakeScreen.values().length];
        f5737a = iArr;
        try {
            iArr[ShakeScreen.NEW.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f5737a[ShakeScreen.HOME.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f5737a[ShakeScreen.CHAT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
