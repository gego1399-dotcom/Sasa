package e;

import android.view.Window;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public class s extends r {
    @Override // e.r
    public void a(Window window) {
        Intrinsics.d(window, "window");
        window.getAttributes().layoutInDisplayCutoutMode = 1;
    }
}
