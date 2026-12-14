package Uj;

import java.lang.ref.SoftReference;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class t0 extends v0 implements Function0 {

    /* renamed from: b, reason: collision with root package name */
    public final Function0 f16381b;

    /* renamed from: c, reason: collision with root package name */
    public volatile SoftReference f16382c;

    public t0(Object obj, Function0 function0) {
        if (function0 == null) {
            throw new IllegalArgumentException("Argument for @NotNull parameter 'initializer' of kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal.<init> must not be null");
        }
        this.f16382c = null;
        this.f16381b = function0;
        if (obj != null) {
            this.f16382c = new SoftReference(obj);
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object obj;
        Object obj2 = v0.f16390a;
        SoftReference softReference = this.f16382c;
        if (softReference != null && (obj = softReference.get()) != null) {
            if (obj == obj2) {
                return null;
            }
            return obj;
        }
        Object invoke = this.f16381b.invoke();
        if (invoke != null) {
            obj2 = invoke;
        }
        this.f16382c = new SoftReference(obj2);
        return invoke;
    }
}
