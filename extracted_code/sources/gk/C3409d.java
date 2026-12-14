package gk;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: gk.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3409d extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final C3409d f45494c = new C3409d(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ParameterizedType it = (ParameterizedType) obj;
        Intrinsics.d(it, "it");
        Type[] actualTypeArguments = it.getActualTypeArguments();
        Intrinsics.c(actualTypeArguments, "it.actualTypeArguments");
        return ArraysKt.p(actualTypeArguments);
    }
}
