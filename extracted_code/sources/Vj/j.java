package Vj;

import java.lang.reflect.Field;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class j extends k {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f17075e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(Field field, boolean z5, int i10) {
        super(field, z5);
        this.f17075e = i10;
    }

    @Override // Vj.t
    public void c(Object[] args) {
        switch (this.f17075e) {
            case 1:
                Intrinsics.d(args, "args");
                jc.g.i(this, args);
                d(ArraysKt.I(args));
                break;
            default:
                super.c(args);
                break;
        }
    }
}
