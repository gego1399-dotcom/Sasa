package Sf;

import android.webkit.ConsoleMessage;

/* loaded from: classes4.dex */
public abstract /* synthetic */ class c {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f15091a;

    static {
        int[] iArr = new int[ConsoleMessage.MessageLevel.values().length];
        f15091a = iArr;
        try {
            iArr[ConsoleMessage.MessageLevel.WARNING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f15091a[ConsoleMessage.MessageLevel.ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f15091a[ConsoleMessage.MessageLevel.LOG.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
