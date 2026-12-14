package Vj;

import java.lang.reflect.Field;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class n extends o {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f17077g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(Field field, boolean z5, boolean z6, int i10) {
        super(field, z5, z6);
        this.f17077g = i10;
    }

    @Override // Vj.o, Vj.t
    public void c(Object[] args) {
        switch (this.f17077g) {
            case 1:
                Intrinsics.d(args, "args");
                super.c(args);
                d(ArraysKt.I(args));
                break;
            default:
                super.c(args);
                break;
        }
    }
}
