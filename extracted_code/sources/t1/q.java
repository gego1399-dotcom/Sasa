package t1;

import T0.AbstractC0891a;
import android.view.View;
import dc.C2914i0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import q0.InterfaceC4622e;

/* loaded from: classes3.dex */
public final class q extends h {

    /* renamed from: A, reason: collision with root package name */
    public final View f55082A;

    /* renamed from: B, reason: collision with root package name */
    public final L0.d f55083B;

    /* renamed from: C, reason: collision with root package name */
    public InterfaceC4622e f55084C;

    /* renamed from: D, reason: collision with root package name */
    public Function1 f55085D;

    /* renamed from: E, reason: collision with root package name */
    public Function1 f55086E;

    /* renamed from: F, reason: collision with root package name */
    public Function1 f55087F;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public q(android.content.Context r8, kotlin.jvm.functions.Function1 r9, androidx.compose.runtime.a r10, q0.InterfaceC4623f r11, int r12, S0.u0 r13) {
        /*
            r7 = this;
            java.lang.Object r9 = r9.invoke(r8)
            r5 = r9
            android.view.View r5 = (android.view.View) r5
            L0.d r4 = new L0.d
            r4.<init>()
            r0 = r7
            r1 = r8
            r2 = r10
            r3 = r12
            r6 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r0.f55082A = r5
            r0.f55083B = r4
            r8 = 0
            r7.setClipChildren(r8)
            java.lang.String r8 = java.lang.String.valueOf(r3)
            r9 = 0
            if (r11 == 0) goto L28
            java.lang.Object r10 = r11.f(r8)
            goto L29
        L28:
            r10 = r9
        L29:
            boolean r12 = r10 instanceof android.util.SparseArray
            if (r12 == 0) goto L30
            r9 = r10
            android.util.SparseArray r9 = (android.util.SparseArray) r9
        L30:
            if (r9 == 0) goto L35
            r5.restoreHierarchyState(r9)
        L35:
            if (r11 == 0) goto L44
            t1.g r9 = new t1.g
            r10 = 2
            r9.<init>(r7, r10)
            q0.e r8 = r11.a(r8, r9)
            r7.setSavableRegistryEntry(r8)
        L44:
            t1.b r8 = androidx.compose.ui.viewinterop.a.f21111a
            r0.f55085D = r8
            r0.f55086E = r8
            r0.f55087F = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: t1.q.<init>(android.content.Context, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, q0.f, int, S0.u0):void");
    }

    public static final void g(q qVar) {
        qVar.setSavableRegistryEntry(null);
    }

    private final void setSavableRegistryEntry(InterfaceC4622e interfaceC4622e) {
        InterfaceC4622e interfaceC4622e2 = this.f55084C;
        if (interfaceC4622e2 != null) {
            ((C2914i0) interfaceC4622e2).w();
        }
        this.f55084C = interfaceC4622e;
    }

    public final L0.d getDispatcher() {
        return this.f55083B;
    }

    public final Function1<View, Unit> getReleaseBlock() {
        return this.f55087F;
    }

    public final Function1<View, Unit> getResetBlock() {
        return this.f55086E;
    }

    public /* bridge */ /* synthetic */ AbstractC0891a getSubCompositionView() {
        return null;
    }

    public final Function1<View, Unit> getUpdateBlock() {
        return this.f55085D;
    }

    public View getViewRoot() {
        return this;
    }

    public final void setReleaseBlock(Function1<View, Unit> function1) {
        this.f55087F = function1;
        setRelease(new g(this, 3));
    }

    public final void setResetBlock(Function1<View, Unit> function1) {
        this.f55086E = function1;
        setReset(new g(this, 4));
    }

    public final void setUpdateBlock(Function1<View, Unit> function1) {
        this.f55085D = function1;
        setUpdate(new g(this, 5));
    }
}
