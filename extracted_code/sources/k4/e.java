package K4;

import I4.k;
import I4.l;
import I4.p;
import R1.H0;
import R1.n0;
import R1.p0;
import R1.q0;
import R1.r0;
import R1.s0;
import R1.t0;
import R1.u0;
import Rj.J;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Point;
import android.graphics.Rect;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class e {
    public static I4.c a(l lVar, FoldingFeature foldingFeature) {
        I4.b bVar;
        I4.b bVar2;
        int type = foldingFeature.getType();
        if (type == 1) {
            bVar = I4.b.f7477g;
        } else {
            if (type != 2) {
                return null;
            }
            bVar = I4.b.f7478h;
        }
        int state = foldingFeature.getState();
        if (state == 1) {
            bVar2 = I4.b.f7475e;
        } else {
            if (state != 2) {
                return null;
            }
            bVar2 = I4.b.f7476f;
        }
        Rect bounds = foldingFeature.getBounds();
        Intrinsics.c(bounds, "oemFeature.bounds");
        int i10 = bounds.left;
        int i11 = bounds.top;
        int i12 = bounds.right;
        int i13 = bounds.bottom;
        if (i10 > i12) {
            throw new IllegalArgumentException(j0.f.g(i10, "Left must be less than or equal to right, left: ", i12, ", right: ").toString());
        }
        if (i11 > i13) {
            throw new IllegalArgumentException(j0.f.g(i11, "top must be less than or equal to bottom, top: ", i13, ", bottom: ").toString());
        }
        F4.b bVar3 = lVar.f7500a;
        bVar3.getClass();
        Rect rect = new Rect(bVar3.f4942a, bVar3.f4943b, bVar3.f4944c, bVar3.f4945d);
        int i14 = i13 - i11;
        if (i14 == 0 && i12 - i10 == 0) {
            return null;
        }
        int i15 = i12 - i10;
        if (i15 != rect.width() && i14 != rect.height()) {
            return null;
        }
        if (i15 < rect.width() && i14 < rect.height()) {
            return null;
        }
        if (i15 == rect.width() && i14 == rect.height()) {
            return null;
        }
        Rect bounds2 = foldingFeature.getBounds();
        Intrinsics.c(bounds2, "oemFeature.bounds");
        return new I4.c(new F4.b(bounds2), bVar, bVar2);
    }

    public static k b(l lVar, WindowLayoutInfo info) {
        I4.c cVar;
        Intrinsics.d(info, "info");
        List<FoldingFeature> displayFeatures = info.getDisplayFeatures();
        Intrinsics.c(displayFeatures, "info.displayFeatures");
        ArrayList arrayList = new ArrayList();
        for (FoldingFeature feature : displayFeatures) {
            if (feature instanceof FoldingFeature) {
                Intrinsics.c(feature, "feature");
                cVar = a(lVar, feature);
            } else {
                cVar = null;
            }
            if (cVar != null) {
                arrayList.add(cVar);
            }
        }
        return new k(arrayList);
    }

    public static k c(Context context, WindowLayoutInfo info) {
        l lVar;
        Intrinsics.d(info, "info");
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 30) {
            if (i10 < 29 || !(context instanceof Activity)) {
                throw new UnsupportedOperationException("Display Features are only supported after Q. Display features for non-Activity contexts are not expected to be reported on devices running Q.");
            }
            int i11 = p.f7506b;
            return b(p.a((Activity) context), info);
        }
        int i12 = p.f7506b;
        if (i10 >= 30) {
            lVar = M4.a.c(context);
        } else {
            ContextWrapper R5 = J.R(context);
            if (R5 instanceof Activity) {
                lVar = p.a((Activity) context);
            } else {
                if (!(R5 instanceof InputMethodService)) {
                    throw new IllegalArgumentException(context + " is not a UiContext");
                }
                Object systemService = context.getSystemService("window");
                Intrinsics.b(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
                Intrinsics.c(defaultDisplay, "wm.defaultDisplay");
                Point point = new Point();
                Zl.b.z(defaultDisplay, point);
                Rect rect = new Rect(0, 0, point.x, point.y);
                H0 b7 = (i10 >= 36 ? new u0() : i10 >= 35 ? new t0() : i10 >= 34 ? new s0() : i10 >= 31 ? new r0() : i10 >= 30 ? new q0() : i10 >= 29 ? new p0() : new n0()).b();
                Intrinsics.c(b7, "Builder().build()");
                lVar = new l(new F4.b(rect), b7);
            }
        }
        return b(lVar, info);
    }
}
