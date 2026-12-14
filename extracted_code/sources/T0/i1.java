package T0;

import androidx.lifecycle.EnumC1342p;

/* loaded from: classes3.dex */
public abstract /* synthetic */ class i1 {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f15385a;

    static {
        int[] iArr = new int[EnumC1342p.values().length];
        try {
            iArr[EnumC1342p.ON_CREATE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC1342p.ON_START.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC1342p.ON_STOP.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[EnumC1342p.ON_DESTROY.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[EnumC1342p.ON_PAUSE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[EnumC1342p.ON_RESUME.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[EnumC1342p.ON_ANY.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        f15385a = iArr;
    }
}
