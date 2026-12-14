package Uj;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class X extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f16287c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Y f16288d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ X(Y y6, int i10) {
        super(0);
        this.f16287c = i10;
        this.f16288d = y6;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f16287c) {
            case 0:
                return new W(this.f16288d);
            default:
                Y y6 = this.f16288d;
                Object w6 = y6.w();
                try {
                    Object obj = l0.f16337l;
                    Object q5 = y6.p() ? kotlin.jvm.internal.j.q(y6.f16341i, y6.n()) : null;
                    if (q5 == obj) {
                        q5 = null;
                    }
                    y6.p();
                    AccessibleObject accessibleObject = w6 != null ? (AccessibleObject) w6 : null;
                    if (accessibleObject != null) {
                        accessibleObject.setAccessible(android.support.v4.media.session.a.A(y6));
                    }
                    if (w6 == null) {
                        return null;
                    }
                    if (w6 instanceof Field) {
                        return ((Field) w6).get(q5);
                    }
                    if (!(w6 instanceof Method)) {
                        throw new AssertionError("delegate field/method " + w6 + " neither field nor method");
                    }
                    int length = ((Method) w6).getParameterTypes().length;
                    if (length == 0) {
                        return ((Method) w6).invoke(null, null);
                    }
                    if (length == 1) {
                        Method method = (Method) w6;
                        if (q5 == null) {
                            Class<?> cls = ((Method) w6).getParameterTypes()[0];
                            Intrinsics.c(cls, "fieldOrMethod.parameterTypes[0]");
                            q5 = A0.f(cls);
                        }
                        return method.invoke(null, q5);
                    }
                    if (length == 2) {
                        Method method2 = (Method) w6;
                        Class<?> cls2 = ((Method) w6).getParameterTypes()[1];
                        Intrinsics.c(cls2, "fieldOrMethod.parameterTypes[1]");
                        return method2.invoke(null, q5, A0.f(cls2));
                    }
                    throw new AssertionError("delegate method " + w6 + " should take 0, 1, or 2 parameters");
                } catch (IllegalAccessException e10) {
                    throw new Sj.b("Cannot obtain the delegate of a non-accessible property. Use \"isAccessible = true\" to make the property accessible", e10);
                }
        }
    }
}
