package I4;

import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.layout.WindowLayoutComponent;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final ClassLoader f7486a;

    /* renamed from: b, reason: collision with root package name */
    public final E4.b f7487b;

    /* renamed from: c, reason: collision with root package name */
    public final E4.b f7488c;

    public e(ClassLoader classLoader, E4.b bVar) {
        this.f7486a = classLoader;
        this.f7487b = bVar;
        this.f7488c = new E4.b(classLoader);
    }

    public final WindowLayoutComponent a() {
        E4.b bVar = this.f7488c;
        bVar.getClass();
        boolean z5 = false;
        try {
            new E4.a(bVar, 0).invoke();
            if (Vb.c.W("WindowExtensionsProvider#getWindowExtensions is not valid", new E4.a(bVar, 1)) && Vb.c.W("WindowExtensions#getWindowLayoutComponent is not valid", new d(this, 3)) && Vb.c.W("FoldingFeature class is not valid", new d(this, 0))) {
                int a2 = F4.e.a();
                if (a2 == 1) {
                    z5 = b();
                } else if (2 <= a2 && a2 <= Integer.MAX_VALUE && b()) {
                    if (Vb.c.W("WindowLayoutComponent#addWindowLayoutInfoListener(" + Context.class.getName() + ", androidx.window.extensions.core.util.function.Consumer) is not valid", new d(this, 2))) {
                        z5 = true;
                    }
                }
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        if (!z5) {
            return null;
        }
        try {
            return WindowExtensionsProvider.getWindowExtensions().getWindowLayoutComponent();
        } catch (UnsupportedOperationException unused2) {
            return null;
        }
    }

    public final boolean b() {
        return Vb.c.W("WindowLayoutComponent#addWindowLayoutInfoListener(" + Activity.class.getName() + ", java.util.function.Consumer) is not valid", new d(this, 1));
    }
}
