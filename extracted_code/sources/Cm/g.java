package Cm;

import com.huawei.hms.flutter.map.constants.Param;
import g0.AbstractC3328c;
import java.io.PrintStream;

/* loaded from: classes4.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final int f2788a;

    /* renamed from: b, reason: collision with root package name */
    public static final int f2789b;

    static {
        int i10;
        String[] strArr = {"System.out", "stdout", "sysout"};
        String property = System.getProperty("slf4j.internal.report.stream");
        int i11 = 2;
        if (property != null && !property.isEmpty()) {
            for (int i12 = 0; i12 < 3; i12++) {
                if (strArr[i12].equalsIgnoreCase(property)) {
                    i10 = 2;
                    break;
                }
            }
        }
        i10 = 1;
        f2788a = i10;
        String property2 = System.getProperty("slf4j.internal.verbosity");
        if (property2 != null && !property2.isEmpty()) {
            if (property2.equalsIgnoreCase("DEBUG")) {
                i11 = 1;
            } else if (property2.equalsIgnoreCase(Param.ERROR)) {
                i11 = 4;
            } else if (property2.equalsIgnoreCase("WARN")) {
                i11 = 3;
            }
        }
        f2789b = i11;
    }

    public static final void a(String str) {
        c().println("SLF4J(E): " + str);
    }

    public static final void b(String str, Throwable th2) {
        c().println("SLF4J(E): " + str);
        c().println("SLF4J(E): Reported exception:");
        th2.printStackTrace(c());
    }

    public static PrintStream c() {
        return AbstractC3328c.d(f2788a) != 1 ? System.err : System.out;
    }

    public static void d(String str) {
        if (AbstractC3328c.d(2) >= AbstractC3328c.d(f2789b)) {
            c().println("SLF4J(I): " + str);
        }
    }

    public static final void e(String str) {
        if (AbstractC3328c.d(3) >= AbstractC3328c.d(f2789b)) {
            c().println("SLF4J(W): " + str);
        }
    }
}
