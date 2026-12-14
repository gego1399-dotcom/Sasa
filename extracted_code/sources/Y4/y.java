package y4;

import android.view.ViewGroup;
import com.talabat.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import y.C5263f;

/* loaded from: classes3.dex */
public abstract class y {

    /* renamed from: a, reason: collision with root package name */
    public static final C5308a f58350a;

    /* renamed from: b, reason: collision with root package name */
    public static final ThreadLocal f58351b;

    /* renamed from: c, reason: collision with root package name */
    public static final ArrayList f58352c;

    static {
        C5308a c5308a = new C5308a();
        c5308a.f58241F = false;
        c5308a.O(new C5315h(2));
        c5308a.O(new C5313f());
        c5308a.O(new C5315h(1));
        f58350a = c5308a;
        f58351b = new ThreadLocal();
        f58352c = new ArrayList();
    }

    public static void a(ViewGroup viewGroup, u uVar) {
        ArrayList arrayList = f58352c;
        if (arrayList.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return;
        }
        arrayList.add(viewGroup);
        if (uVar == null) {
            uVar = f58350a;
        }
        u clone = uVar.clone();
        c(viewGroup, clone);
        viewGroup.setTag(R.id.transition_current_scene, null);
        x xVar = new x();
        xVar.f58348a = clone;
        xVar.f58349b = viewGroup;
        viewGroup.addOnAttachStateChangeListener(xVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(xVar);
    }

    public static C5263f b() {
        C5263f c5263f;
        ThreadLocal threadLocal = f58351b;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (c5263f = (C5263f) weakReference.get()) != null) {
            return c5263f;
        }
        C5263f c5263f2 = new C5263f(0);
        threadLocal.set(new WeakReference(c5263f2));
        return c5263f2;
    }

    public static void c(ViewGroup viewGroup, u uVar) {
        ArrayList arrayList = (ArrayList) b().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((u) it.next()).y(viewGroup);
            }
        }
        if (uVar != null) {
            uVar.h(viewGroup, true);
        }
        if (viewGroup.getTag(R.id.transition_current_scene) != null) {
            throw new ClassCastException();
        }
    }
}
