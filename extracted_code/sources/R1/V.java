package R1;

import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.talabat.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public final class V {

    /* renamed from: d, reason: collision with root package name */
    public static final ArrayList f13111d = new ArrayList();

    /* renamed from: a, reason: collision with root package name */
    public WeakHashMap f13112a;

    /* renamed from: b, reason: collision with root package name */
    public SparseArray f13113b;

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f13114c;

    public static V a(View view) {
        V v10 = (V) view.getTag(R.id.tag_unhandled_key_event_manager);
        if (v10 != null) {
            return v10;
        }
        V v11 = new V();
        v11.f13112a = null;
        v11.f13113b = null;
        v11.f13114c = null;
        view.setTag(R.id.tag_unhandled_key_event_manager, v11);
        return v11;
    }

    public final boolean b(View view, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            WeakHashMap weakHashMap = this.f13112a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList arrayList = f13111d;
            if (!arrayList.isEmpty()) {
                synchronized (arrayList) {
                    try {
                        if (this.f13112a == null) {
                            this.f13112a = new WeakHashMap();
                        }
                        for (int size = arrayList.size() - 1; size >= 0; size--) {
                            ArrayList arrayList2 = f13111d;
                            View view2 = (View) ((WeakReference) arrayList2.get(size)).get();
                            if (view2 == null) {
                                arrayList2.remove(size);
                            } else {
                                this.f13112a.put(view2, Boolean.TRUE);
                                for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                    this.f13112a.put((View) parent, Boolean.TRUE);
                                }
                            }
                        }
                    } finally {
                    }
                }
            }
        }
        View c2 = c(view);
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (c2 != null && !KeyEvent.isModifierKey(keyCode)) {
                if (this.f13113b == null) {
                    this.f13113b = new SparseArray();
                }
                this.f13113b.put(keyCode, new WeakReference(c2));
            }
        }
        return c2 != null;
    }

    public final View c(View view) {
        int size;
        WeakHashMap weakHashMap = this.f13112a;
        if (weakHashMap == null || !weakHashMap.containsKey(view)) {
            return null;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View c2 = c(viewGroup.getChildAt(childCount));
                if (c2 != null) {
                    return c2;
                }
            }
        }
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_unhandled_key_listeners);
        if (arrayList == null || arrayList.size() - 1 < 0) {
            return null;
        }
        arrayList.get(size).getClass();
        throw new ClassCastException();
    }
}
