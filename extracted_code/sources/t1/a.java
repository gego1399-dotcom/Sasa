package T1;

import android.view.inputmethod.EditorInfo;
import androidx.core.widget.NestedScrollView;

/* loaded from: classes3.dex */
public abstract class a {
    public static void a(NestedScrollView nestedScrollView, float f6) {
        try {
            nestedScrollView.setFrameContentVelocity(f6);
        } catch (LinkageError unused) {
        }
    }

    public static void b(EditorInfo editorInfo, boolean z5) {
        editorInfo.setStylusHandwritingEnabled(z5);
    }
}
