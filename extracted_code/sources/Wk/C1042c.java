package Wk;

import Qk.C0730k;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Wk.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1042c extends AbstractC1040a {

    /* renamed from: a, reason: collision with root package name */
    public Object[] f18047a;

    /* renamed from: b, reason: collision with root package name */
    public int f18048b;

    @Override // Wk.AbstractC1040a
    public final int f() {
        return this.f18048b;
    }

    @Override // Wk.AbstractC1040a
    public final Object get(int i10) {
        return ArraysKt.N(i10, this.f18047a);
    }

    @Override // Wk.AbstractC1040a, java.lang.Iterable
    public final Iterator iterator() {
        return new C1041b(this);
    }

    @Override // Wk.AbstractC1040a
    public final void n(int i10, C0730k c0730k) {
        Object[] objArr = this.f18047a;
        if (objArr.length <= i10) {
            Object[] copyOf = Arrays.copyOf(objArr, objArr.length * 2);
            Intrinsics.c(copyOf, "copyOf(this, newSize)");
            this.f18047a = copyOf;
        }
        Object[] objArr2 = this.f18047a;
        if (objArr2[i10] == null) {
            this.f18048b++;
        }
        objArr2[i10] = c0730k;
    }
}
