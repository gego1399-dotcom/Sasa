package Em;

import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

/* loaded from: classes4.dex */
public final class P extends C0298c {
    public P() {
        super(3);
    }

    @Override // Em.C0298c
    public final String c(int i10, Method method) {
        Parameter parameter = method.getParameters()[i10];
        if (!parameter.isNamePresent()) {
            return super.c(i10, method);
        }
        return "parameter '" + parameter.getName() + '\'';
    }

    @Override // Em.C0298c
    public final Object d(Class cls, Object obj, Method method, Object[] objArr) {
        return Hf.c.J(cls, obj, method, objArr);
    }

    @Override // Em.C0298c
    public final boolean e(Method method) {
        return method.isDefault();
    }
}
