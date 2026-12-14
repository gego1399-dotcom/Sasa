package Em;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;

/* renamed from: Em.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0308m extends AbstractC0302g {
    @Override // Em.AbstractC0302g
    public final InterfaceC0303h a(Type type, Annotation[] annotationArr) {
        if (e0.h(type) != CompletableFuture.class) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
        }
        Type g8 = e0.g(0, (ParameterizedType) type);
        if (e0.h(g8) != V.class) {
            return new C0306k(0, g8);
        }
        if (!(g8 instanceof ParameterizedType)) {
            throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
        }
        return new C0306k(1, e0.g(0, (ParameterizedType) g8));
    }
}
