package androidx.compose.runtime;

import h0.R0;
import h0.U;
import kotlin.jvm.functions.Function0;
import oi.C4529e;

/* loaded from: classes3.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public final U f20867a;

    public e(Function0 function0) {
        this.f20867a = new U(function0);
    }

    public abstract C4529e a(Object obj);

    public R0 b() {
        return this.f20867a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0034, code lost:
    
        if (r0 != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0036, code lost:
    
        r1 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0043, code lost:
    
        if (r0 == null) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final h0.R0 c(oi.C4529e r4, h0.R0 r5) {
        /*
            r3 = this;
            boolean r0 = r5 instanceof h0.J
            r1 = 0
            if (r0 == 0) goto L18
            boolean r0 = r4.f53557b
            if (r0 == 0) goto L46
            r1 = r5
            h0.J r1 = (h0.J) r1
            h0.b0 r5 = r1.f45729a
            java.lang.Object r0 = r4.c()
            h0.H0 r5 = (h0.H0) r5
            r5.setValue(r0)
            goto L46
        L18:
            boolean r0 = r5 instanceof h0.Q0
            if (r0 == 0) goto L38
            boolean r0 = r4.f53556a
            if (r0 != 0) goto L24
            java.lang.Object r0 = r4.f53561f
            if (r0 == 0) goto L46
        L24:
            boolean r0 = r4.f53557b
            if (r0 != 0) goto L46
            java.lang.Object r0 = r4.c()
            h0.Q0 r5 = (h0.Q0) r5
            java.lang.Object r2 = r5.f45762a
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L46
        L36:
            r1 = r5
            goto L46
        L38:
            boolean r0 = r5 instanceof h0.D
            if (r0 == 0) goto L46
            r4.getClass()
            h0.D r5 = (h0.D) r5
            kotlin.jvm.functions.Function1 r0 = r5.f45710a
            if (r0 != 0) goto L46
            goto L36
        L46:
            if (r1 != 0) goto L6b
            boolean r5 = r4.f53557b
            if (r5 == 0) goto L61
            h0.J r5 = new h0.J
            java.lang.Object r0 = r4.f53561f
            java.lang.Object r4 = r4.f53560e
            h0.I0 r4 = (h0.I0) r4
            if (r4 != 0) goto L58
            h0.W r4 = h0.W.f45776f
        L58:
            androidx.compose.runtime.ParcelableSnapshotMutableState r1 = new androidx.compose.runtime.ParcelableSnapshotMutableState
            r1.<init>(r0, r4)
            r5.<init>(r1)
            return r5
        L61:
            h0.Q0 r5 = new h0.Q0
            java.lang.Object r4 = r4.c()
            r5.<init>(r4)
            return r5
        L6b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.e.c(oi.e, h0.R0):h0.R0");
    }
}
