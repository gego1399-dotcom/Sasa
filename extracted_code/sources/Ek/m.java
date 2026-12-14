package Ek;

import Qk.AbstractC0744z;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class m extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final m f4302c = new m(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AbstractC0744z it = (AbstractC0744z) obj;
        Intrinsics.d(it, "it");
        return it.toString();
    }
}
