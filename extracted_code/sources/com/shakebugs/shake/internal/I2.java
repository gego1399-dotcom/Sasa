package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.domain.models.Permission;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class I2 extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final I2 f40111c = new I2(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Permission it = (Permission) obj;
        Intrinsics.d(it, "it");
        String e10 = w5.e(it.getName());
        Intrinsics.c(e10, "mapToPrettifiedName(it.name)");
        return e10;
    }
}
