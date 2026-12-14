package n4;

import androidx.compose.runtime.e;
import gh.C3377a;
import h0.P0;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.c;
import kotlin.jvm.internal.Intrinsics;
import m4.f;

/* loaded from: classes3.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final e f52145a;

    static {
        Object m66constructorimpl;
        e eVar;
        try {
            Result.Companion companion = Result.INSTANCE;
            ClassLoader classLoader = f.class.getClassLoader();
            Intrinsics.checkNotNull(classLoader);
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalSavedStateRegistryOwner", null);
            Annotation[] annotations = method.getAnnotations();
            Intrinsics.c(annotations, "getAnnotations(...)");
            int length = annotations.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    Object invoke = method.invoke(null, null);
                    if (invoke instanceof e) {
                        eVar = (e) invoke;
                    }
                } else if (annotations[i10] instanceof c) {
                    break;
                } else {
                    i10++;
                }
            }
            eVar = null;
            m66constructorimpl = Result.m66constructorimpl(eVar);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        e eVar2 = (e) (Result.m72isFailureimpl(m66constructorimpl) ? null : m66constructorimpl);
        if (eVar2 == null) {
            eVar2 = new P0(new C3377a(23));
        }
        f52145a = eVar2;
    }
}
