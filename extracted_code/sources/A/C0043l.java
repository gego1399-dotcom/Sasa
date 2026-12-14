package A;

import A0.AbstractC0060d;
import A0.InterfaceC0074s;
import B.C0146l;
import F.EnumC0338i0;
import V3.C0983m;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.ImageButton;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.AndroidComposeView;
import com.shakebugs.shake.internal.t4;
import com.shakebugs.shake.internal.u4;
import e0.B0;
import e0.J1;
import e0.t1;
import h0.H0;
import h0.O0;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: A.l, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0043l extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f150c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f151d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f152e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f153f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0043l(Object obj, Object obj2, Object obj3, int i10) {
        super(1);
        this.f150c = i10;
        this.f151d = obj;
        this.f152e = obj2;
        this.f153f = obj3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        u4 u4Var;
        boolean booleanValue;
        switch (this.f150c) {
            case 0:
                return new C0042k((SnapshotStateList) this.f151d, this.f152e, (C0055y) this.f153f, 0);
            case 1:
                A0.N n = (A0.N) obj;
                O0 o02 = (O0) this.f152e;
                O0 o03 = (O0) this.f151d;
                n.a(o03 != null ? ((Number) o03.getValue()).floatValue() : 1.0f);
                n.f(o02 != null ? ((Number) o02.getValue()).floatValue() : 1.0f);
                n.g(o02 != null ? ((Number) o02.getValue()).floatValue() : 1.0f);
                O0 o04 = (O0) this.f153f;
                n.q(o04 != null ? ((A0.W) o04.getValue()).f285a : A0.W.f283b);
                return Unit.INSTANCE;
            case 2:
                e0 e0Var = (e0) this.f152e;
                f0 f0Var = (f0) this.f153f;
                int ordinal = ((T) obj).ordinal();
                A0.W w6 = null;
                if (ordinal == 0) {
                    l0 l0Var = e0Var.f117a.f205c;
                    if (l0Var != null) {
                        w6 = new A0.W(l0Var.f154a);
                    } else {
                        l0 l0Var2 = f0Var.f129a.f205c;
                        if (l0Var2 != null) {
                            w6 = new A0.W(l0Var2.f154a);
                        }
                    }
                } else if (ordinal == 1) {
                    w6 = (A0.W) this.f151d;
                } else {
                    if (ordinal != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    l0 l0Var3 = f0Var.f129a.f205c;
                    if (l0Var3 != null) {
                        w6 = new A0.W(l0Var3.f154a);
                    } else {
                        l0 l0Var4 = e0Var.f117a.f205c;
                        if (l0Var4 != null) {
                            w6 = new A0.W(l0Var4.f154a);
                        }
                    }
                }
                return new A0.W(w6 != null ? w6.f285a : A0.W.f283b);
            case 3:
                SnapshotStateList snapshotStateList = (SnapshotStateList) this.f151d;
                C0983m c0983m = (C0983m) this.f152e;
                snapshotStateList.add(c0983m);
                return new C0042k((W3.o) this.f153f, c0983m, snapshotStateList);
            case 4:
                View it = (View) obj;
                Intrinsics.d(it, "it");
                ImageButton imageButton = (ImageButton) this.f151d;
                imageButton.setAlpha(0.3f);
                imageButton.setEnabled(false);
                EditText editText = (EditText) this.f152e;
                if (editText != null) {
                    editText.setEnabled(false);
                }
                u4Var = ((t4) this.f153f).viewModel;
                if (u4Var != null) {
                    u4Var.a(String.valueOf(editText != null ? editText.getText() : null));
                }
                if (editText != null) {
                    editText.setText("");
                }
                return Unit.INSTANCE;
            case 5:
                C0146l c0146l = (C0146l) obj;
                float floatValue = ((Number) ((H0) c0146l.f1223e).getValue()).floatValue();
                kotlin.jvm.internal.t tVar = (kotlin.jvm.internal.t) this.f151d;
                float f6 = floatValue - tVar.f50899a;
                J1 j12 = (J1) this.f152e;
                float b7 = j12.b();
                j12.d(b7 + f6);
                float abs = Math.abs(b7 - j12.b());
                tVar.f50899a = ((Number) ((H0) c0146l.f1223e).getValue()).floatValue();
                ((kotlin.jvm.internal.t) this.f153f).f50899a = ((Number) c0146l.f1219a.f1067b.invoke(c0146l.f1224f)).floatValue();
                if (Math.abs(f6 - abs) > 0.5f) {
                    ((H0) c0146l.f1227i).setValue(Boolean.FALSE);
                    c0146l.f1222d.invoke();
                }
                return Unit.INSTANCE;
            case 6:
                float floatValue2 = ((Number) obj).floatValue();
                dl.G g8 = (dl.G) this.f151d;
                t1 t1Var = (t1) this.f152e;
                dl.J.x(g8, null, null, new Z0.c(t1Var, floatValue2, null), 3).l(new B0(t1Var, (Function0) this.f153f, 1));
                return Unit.INSTANCE;
            case 7:
                Q0.a0 a0Var = (Q0.a0) obj;
                f0.p pVar = (f0.p) this.f152e;
                float c2 = ((Q0.O) this.f151d).B() ? pVar.f44372o.d().c(pVar.f44372o.f44365h.getValue()) : pVar.f44372o.g();
                EnumC0338i0 enumC0338i0 = pVar.f44374q;
                float f10 = enumC0338i0 == EnumC0338i0.f4685b ? c2 : 0.0f;
                if (enumC0338i0 != EnumC0338i0.f4684a) {
                    c2 = 0.0f;
                }
                Q0.a0.f(a0Var, (Q0.b0) this.f153f, Mj.a.R(f10), Mj.a.R(c2));
                return Unit.INSTANCE;
            case 8:
                k5.e eVar = (k5.e) this.f151d;
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.f152e;
                k5.h hVar = (k5.h) this.f153f;
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(hVar);
                } else {
                    eVar.f50530a.getViewTreeObserver().removeOnPreDrawListener(hVar);
                }
                return Unit.INSTANCE;
            case 9:
                t1.q qVar = (t1.q) this.f151d;
                LayoutNode layoutNode = (LayoutNode) this.f152e;
                t1.q qVar2 = (t1.q) this.f153f;
                InterfaceC0074s v10 = ((C0.d) obj).j0().v();
                if (qVar.getView().getVisibility() != 8) {
                    qVar.f55054x = true;
                    S0.u0 u0Var = layoutNode.m;
                    AndroidComposeView androidComposeView = u0Var instanceof AndroidComposeView ? (AndroidComposeView) u0Var : null;
                    if (androidComposeView != null) {
                        Canvas a2 = AbstractC0060d.a(v10);
                        androidComposeView.getAndroidViewsHandler$ui_release().getClass();
                        qVar2.draw(a2);
                    }
                    qVar.f55054x = false;
                }
                return Unit.INSTANCE;
            default:
                y0.x xVar = (y0.x) obj;
                if (Intrinsics.areEqual(xVar, (y0.x) this.f151d)) {
                    booleanValue = false;
                } else {
                    if (Intrinsics.areEqual(xVar, ((y0.l) this.f152e).f57996c)) {
                        throw new IllegalStateException("Focus search landed at the root.");
                    }
                    booleanValue = ((Boolean) ((Function1) this.f153f).invoke(xVar)).booleanValue();
                }
                return Boolean.valueOf(booleanValue);
        }
    }
}
