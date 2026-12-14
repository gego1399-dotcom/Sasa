package Gm;

import Em.InterfaceC0310o;
import Em.Q;
import Gl.w;
import Ig.A;
import Ig.r;
import Vl.C1019j;
import Vl.C1022m;
import androidx.room.I;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class b implements InterfaceC0310o {

    /* renamed from: b, reason: collision with root package name */
    public static final w f6032b;

    /* renamed from: a, reason: collision with root package name */
    public final r f6033a;

    static {
        Pattern pattern = w.f5991d;
        f6032b = I.f1("application/json; charset=UTF-8");
    }

    public b(r rVar) {
        this.f6033a = rVar;
    }

    @Override // Em.InterfaceC0310o
    public final Object h(Object obj) {
        C1019j c1019j = new C1019j();
        this.f6033a.toJson(new A(c1019j), obj);
        C1022m content = c1019j.X0(c1019j.f17162b);
        Intrinsics.d(content, "content");
        return new Q(f6032b, content);
    }
}
