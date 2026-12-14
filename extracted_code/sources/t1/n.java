package t1;

import S0.AbstractC0880o;
import S0.AbstractC0882q;
import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import y0.C5283a;

/* loaded from: classes3.dex */
public final class n extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f55076c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f55077d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(o oVar, int i10) {
        super(1);
        this.f55076c = i10;
        this.f55077d = oVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f55076c) {
            case 0:
                C5283a c5283a = (C5283a) obj;
                o oVar = this.f55077d;
                View c2 = j.c(oVar);
                if (!c2.isFocused() && !c2.hasFocus()) {
                    if (!y0.g.k(c2, y0.g.n(c5283a.f57975a), j.b(AbstractC0880o.h(oVar).getFocusOwner(), AbstractC0882q.q(oVar), c2))) {
                        c5283a.f57976b = true;
                    }
                }
                return Unit.INSTANCE;
            default:
                C5283a c5283a2 = (C5283a) obj;
                o oVar2 = this.f55077d;
                View c4 = j.c(oVar2);
                if (c4.hasFocus()) {
                    y0.j focusOwner = AbstractC0880o.h(oVar2).getFocusOwner();
                    View q5 = AbstractC0882q.q(oVar2);
                    if (c4 instanceof ViewGroup) {
                        Rect b7 = j.b(focusOwner, q5, c4);
                        Integer n = y0.g.n(c5283a2.f57975a);
                        int intValue = n != null ? n.intValue() : 130;
                        FocusFinder focusFinder = FocusFinder.getInstance();
                        View view = oVar2.f55078o;
                        View findNextFocus = view != null ? focusFinder.findNextFocus((ViewGroup) q5, view, intValue) : focusFinder.findNextFocusFromRect((ViewGroup) q5, b7, intValue);
                        if (findNextFocus != null && j.a(c4, findNextFocus)) {
                            findNextFocus.requestFocus(intValue, b7);
                            c5283a2.f57976b = true;
                        } else if (!q5.requestFocus()) {
                            throw new IllegalStateException("host view did not take focus");
                        }
                    } else if (!q5.requestFocus()) {
                        throw new IllegalStateException("host view did not take focus");
                    }
                }
                return Unit.INSTANCE;
        }
    }
}
