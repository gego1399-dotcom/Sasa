package Vk;

import Qk.e0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class b extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final b f17097c = new b(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        e0 it = (e0) obj;
        Intrinsics.c(it, "it");
        return Boolean.valueOf(it.x() instanceof Dk.b);
    }
}
