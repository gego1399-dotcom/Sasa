package androidx.compose.ui.platform;

import A.C0038g;
import A.P;
import I0.b;
import Mk.p;
import T0.AbstractC0931u0;
import T0.C0892a0;
import T0.C0913l;
import T0.C0919o;
import T0.C0935w0;
import T0.C0937x0;
import T0.E0;
import T0.L0;
import T0.O;
import T0.Q;
import T0.S;
import Y0.c;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.d;
import androidx.compose.runtime.e;
import com.talabat.R;
import h0.C;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;
import h0.P0;
import h0.W;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import m4.f;
import oi.C4529e;
import p0.h;
import q0.AbstractC4625h;
import q0.C4624g;
import q0.InterfaceC4623f;
import r2.AbstractC4691e;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\" \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003¨\u0006\t²\u0006\u000e\u0010\b\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/runtime/e;", "Lm4/f;", "getLocalSavedStateRegistryOwner", "()Landroidx/compose/runtime/e;", "getLocalSavedStateRegistryOwner$annotations", "()V", "LocalSavedStateRegistryOwner", "Landroid/content/res/Configuration;", "configuration", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AndroidCompositionLocals_androidKt {

    /* renamed from: a, reason: collision with root package name */
    public static final C f21098a = new C(O.f15275d);

    /* renamed from: b, reason: collision with root package name */
    public static final P0 f21099b = new P0(O.f15276e);

    /* renamed from: c, reason: collision with root package name */
    public static final C f21100c = new C(C0919o.f15428k);

    /* renamed from: d, reason: collision with root package name */
    public static final P0 f21101d = new P0(O.f15277f);

    /* renamed from: e, reason: collision with root package name */
    public static final P0 f21102e = new P0(O.f15278g);

    /* renamed from: f, reason: collision with root package name */
    public static final P0 f21103f = new P0(O.f15279h);

    public static final void a(AndroidComposeView androidComposeView, Function2 function2, InterfaceC3500o interfaceC3500o, int i10) {
        InterfaceC3475b0 interfaceC3475b0;
        LinkedHashMap linkedHashMap;
        boolean z5;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-520299287);
        int i11 = (c3507s.h(androidComposeView) ? 4 : 2) | i10 | (c3507s.h(function2) ? 32 : 16);
        if (c3507s.N(i11 & 1, (i11 & 19) != 18)) {
            Context context = androidComposeView.getContext();
            Object K5 = c3507s.K();
            W w6 = C3498n.f45850a;
            if (K5 == w6) {
                K5 = d.j(new Configuration(context.getResources().getConfiguration()));
                c3507s.g0(K5);
            }
            InterfaceC3475b0 interfaceC3475b02 = (InterfaceC3475b0) K5;
            Object K9 = c3507s.K();
            if (K9 == w6) {
                K9 = new P(17, interfaceC3475b02);
                c3507s.g0(K9);
            }
            androidComposeView.setConfigurationChangeObserver((Function1) K9);
            Object K10 = c3507s.K();
            if (K10 == w6) {
                K10 = new C0892a0(context);
                c3507s.g0(K10);
            }
            C0892a0 c0892a0 = (C0892a0) K10;
            C0913l viewTreeOwners = androidComposeView.getViewTreeOwners();
            if (viewTreeOwners == null) {
                throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
            }
            f fVar = viewTreeOwners.f15398b;
            Object K11 = c3507s.K();
            if (K11 == w6) {
                Object parent = androidComposeView.getParent();
                Intrinsics.b(parent, "null cannot be cast to non-null type android.view.View");
                View view = (View) parent;
                Object tag = view.getTag(R.id.compose_view_saveable_id_tag);
                String str = tag instanceof String ? (String) tag : null;
                if (str == null) {
                    str = String.valueOf(view.getId());
                }
                String str2 = InterfaceC4623f.class.getSimpleName() + ':' + str;
                m4.d savedStateRegistry = fVar.getSavedStateRegistry();
                Bundle a2 = savedStateRegistry.a(str2);
                if (a2 != null) {
                    linkedHashMap = new LinkedHashMap();
                    for (String str3 : a2.keySet()) {
                        ArrayList parcelableArrayList = a2.getParcelableArrayList(str3);
                        Intrinsics.b(parcelableArrayList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>");
                        linkedHashMap.put(str3, parcelableArrayList);
                        interfaceC3475b02 = interfaceC3475b02;
                    }
                } else {
                    linkedHashMap = null;
                }
                interfaceC3475b0 = interfaceC3475b02;
                C0919o c0919o = C0919o.f15429l;
                P0 p02 = AbstractC4625h.f54237a;
                C4624g c4624g = new C4624g(linkedHashMap, c0919o);
                try {
                    savedStateRegistry.c(str2, new C0937x0(0, c4624g));
                    z5 = true;
                } catch (IllegalArgumentException unused) {
                    z5 = false;
                }
                C0935w0 c0935w0 = new C0935w0(c4624g, new p(z5, savedStateRegistry, str2));
                c3507s.g0(c0935w0);
                K11 = c0935w0;
            } else {
                interfaceC3475b0 = interfaceC3475b02;
            }
            C0935w0 c0935w02 = (C0935w0) K11;
            Unit unit = Unit.INSTANCE;
            boolean h6 = c3507s.h(c0935w02);
            Object K12 = c3507s.K();
            if (h6 || K12 == w6) {
                K12 = new P(18, c0935w02);
                c3507s.g0(K12);
            }
            C3474b.d(unit, (Function1) K12, c3507s);
            Object K13 = c3507s.K();
            if (K13 == w6) {
                K13 = E0.a(context) ? new b(androidComposeView.getView(), 1) : new L0();
                c3507s.g0(K13);
            }
            I0.a aVar = (I0.a) K13;
            Configuration configuration = (Configuration) interfaceC3475b0.getValue();
            Object K14 = c3507s.K();
            if (K14 == w6) {
                K14 = new c();
                c3507s.g0(K14);
            }
            c cVar = (c) K14;
            Object K15 = c3507s.K();
            Object obj = K15;
            if (K15 == w6) {
                Configuration configuration2 = new Configuration();
                if (configuration != null) {
                    configuration2.setTo(configuration);
                }
                c3507s.g0(configuration2);
                obj = configuration2;
            }
            Configuration configuration3 = (Configuration) obj;
            Object K16 = c3507s.K();
            if (K16 == w6) {
                K16 = new Q(configuration3, cVar);
                c3507s.g0(K16);
            }
            Q q5 = (Q) K16;
            boolean h10 = c3507s.h(context);
            Object K17 = c3507s.K();
            if (h10 || K17 == w6) {
                K17 = new C0038g(6, context, q5);
                c3507s.g0(K17);
            }
            C3474b.d(cVar, (Function1) K17, c3507s);
            Object K18 = c3507s.K();
            if (K18 == w6) {
                K18 = new Y0.d();
                c3507s.g0(K18);
            }
            Y0.d dVar = (Y0.d) K18;
            Object K19 = c3507s.K();
            if (K19 == w6) {
                K19 = new S(dVar);
                c3507s.g0(K19);
            }
            S s6 = (S) K19;
            boolean h11 = c3507s.h(context);
            Object K20 = c3507s.K();
            if (h11 || K20 == w6) {
                K20 = new C0038g(7, context, s6);
                c3507s.g0(K20);
            }
            C3474b.d(dVar, (Function1) K20, c3507s);
            C c2 = AbstractC0931u0.f15480v;
            C3474b.b(new C4529e[]{f21098a.a((Configuration) interfaceC3475b0.getValue()), f21099b.a(context), AbstractC4691e.f54517a.a(viewTreeOwners.f15397a), n4.a.f52145a.a(fVar), AbstractC4625h.f54237a.a(c0935w02), f21103f.a(androidComposeView.getView()), f21101d.a(cVar), f21102e.a(dVar), c2.a(Boolean.valueOf(((Boolean) c3507s.j(c2)).booleanValue() | androidComposeView.getScrollCaptureInProgress$ui_release())), AbstractC0931u0.f15473l.a(aVar)}, h.d(1059770793, new T0.P(androidComposeView, c0892a0, function2, 0), c3507s), c3507s, 56);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Ck.b(androidComposeView, function2, i10, 3);
        }
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }

    public static final e getLocalSavedStateRegistryOwner() {
        return n4.a.f52145a;
    }
}
