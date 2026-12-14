package t2;

import A2.k;
import Rj.InterfaceC0848d;
import androidx.lifecycle.f0;
import androidx.lifecycle.i0;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: t2.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4846d implements i0 {

    /* renamed from: a, reason: collision with root package name */
    public final C4848f[] f55090a;

    public C4846d(C4848f... initializers) {
        Intrinsics.d(initializers, "initializers");
        this.f55090a = initializers;
    }

    @Override // androidx.lifecycle.i0
    public final f0 create(Class cls, AbstractC4845c extras) {
        f0 f0Var;
        C4848f c4848f;
        Function1 function1;
        Intrinsics.d(extras, "extras");
        InterfaceC0848d D10 = k.D(cls);
        C4848f[] c4848fArr = this.f55090a;
        C4848f[] initializers = (C4848f[]) Arrays.copyOf(c4848fArr, c4848fArr.length);
        Intrinsics.d(initializers, "initializers");
        int length = initializers.length;
        int i10 = 0;
        while (true) {
            f0Var = null;
            if (i10 >= length) {
                c4848f = null;
                break;
            }
            c4848f = initializers[i10];
            if (Intrinsics.areEqual(c4848f.f55091a, D10)) {
                break;
            }
            i10++;
        }
        if (c4848f != null && (function1 = c4848f.f55092b) != null) {
            f0Var = (f0) function1.invoke(extras);
        }
        if (f0Var != null) {
            return f0Var;
        }
        throw new IllegalArgumentException(("No initializer set for given class " + D10.u()).toString());
    }
}
