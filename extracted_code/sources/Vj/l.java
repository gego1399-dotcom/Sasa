package Vj;

import java.lang.reflect.Field;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class l extends o implements d {

    /* renamed from: g, reason: collision with root package name */
    public final Object f17076g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Field field, boolean z5, Object obj) {
        super(field, z5, false);
        Intrinsics.d(field, "field");
        this.f17076g = obj;
    }

    @Override // Vj.o, Vj.e
    public final Object call(Object[] args) {
        Intrinsics.d(args, "args");
        c(args);
        ((Field) this.f17083a).set(this.f17076g, ArraysKt.H(args));
        return Unit.INSTANCE;
    }
}
