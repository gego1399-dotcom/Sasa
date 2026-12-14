package com.google.android.gms.internal.measurement;

/* loaded from: classes3.dex */
public abstract class E {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f29638a = {"com.google.common.flogger.util.StackWalkerStackGetter", "com.google.common.flogger.util.JavaLangAccessStackGetter"};

    /* renamed from: b, reason: collision with root package name */
    public static final G f29639b;

    static {
        G g8;
        int i10 = 0;
        while (true) {
            if (i10 >= 2) {
                g8 = new G();
                break;
            }
            g8 = null;
            try {
                g8 = (G) Class.forName(f29638a[i10]).asSubclass(G.class).getDeclaredConstructor(null).newInstance(null);
            } catch (Throwable unused) {
            }
            if (g8 != null) {
                break;
            } else {
                i10++;
            }
        }
        f29639b = g8;
    }

    public static StackTraceElement[] a(int i10) {
        if (i10 <= 0 && i10 != -1) {
            throw new IllegalArgumentException("invalid maximum depth: 0");
        }
        f29639b.getClass();
        if (!(i10 == -1 || i10 > 0)) {
            throw new IllegalArgumentException("maxDepth must be > 0 or -1");
        }
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        String name = D8.class.getName();
        int i11 = 3;
        boolean z5 = false;
        while (true) {
            if (i11 >= stackTrace.length) {
                i11 = -1;
                break;
            }
            if (stackTrace[i11].getClassName().equals(name)) {
                z5 = true;
            } else if (z5) {
                break;
            }
            i11++;
        }
        if (i11 == -1) {
            return new StackTraceElement[0];
        }
        int length = stackTrace.length - i11;
        if (i10 <= 0 || i10 >= length) {
            i10 = length;
        }
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[i10];
        System.arraycopy(stackTrace, i11, stackTraceElementArr, 0, i10);
        return stackTraceElementArr;
    }
}
