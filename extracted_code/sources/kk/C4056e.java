package kk;

import Qk.AbstractC0744z;
import Xj.m;
import ak.InterfaceC1206y;
import dk.S;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: kk.e, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4056e extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final C4056e f50735c = new C4056e(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC1206y module = (InterfaceC1206y) obj;
        Intrinsics.d(module, "module");
        S E10 = kotlin.jvm.internal.j.E(AbstractC4055d.f50732b, module.i().i(m.f18469t));
        AbstractC0744z type = E10 != null ? E10.getType() : null;
        if (type == null) {
            return Sk.i.c(Sk.h.UNMAPPED_ANNOTATION_TARGET_TYPE, new String[0]);
        }
        return type;
    }
}
