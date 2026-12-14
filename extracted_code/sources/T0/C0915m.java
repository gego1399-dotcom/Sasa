package T0;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.platform.AndroidComposeView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import y0.C5286d;
import z0.C5365c;

/* renamed from: T0.m, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0915m extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f15405c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AndroidComposeView f15406d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0915m(AndroidComposeView androidComposeView, int i10) {
        super(1);
        this.f15405c = i10;
        this.f15406d = androidComposeView;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C5286d c5286d;
        int i10 = this.f15405c;
        AndroidComposeView androidComposeView = this.f15406d;
        switch (i10) {
            case 0:
                int i11 = ((J0.a) obj).f8131a;
                if (i11 == 1) {
                    r3 = androidComposeView.isInTouchMode();
                } else if (i11 != 2) {
                    r3 = false;
                } else if (androidComposeView.isInTouchMode()) {
                    r3 = androidComposeView.requestFocusFromTouch();
                }
                return Boolean.valueOf(r3);
            case 1:
                KeyEvent keyEvent = ((K0.b) obj).f8782a;
                long E10 = K0.c.E(keyEvent);
                if (K0.a.a(E10, K0.a.f8769b)) {
                    c5286d = new C5286d(2);
                } else if (K0.a.a(E10, K0.a.f8770c)) {
                    c5286d = new C5286d(1);
                } else if (K0.a.a(E10, K0.a.f8776i)) {
                    c5286d = new C5286d(keyEvent.isShiftPressed() ? 2 : 1);
                } else {
                    c5286d = K0.a.a(E10, K0.a.f8774g) ? new C5286d(4) : K0.a.a(E10, K0.a.f8773f) ? new C5286d(3) : (K0.a.a(E10, K0.a.f8771d) || K0.a.a(E10, K0.a.m)) ? new C5286d(5) : (K0.a.a(E10, K0.a.f8772e) || K0.a.a(E10, K0.a.n)) ? new C5286d(6) : (K0.a.a(E10, K0.a.f8775h) || K0.a.a(E10, K0.a.f8778k) || K0.a.a(E10, K0.a.f8780o)) ? new C5286d(7) : (K0.a.a(E10, K0.a.f8768a) || K0.a.a(E10, K0.a.f8779l)) ? new C5286d(8) : null;
                }
                if (c5286d != null) {
                    int i12 = c5286d.f57983a;
                    if (K0.c.F(keyEvent) == 2) {
                        Integer n = y0.g.n(i12);
                        C5365c embeddedViewFocusRect = androidComposeView.getEmbeddedViewFocusRect();
                        Boolean f6 = ((y0.l) androidComposeView.getFocusOwner()).f(i12, embeddedViewFocusRect, new C0926s(c5286d, 1));
                        if (f6 != null ? f6.booleanValue() : true) {
                            return Boolean.TRUE;
                        }
                        if (!(i12 == 1 || i12 == 2)) {
                            return Boolean.FALSE;
                        }
                        if (n != null) {
                            int intValue = n.intValue();
                            Object obj2 = A0.f15169f.get();
                            Intrinsics.checkNotNull(obj2);
                            A0 a02 = (A0) obj2;
                            View view = androidComposeView;
                            while (true) {
                                if (view != null) {
                                    View rootView = androidComposeView.getRootView();
                                    Intrinsics.b(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
                                    view = a02.b(intValue, view, (ViewGroup) rootView);
                                    if (view != null) {
                                        C0919o c0919o = N.f15266a;
                                        if (!Intrinsics.areEqual(view, androidComposeView)) {
                                            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                                                if (parent == androidComposeView) {
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    view = null;
                                }
                            }
                            if (Intrinsics.areEqual(view, androidComposeView)) {
                                view = null;
                            }
                            if (view != null) {
                                Rect v10 = embeddedViewFocusRect != null ? A0.M.v(embeddedViewFocusRect) : null;
                                if (v10 == null) {
                                    throw new IllegalStateException("Invalid rect");
                                }
                                View rootView2 = androidComposeView.getRootView();
                                Intrinsics.b(rootView2, "null cannot be cast to non-null type android.view.ViewGroup");
                                ViewGroup viewGroup = (ViewGroup) rootView2;
                                viewGroup.offsetDescendantRectToMyCoords(androidComposeView, v10);
                                viewGroup.offsetRectIntoDescendantCoords(view, v10);
                                if (y0.g.k(view, n, v10)) {
                                    return Boolean.TRUE;
                                }
                            }
                        }
                        if (!((y0.l) androidComposeView.getFocusOwner()).c(i12, false, false)) {
                            return Boolean.TRUE;
                        }
                        Boolean f10 = ((y0.l) androidComposeView.getFocusOwner()).f(i12, null, new C0926s(c5286d, 0));
                        return Boolean.valueOf(f10 != null ? f10.booleanValue() : true);
                    }
                }
                return Boolean.FALSE;
            case 2:
                Function0 function0 = (Function0) obj;
                Handler handler = androidComposeView.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    function0.invoke();
                } else {
                    Handler handler2 = androidComposeView.getHandler();
                    if (handler2 != null) {
                        handler2.post(new RunnableC0934w(0, function0));
                    }
                }
                return Unit.INSTANCE;
            default:
                return new U(androidComposeView, androidComposeView.getTextInputService(), (dl.G) obj);
        }
    }
}
