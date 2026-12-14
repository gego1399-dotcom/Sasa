package jk;

import ak.InterfaceC1184c;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import qd.AbstractC4660e;

/* renamed from: jk.f, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3977f extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final C3977f f50235c = new C3977f(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC1184c it = (InterfaceC1184c) obj;
        Intrinsics.d(it, "it");
        int i10 = C3979h.f50237l;
        return Boolean.valueOf(CollectionsKt.D(AbstractC3971M.f50210f, AbstractC4660e.e(it)));
    }
}
