package T0;

import M0.C0582a;
import android.content.Context;
import android.view.PointerIcon;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class L {

    /* renamed from: a, reason: collision with root package name */
    public static final L f15261a = new L();

    public final void a(View view, M0.t tVar) {
        Context context = view.getContext();
        PointerIcon systemIcon = tVar instanceof C0582a ? PointerIcon.getSystemIcon(context, ((C0582a) tVar).f9973b) : PointerIcon.getSystemIcon(context, 1000);
        if (Intrinsics.areEqual(view.getPointerIcon(), systemIcon)) {
            return;
        }
        view.setPointerIcon(systemIcon);
    }
}
