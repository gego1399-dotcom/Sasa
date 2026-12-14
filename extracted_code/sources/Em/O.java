package Em;

import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class O extends C0298c {
    @Override // Em.C0298c
    public final Object d(Class cls, Object obj, Method method, Object[] objArr) {
        return Hf.c.J(cls, obj, method, objArr);
    }

    @Override // Em.C0298c
    public final boolean e(Method method) {
        return method.isDefault();
    }
}
