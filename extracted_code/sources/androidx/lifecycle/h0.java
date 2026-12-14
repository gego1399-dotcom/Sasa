package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.Intrinsics;
import t2.AbstractC4845c;

/* loaded from: classes.dex */
public final class h0 extends j0 {

    /* renamed from: c, reason: collision with root package name */
    public static h0 f21729c;

    /* renamed from: d, reason: collision with root package name */
    public static final io.sentry.hints.j f21730d = new io.sentry.hints.j(9);

    /* renamed from: b, reason: collision with root package name */
    public final Application f21731b;

    public h0(Application application) {
        this.f21731b = application;
    }

    public final f0 a(Class cls, Application application) {
        if (!AbstractC1327a.class.isAssignableFrom(cls)) {
            return super.create(cls);
        }
        try {
            f0 f0Var = (f0) cls.getConstructor(Application.class).newInstance(application);
            Intrinsics.checkNotNull(f0Var);
            return f0Var;
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(Rh.C.o("Cannot create an instance of ", cls), e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException(Rh.C.o("Cannot create an instance of ", cls), e11);
        } catch (NoSuchMethodException e12) {
            throw new RuntimeException(Rh.C.o("Cannot create an instance of ", cls), e12);
        } catch (InvocationTargetException e13) {
            throw new RuntimeException(Rh.C.o("Cannot create an instance of ", cls), e13);
        }
    }

    @Override // androidx.lifecycle.j0, androidx.lifecycle.i0
    public final f0 create(Class cls, AbstractC4845c extras) {
        Intrinsics.d(extras, "extras");
        if (this.f21731b != null) {
            return create(cls);
        }
        Application application = (Application) extras.a(f21730d);
        if (application != null) {
            return a(cls, application);
        }
        if (AbstractC1327a.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
        }
        return q1.j.e(cls);
    }

    @Override // androidx.lifecycle.j0, androidx.lifecycle.i0
    public final f0 create(Class modelClass) {
        Intrinsics.d(modelClass, "modelClass");
        Application application = this.f21731b;
        if (application != null) {
            return a(modelClass, application);
        }
        throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
    }
}
