package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import y.C5263f;
import y4.C5320m;

/* loaded from: classes3.dex */
public abstract class v0 {

    /* renamed from: a, reason: collision with root package name */
    public static final A0 f21635a = new A0();

    /* renamed from: b, reason: collision with root package name */
    public static final C0 f21636b;

    static {
        C0 c0 = null;
        try {
            c0 = (C0) C5320m.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f21636b = c0;
    }

    public static final void a(C5263f c5263f, C5263f c5263f2) {
        int i10 = c5263f.f57902c;
        while (true) {
            i10--;
            if (-1 >= i10) {
                return;
            }
            if (!c5263f2.containsKey((String) c5263f.j(i10))) {
                c5263f.h(i10);
            }
        }
    }

    public static final void b(int i10, ArrayList views) {
        Intrinsics.d(views, "views");
        Iterator it = views.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(i10);
        }
    }
}
