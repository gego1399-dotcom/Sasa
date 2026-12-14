package I4;

import androidx.window.extensions.layout.WindowLayoutComponent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class f extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public static final f f7489c = new f(0);

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        WindowLayoutComponent a2;
        try {
            ClassLoader loader = h.class.getClassLoader();
            e eVar = loader != null ? new e(loader, new E4.b(loader)) : null;
            if (eVar == null || (a2 = eVar.a()) == null) {
                return null;
            }
            Intrinsics.c(loader, "loader");
            E4.b bVar = new E4.b(loader);
            int a10 = F4.e.a();
            return a10 >= 2 ? new K4.d(a2) : a10 == 1 ? new K4.c(a2, bVar) : new K4.a();
        } catch (Throwable unused) {
            g gVar = g.f7490a;
            return null;
        }
    }
}
