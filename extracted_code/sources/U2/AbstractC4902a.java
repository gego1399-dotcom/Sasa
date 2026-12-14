package u2;

import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.Z;
import androidx.lifecycle.n0;
import h0.C;
import h0.C3507s;
import h0.InterfaceC3500o;
import t6.e;

/* renamed from: u2.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC4902a {

    /* renamed from: a, reason: collision with root package name */
    public static final C f55379a = new C(new e(14));

    public static n0 a(InterfaceC3500o interfaceC3500o) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        n0 n0Var = (n0) c3507s.j(f55379a);
        if (n0Var == null) {
            c3507s.W(1260197609);
            n0Var = Z.d((View) c3507s.j(AndroidCompositionLocals_androidKt.f21103f));
        } else {
            c3507s.W(1260196493);
        }
        c3507s.p(false);
        return n0Var;
    }
}
