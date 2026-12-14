package io.sentry.android.replay;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class w extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public static final w f48980c = new w(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        Intrinsics.d((String) obj2, "<anonymous parameter 1>");
        return str;
    }
}
