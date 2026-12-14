package sk;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: sk.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4806b extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public static final C4806b f54911c = new C4806b(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C4805a loadConstantFromProperty = (C4805a) obj;
        p it = (p) obj2;
        Intrinsics.d(loadConstantFromProperty, "$this$loadConstantFromProperty");
        Intrinsics.d(it, "it");
        return loadConstantFromProperty.f54910c.get(it);
    }
}
