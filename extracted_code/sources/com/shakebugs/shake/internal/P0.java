package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.domain.models.TouchEvent;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class P0 extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final P0 f40184c = new P0(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TouchEvent touchEvent = (TouchEvent) obj;
        return Boolean.valueOf(Intrinsics.areEqual(touchEvent.getProperty(), "FATAL") || Intrinsics.areEqual(touchEvent.getProperty(), "CRASH_SUBMITTED") || Intrinsics.areEqual(touchEvent.getProperty(), "DISMISSED") || Intrinsics.areEqual(touchEvent.getProperty(), "NON_FATAL"));
    }
}
