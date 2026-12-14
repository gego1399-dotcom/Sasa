package Vj;

import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class y implements e {

    /* renamed from: a, reason: collision with root package name */
    public static final y f17094a = new y();

    @Override // Vj.e
    public final List a() {
        return CollectionsKt.emptyList();
    }

    @Override // Vj.e
    public final /* bridge */ /* synthetic */ Member b() {
        return null;
    }

    @Override // Vj.e
    public final Object call(Object[] args) {
        Intrinsics.d(args, "args");
        throw new UnsupportedOperationException("call/callBy are not supported for this declaration.");
    }

    @Override // Vj.e
    public final Type getReturnType() {
        Class TYPE = Void.TYPE;
        Intrinsics.c(TYPE, "TYPE");
        return TYPE;
    }
}
