package R1;

import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* renamed from: R1.j0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0764j0 extends WindowInsetsAnimation$Callback {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0752d0 f13173a;

    /* renamed from: b, reason: collision with root package name */
    public List f13174b;

    /* renamed from: c, reason: collision with root package name */
    public ArrayList f13175c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f13176d;

    public C0764j0(AbstractC0752d0 abstractC0752d0) {
        super(abstractC0752d0.f13136a);
        this.f13176d = new HashMap();
        this.f13173a = abstractC0752d0;
    }

    public final m0 a(WindowInsetsAnimation windowInsetsAnimation) {
        m0 m0Var = (m0) this.f13176d.get(windowInsetsAnimation);
        if (m0Var != null) {
            return m0Var;
        }
        m0 m0Var2 = new m0(0, null, 0L);
        m0Var2.f13183a = new C0766k0(windowInsetsAnimation);
        this.f13176d.put(windowInsetsAnimation, m0Var2);
        return m0Var2;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.f13173a.d(a(windowInsetsAnimation));
        this.f13176d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        this.f13173a.e(a(windowInsetsAnimation));
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.f13175c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.f13175c = arrayList2;
            this.f13174b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation c2 = K2.D.c(list.get(size));
            m0 a2 = a(c2);
            a2.f13183a.e(c2.getFraction());
            this.f13175c.add(a2);
        }
        return this.f13173a.f(H0.g(null, windowInsets), this.f13174b).f();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        io.sentry.internal.debugmeta.b g8 = this.f13173a.g(a(windowInsetsAnimation), new io.sentry.internal.debugmeta.b(bounds));
        g8.getClass();
        AbstractC0762i0.e();
        return AbstractC0762i0.a(((I1.b) g8.f49152b).e(), ((I1.b) g8.f49153c).e());
    }
}
