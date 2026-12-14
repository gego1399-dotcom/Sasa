package Am;

import com.huawei.hms.flutter.map.constants.Param;

/* loaded from: classes4.dex */
public interface b {
    void b(Object obj, String str);

    boolean c();

    boolean d();

    boolean e();

    void error(String str, Object... objArr);

    boolean f();

    void g(Throwable th2);

    String getName();

    void h(Exception exc);

    void i(String str, Object... objArr);

    void j(String str, Exception exc);

    boolean k();

    void l(String str);

    void m();

    void n(Object... objArr);

    void o(Integer num);

    void p(String str);

    void q(String str);

    void r(String str);

    default boolean s(int i10) {
        char c2;
        if (i10 == 1) {
            c2 = '(';
        } else if (i10 == 2) {
            c2 = 30;
        } else if (i10 == 3) {
            c2 = 20;
        } else if (i10 == 4) {
            c2 = '\n';
        } else {
            if (i10 != 5) {
                throw null;
            }
            c2 = 0;
        }
        if (c2 == 0) {
            return f();
        }
        if (c2 == '\n') {
            return d();
        }
        if (c2 == 20) {
            return e();
        }
        if (c2 == 30) {
            return c();
        }
        if (c2 == '(') {
            return k();
        }
        StringBuilder sb2 = new StringBuilder("Level [");
        sb2.append(i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? "null" : "TRACE" : "DEBUG" : "INFO" : "WARN" : Param.ERROR);
        sb2.append("] not recognized.");
        throw new IllegalArgumentException(sb2.toString());
    }

    void t(Object obj, String str);
}
