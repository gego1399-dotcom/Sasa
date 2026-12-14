package am;

import a0.C1053G;
import android.app.Instrumentation;
import android.content.res.AssetManager;
import androidx.test.platform.app.InstrumentationRegistry;
import java.io.FileNotFoundException;
import java.io.InputStream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final Lazy f20157a = LazyKt.lazy(new C1053G(15));

    public final InputStream a(String str) {
        AssetManager assetManager;
        try {
            try {
                try {
                    Object value = this.f20157a.getValue();
                    Intrinsics.c(value, "getValue(...)");
                    InputStream open = ((AssetManager) value).open(str);
                    Intrinsics.checkNotNull(open);
                    return open;
                } catch (NoClassDefFoundError unused) {
                    assetManager = null;
                    if (assetManager != null || (r0 = assetManager.open(str)) == null) {
                        throw new FileNotFoundException("Current AssetManager is null.");
                    }
                    return r0;
                }
            } catch (FileNotFoundException unused2) {
                Instrumentation instrumentation = (Instrumentation) InstrumentationRegistry.f22569a.get();
                if (instrumentation == null) {
                    throw new IllegalStateException("No instrumentation registered! Must run under a registering instrumentation.");
                }
                assetManager = instrumentation.getContext().getAssets();
                if (assetManager != null) {
                }
                throw new FileNotFoundException("Current AssetManager is null.");
            }
        } catch (FileNotFoundException unused3) {
            ClassLoader classLoader = t.class.getClassLoader();
            if (classLoader == null) {
                throw new IllegalStateException("Cannot find class loader");
            }
            InputStream resourceAsStream = classLoader.getResourceAsStream(str);
            if (resourceAsStream == null) {
                throw new j("Missing resource with path: ".concat(str));
            }
            return resourceAsStream;
        }
    }
}
