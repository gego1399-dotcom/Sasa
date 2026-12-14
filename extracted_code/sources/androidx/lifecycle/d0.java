package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.C4073c;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class d0 {

    /* renamed from: a, reason: collision with root package name */
    public static final List f21715a = CollectionsKt.listOf(Application.class, V.class);

    /* renamed from: b, reason: collision with root package name */
    public static final List f21716b = kotlin.collections.o.h(V.class);

    public static final Constructor a(Class modelClass, List signature) {
        Intrinsics.d(modelClass, "modelClass");
        Intrinsics.d(signature, "signature");
        C4073c g8 = kotlin.jvm.internal.A.g(modelClass.getConstructors());
        while (g8.hasNext()) {
            Constructor constructor = (Constructor) g8.next();
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            Intrinsics.c(parameterTypes, "getParameterTypes(...)");
            List k02 = ArraysKt.k0(parameterTypes);
            if (Intrinsics.areEqual(signature, k02)) {
                return constructor;
            }
            if (signature.size() == k02.size() && k02.containsAll(signature)) {
                throw new UnsupportedOperationException("Class " + modelClass.getSimpleName() + " must have parameters in the proper order: " + signature);
            }
        }
        return null;
    }

    public static final f0 b(Class modelClass, Constructor constructor, Object... objArr) {
        Intrinsics.d(modelClass, "modelClass");
        try {
            return (f0) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(Rh.C.o("Failed to access ", modelClass), e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException("A " + modelClass + " cannot be instantiated.", e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException(Rh.C.o("An exception happened in constructor of ", modelClass), e12.getCause());
        }
    }
}
