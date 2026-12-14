package sk;

import Rh.C;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class q extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final q f54938c = new q(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String it = (String) obj;
        Intrinsics.d(it, "it");
        return it.length() > 1 ? C.i(';', "L", it) : it;
    }
}
