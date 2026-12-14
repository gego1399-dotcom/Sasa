package S1;

import R1.W;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import com.google.android.material.internal.CheckableImageButton;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public final class b implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final Va.j f14909a;

    public b(Va.j jVar) {
        this.f14909a = jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return this.f14909a.equals(((b) obj).f14909a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f14909a.hashCode();
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z5) {
        Wc.j jVar = (Wc.j) this.f14909a.f16959b;
        AutoCompleteTextView autoCompleteTextView = jVar.f17882h;
        if (autoCompleteTextView == null || autoCompleteTextView.getInputType() != 0) {
            return;
        }
        CheckableImageButton checkableImageButton = jVar.f17915d;
        int i10 = z5 ? 2 : 1;
        WeakHashMap weakHashMap = W.f13115a;
        checkableImageButton.setImportantForAccessibility(i10);
    }
}
