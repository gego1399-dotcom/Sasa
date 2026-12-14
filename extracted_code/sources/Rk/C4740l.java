package rk;

import Qk.e0;
import ak.InterfaceC1188g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import zk.C5432c;
import zk.C5435f;

/* renamed from: rk.l, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4740l extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final C4740l f54669c = new C4740l(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC1188g j10 = ((e0) obj).x().j();
        if (j10 == null) {
            return Boolean.FALSE;
        }
        C5435f name = j10.getName();
        C5432c c5432c = Zj.d.f19341f;
        return Boolean.valueOf(Intrinsics.areEqual(name, c5432c.f()) && Intrinsics.areEqual(Gk.e.c(j10), c5432c));
    }
}
