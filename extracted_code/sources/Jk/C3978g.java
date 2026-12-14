package jk;

import ak.InterfaceC1184c;
import ak.InterfaceC1201t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import qd.AbstractC4660e;

/* renamed from: jk.g, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3978g extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final C3978g f50236c = new C3978g(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z5;
        InterfaceC1184c it = (InterfaceC1184c) obj;
        Intrinsics.d(it, "it");
        if (it instanceof InterfaceC1201t) {
            int i10 = C3979h.f50237l;
            if (CollectionsKt.D(AbstractC3971M.f50210f, AbstractC4660e.e(it))) {
                z5 = true;
                return Boolean.valueOf(z5);
            }
        }
        z5 = false;
        return Boolean.valueOf(z5);
    }
}
