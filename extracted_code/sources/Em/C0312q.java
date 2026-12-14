package Em;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;

/* renamed from: Em.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0312q extends AbstractC0302g {

    /* renamed from: a, reason: collision with root package name */
    public final Executor f4455a;

    public C0312q(Executor executor) {
        this.f4455a = executor;
    }

    @Override // Em.AbstractC0302g
    public final InterfaceC0303h a(Type type, Annotation[] annotationArr) {
        if (e0.h(type) != InterfaceC0301f.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            return new Ae.d(e0.g(0, (ParameterizedType) type), e0.k(annotationArr, Z.class) ? null : this.f4455a);
        }
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }
}
