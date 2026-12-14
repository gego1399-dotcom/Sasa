package F4;

import androidx.window.extensions.WindowExtensionsProvider;
import kotlin.jvm.internal.w;

/* loaded from: classes.dex */
public abstract class e {
    static {
        w.f50902a.b(e.class).v();
    }

    public static int a() {
        try {
            return WindowExtensionsProvider.getWindowExtensions().getVendorApiLevel();
        } catch (NoClassDefFoundError | UnsupportedOperationException unused) {
            return 0;
        }
    }
}
