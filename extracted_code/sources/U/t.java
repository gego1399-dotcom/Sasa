package U;

import I.AbstractC0471n;
import I.F;
import I.r0;
import android.app.RemoteAction;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.view.textclassifier.TextClassification;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p0.C4557b;
import t0.C4834o;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public static final t f15964a = new t();

    public static void c(E.e eVar, Context context, S.h hVar) {
        if (context == null) {
            return;
        }
        int i10 = hVar.f14630c;
        TextClassification textClassification = hVar.f14629b;
        if (i10 < 0) {
            F f6 = new F(2, textClassification);
            Drawable icon = textClassification.getIcon();
            E.e.b(eVar, f6, icon != null ? new C4557b(true, -1123224187, new r0(4, icon)) : null, new l(2, context, textClassification), 6);
        } else {
            RemoteAction remoteAction = textClassification.getActions().get(i10);
            E.e.b(eVar, new F(3, remoteAction), ((i10 == 0) || remoteAction.shouldShowIcon()) ? new C4557b(true, -1261173016, new r0(5, remoteAction)) : null, new m(1, remoteAction), 6);
        }
    }

    public final void a(Drawable drawable, InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(257732500);
        int i11 = (c3507s.h(drawable) ? 4 : 2) | i10;
        if (c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            InterfaceC4837r g8 = androidx.compose.foundation.layout.c.g(C4834o.f54997a, E.f.f3618j);
            boolean h6 = c3507s.h(drawable);
            Object K5 = c3507s.K();
            if (h6 || K5 == C3498n.f45850a) {
                K5 = new B9.e(22, drawable);
                c3507s.g0(K5);
            }
            AbstractC0471n.a(androidx.compose.ui.draw.a.a(g8, (Function1) K5), c3507s, 0);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Aj.b(this, drawable, i10, 11);
        }
    }

    public final void b(final Icon icon, InterfaceC3500o interfaceC3500o, final int i10) {
        C3497m0 r5;
        Function2 function2;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(2116504409);
        int i11 = (c3507s.h(icon) ? 4 : 2) | i10;
        if (c3507s.N(i11 & 1, (i11 & 19) != 18)) {
            Context context = (Context) c3507s.j(AndroidCompositionLocals_androidKt.f21099b);
            boolean f6 = c3507s.f(icon) | c3507s.f(context);
            Object K5 = c3507s.K();
            if (f6 || K5 == C3498n.f45850a) {
                K5 = icon.loadDrawable(context);
                c3507s.g0(K5);
            }
            Drawable drawable = (Drawable) K5;
            if (drawable == null) {
                r5 = c3507s.r();
                if (r5 != null) {
                    final int i12 = 0;
                    function2 = new Function2(this, icon, i10, i12) { // from class: U.s

                        /* renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f15961a;

                        /* renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ t f15962b;

                        /* renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ Icon f15963c;

                        {
                            this.f15961a = i12;
                            this.f15962b = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i13 = this.f15961a;
                            InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj;
                            ((Integer) obj2).getClass();
                            switch (i13) {
                                case 0:
                                    this.f15962b.b(this.f15963c, interfaceC3500o2, C3474b.t(49));
                                    break;
                                default:
                                    this.f15962b.b(this.f15963c, interfaceC3500o2, C3474b.t(49));
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    r5.f45846d = function2;
                }
                return;
            }
            a(drawable, c3507s, 48);
        } else {
            c3507s.Q();
        }
        r5 = c3507s.r();
        if (r5 != null) {
            final int i13 = 1;
            function2 = new Function2(this, icon, i10, i13) { // from class: U.s

                /* renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f15961a;

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ t f15962b;

                /* renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Icon f15963c;

                {
                    this.f15961a = i13;
                    this.f15962b = this;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i132 = this.f15961a;
                    InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj;
                    ((Integer) obj2).getClass();
                    switch (i132) {
                        case 0:
                            this.f15962b.b(this.f15963c, interfaceC3500o2, C3474b.t(49));
                            break;
                        default:
                            this.f15962b.b(this.f15963c, interfaceC3500o2, C3474b.t(49));
                            break;
                    }
                    return Unit.INSTANCE;
                }
            };
            r5.f45846d = function2;
        }
    }
}
