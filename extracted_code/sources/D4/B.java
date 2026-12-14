package D4;

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* loaded from: classes3.dex */
public abstract class B {

    /* renamed from: a, reason: collision with root package name */
    public static final D f3292a;

    static {
        D iVar;
        try {
            iVar = new E(6, (WebViewProviderFactoryBoundaryInterface) Zl.b.m(WebViewProviderFactoryBoundaryInterface.class, Ol.l.z()));
        } catch (ClassNotFoundException unused) {
            iVar = new i();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
        f3292a = iVar;
    }
}
