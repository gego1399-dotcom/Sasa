package Rd;

import com.adjust.sdk.Constants;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public abstract class U0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Charset f14066a = Charset.forName(Constants.ENCODING);

    public abstract A a();

    public final B b(String str, long j10, boolean z5) {
        A a2 = a();
        T0 t02 = ((B) this).f13951k;
        if (t02 != null) {
            J a10 = t02.a();
            a10.f13988e = Long.valueOf(j10);
            a10.f13989f = z5;
            a10.m = (byte) (a10.m | 2);
            if (str != null) {
                D2.a aVar = new D2.a(3);
                aVar.u(str);
                a10.f13991h = aVar.o();
            }
            a2.f13938j = a10.a();
        }
        return a2.a();
    }
}
