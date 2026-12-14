package I;

import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import h0.C3474b;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function1;
import q1.InterfaceC4633e;

/* renamed from: I.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0460c implements InterfaceC0464g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6793a;

    public /* synthetic */ C0460c(int i10) {
        this.f6793a = i10;
    }

    public static final C0458a b(int i10, String str) {
        WeakHashMap weakHashMap = q0.f6868v;
        return new C0458a(i10, str);
    }

    public static final o0 d(int i10, String str) {
        WeakHashMap weakHashMap = q0.f6868v;
        return new o0(new U(0, 0, 0, 0), str);
    }

    public static q0 e(InterfaceC3500o interfaceC3500o) {
        q0 q0Var;
        C3507s c3507s = (C3507s) interfaceC3500o;
        View view = (View) c3507s.j(AndroidCompositionLocals_androidKt.f21103f);
        WeakHashMap weakHashMap = q0.f6868v;
        synchronized (weakHashMap) {
            try {
                Object obj = weakHashMap.get(view);
                if (obj == null) {
                    obj = new q0(view);
                    weakHashMap.put(view, obj);
                }
                q0Var = (q0) obj;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        boolean h6 = c3507s.h(q0Var) | c3507s.h(view);
        Object K5 = c3507s.K();
        if (h6 || K5 == C3498n.f45850a) {
            K5 = new B.M(15, q0Var, view);
            c3507s.g0(K5);
        }
        C3474b.d(q0Var, (Function1) K5, c3507s);
        return q0Var;
    }

    @Override // I.InterfaceC0464g
    public void c(InterfaceC4633e interfaceC4633e, int i10, int[] iArr, q1.t tVar, int[] iArr2) {
        switch (this.f6793a) {
            case 0:
                AbstractC0467j.b(iArr, iArr2, false);
                break;
            case 1:
                AbstractC0467j.c(i10, iArr, iArr2, false);
                break;
            case 2:
                if (tVar != q1.t.f54259a) {
                    AbstractC0467j.b(iArr, iArr2, true);
                    break;
                } else {
                    AbstractC0467j.c(i10, iArr, iArr2, false);
                    break;
                }
            default:
                if (tVar != q1.t.f54259a) {
                    AbstractC0467j.c(i10, iArr, iArr2, true);
                    break;
                } else {
                    AbstractC0467j.b(iArr, iArr2, false);
                    break;
                }
        }
    }

    public String toString() {
        switch (this.f6793a) {
            case 0:
                return "AbsoluteArrangement#Left";
            case 1:
                return "AbsoluteArrangement#Right";
            case 2:
                return "Arrangement#End";
            case 3:
                return "Arrangement#Start";
            default:
                return super.toString();
        }
    }
}
