package r2;

import androidx.lifecycle.EnumC1342p;

/* renamed from: r2.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC4688b {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f54515a;

    static {
        int[] iArr = new int[EnumC1342p.values().length];
        try {
            iArr[EnumC1342p.ON_START.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC1342p.ON_STOP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC1342p.ON_RESUME.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[EnumC1342p.ON_PAUSE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f54515a = iArr;
    }
}
