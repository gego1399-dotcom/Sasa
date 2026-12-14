package Vj;

import java.lang.reflect.Method;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class s extends o {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f17082g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s(int i10, int i11, Method method, boolean z5) {
        super(method, z5, i10);
        this.f17082g = i11;
    }

    @Override // Vj.o, Vj.e
    public final Object call(Object[] args) {
        switch (this.f17082g) {
            case 0:
                Intrinsics.d(args, "args");
                jc.g.i(this, args);
                return e(args.length <= 1 ? new Object[0] : ArraysKt.A(1, args.length, args), args[0]);
            case 1:
                Intrinsics.d(args, "args");
                jc.g.i(this, args);
                d(ArraysKt.I(args));
                return e(args.length <= 1 ? new Object[0] : ArraysKt.A(1, args.length, args), null);
            default:
                Intrinsics.d(args, "args");
                jc.g.i(this, args);
                return e(args, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(Method method) {
        super(method, false, 6);
        this.f17082g = 0;
        Intrinsics.d(method, "method");
    }
}
