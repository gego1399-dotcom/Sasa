package androidx.room;

import b2.k0;
import gl.l0;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.room.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1415u {

    /* renamed from: a, reason: collision with root package name */
    public final l0 f22514a;

    public C1415u() {
        this.f22514a = gl.a0.c(b2.l0.f22770b);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(androidx.room.V r5, Cj.c r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof androidx.room.C1414t
            if (r0 == 0) goto L13
            r0 = r6
            androidx.room.t r0 = (androidx.room.C1414t) r0
            int r1 = r0.f22513l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f22513l = r1
            goto L18
        L13:
            androidx.room.t r0 = new androidx.room.t
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f22511j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f22513l
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2d:
            kotlin.ResultKt.a(r6)
            goto L3f
        L31:
            kotlin.ResultKt.a(r6)
            r0.f22513l = r3
            gl.l0 r6 = r4.f22514a
            java.lang.Object r5 = r6.collect(r5, r0)
            if (r5 != r1) goto L3f
            return r1
        L3f:
            kotlin.g r5 = new kotlin.g
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.C1415u.a(androidx.room.V, Cj.c):java.lang.Object");
    }

    public k0 b() {
        return (k0) this.f22514a.getValue();
    }

    public void c(Set tableIds) {
        l0 l0Var;
        Object value;
        int[] iArr;
        Intrinsics.d(tableIds, "tableIds");
        if (tableIds.isEmpty()) {
            return;
        }
        do {
            l0Var = this.f22514a;
            value = l0Var.getValue();
            int[] iArr2 = (int[]) value;
            int length = iArr2.length;
            iArr = new int[length];
            for (int i10 = 0; i10 < length; i10++) {
                iArr[i10] = tableIds.contains(Integer.valueOf(i10)) ? iArr2[i10] + 1 : iArr2[i10];
            }
        } while (!l0Var.h(value, iArr));
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0025, code lost:
    
        if (r6.f22762a > r2.f22762a) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void d(b2.k0 r6) {
        /*
            r5 = this;
            java.lang.String r0 = "newState"
            kotlin.jvm.internal.Intrinsics.d(r6, r0)
        L5:
            gl.l0 r0 = r5.f22514a
            java.lang.Object r1 = r0.getValue()
            r2 = r1
            b2.k0 r2 = (b2.k0) r2
            boolean r3 = r2 instanceof b2.b0
            if (r3 == 0) goto L14
            r3 = 1
            goto L1a
        L14:
            b2.l0 r3 = b2.l0.f22770b
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
        L1a:
            if (r3 == 0) goto L1d
            goto L27
        L1d:
            boolean r3 = r2 instanceof b2.C1441d
            if (r3 == 0) goto L29
            int r3 = r6.f22762a
            int r4 = r2.f22762a
            if (r3 <= r4) goto L2d
        L27:
            r2 = r6
            goto L2d
        L29:
            boolean r3 = r2 instanceof b2.O
            if (r3 == 0) goto L34
        L2d:
            boolean r0 = r0.h(r1, r2)
            if (r0 == 0) goto L5
            return
        L34:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.C1415u.d(b2.k0):void");
    }

    public C1415u(int i10) {
        this.f22514a = gl.a0.c(new int[i10]);
    }
}
