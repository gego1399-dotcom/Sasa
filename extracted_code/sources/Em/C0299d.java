package Em;

import A.s0;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import kotlin.Unit;

/* renamed from: Em.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0299d extends AbstractC0309n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4443a;

    public /* synthetic */ C0299d(int i10) {
        this.f4443a = i10;
    }

    @Override // Em.AbstractC0309n
    public InterfaceC0310o a(Type type, Annotation[] annotationArr) {
        switch (this.f4443a) {
            case 0:
                if (Gl.G.class.isAssignableFrom(e0.h(type))) {
                    return C0297b.f4432c;
                }
                return null;
            default:
                return super.a(type, annotationArr);
        }
    }

    @Override // Em.AbstractC0309n
    public final InterfaceC0310o b(Type type, Annotation[] annotationArr, Y y6) {
        switch (this.f4443a) {
            case 0:
                if (type == Gl.L.class) {
                    return e0.k(annotationArr, Hm.w.class) ? C0297b.f4433d : C0297b.f4431b;
                }
                if (type == Void.class) {
                    return C0297b.f4434e;
                }
                if (e0.f4447b && type == Unit.class) {
                    return C0298c.f4438c;
                }
                return null;
            default:
                if (e0.h(type) != Optional.class) {
                    return null;
                }
                return new s0(28, y6.d(e0.g(0, (ParameterizedType) type), annotationArr));
        }
    }
}
