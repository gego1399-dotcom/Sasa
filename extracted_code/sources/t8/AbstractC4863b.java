package t8;

import com.checkout.components.interfaces.Environment;
import l8.EnumC4145a;

/* renamed from: t8.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC4863b {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f55143a;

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
        f55143a = iArr;
        int[] iArr2 = new int[EnumC4145a.values().length];
        try {
            iArr2[0] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            EnumC4145a enumC4145a = EnumC4145a.f51341b;
            iArr2[1] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            EnumC4145a enumC4145a2 = EnumC4145a.f51341b;
            iArr2[2] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            EnumC4145a enumC4145a3 = EnumC4145a.f51341b;
            iArr2[4] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            EnumC4145a enumC4145a4 = EnumC4145a.f51341b;
            iArr2[5] = 5;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            EnumC4145a enumC4145a5 = EnumC4145a.f51341b;
            iArr2[3] = 6;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            EnumC4145a enumC4145a6 = EnumC4145a.f51341b;
            iArr2[7] = 7;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            EnumC4145a enumC4145a7 = EnumC4145a.f51341b;
            iArr2[8] = 8;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            EnumC4145a enumC4145a8 = EnumC4145a.f51341b;
            iArr2[6] = 9;
        } catch (NoSuchFieldError unused11) {
        }
    }
}
