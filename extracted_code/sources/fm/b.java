package Fm;

import Em.InterfaceC0310o;
import Em.Q;
import Gl.w;
import Vl.C1018i;
import Vl.C1019j;
import Vl.C1022m;
import androidx.room.I;
import com.adjust.sdk.Constants;
import com.google.gson.i;
import com.google.gson.x;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class b implements InterfaceC0310o {

    /* renamed from: c, reason: collision with root package name */
    public static final w f5270c;

    /* renamed from: d, reason: collision with root package name */
    public static final Charset f5271d;

    /* renamed from: a, reason: collision with root package name */
    public final i f5272a;

    /* renamed from: b, reason: collision with root package name */
    public final x f5273b;

    static {
        Pattern pattern = w.f5991d;
        f5270c = I.f1("application/json; charset=UTF-8");
        f5271d = Charset.forName(Constants.ENCODING);
    }

    public b(i iVar, x xVar) {
        this.f5272a = iVar;
        this.f5273b = xVar;
    }

    @Override // Em.InterfaceC0310o
    public final Object h(Object obj) {
        C1019j c1019j = new C1019j();
        Qe.b g8 = this.f5272a.g(new OutputStreamWriter(new C1018i(c1019j), f5271d));
        this.f5273b.c(g8, obj);
        g8.close();
        C1022m content = c1019j.X0(c1019j.f17162b);
        Intrinsics.d(content, "content");
        return new Q(f5270c, content);
    }
}
