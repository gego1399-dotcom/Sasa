package Ok;

import Ak.AbstractC0105b;
import ak.InterfaceC1170N;
import ak.InterfaceC1186e;
import ak.InterfaceC1190i;
import ak.InterfaceC1191j;
import ak.InterfaceC1201t;
import bk.InterfaceC1536h;
import dk.AbstractC3023t;
import dk.C3013i;
import h1.AbstractC3533l;
import kotlin.jvm.internal.Intrinsics;
import uk.C4993l;
import wk.C5127f;
import wk.InterfaceC5126e;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class c extends C3013i implements b {

    /* renamed from: E, reason: collision with root package name */
    public final C4993l f11482E;

    /* renamed from: F, reason: collision with root package name */
    public final InterfaceC5126e f11483F;

    /* renamed from: G, reason: collision with root package name */
    public final I3.k f11484G;

    /* renamed from: H, reason: collision with root package name */
    public final C5127f f11485H;

    /* renamed from: I, reason: collision with root package name */
    public final k f11486I;

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public c(ak.InterfaceC1186e r12, ak.InterfaceC1190i r13, bk.InterfaceC1536h r14, boolean r15, int r16, uk.C4993l r17, wk.InterfaceC5126e r18, I3.k r19, wk.C5127f r20, Ok.k r21, ak.InterfaceC1170N r22) {
        /*
            r11 = this;
            r7 = r17
            r8 = r18
            r9 = r19
            r10 = r20
            java.lang.String r0 = "containingDeclaration"
            kotlin.jvm.internal.Intrinsics.d(r12, r0)
            java.lang.String r0 = "annotations"
            kotlin.jvm.internal.Intrinsics.d(r14, r0)
            java.lang.String r0 = "kind"
            r5 = r16
            h1.AbstractC3533l.p(r5, r0)
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.Intrinsics.d(r7, r0)
            java.lang.String r0 = "nameResolver"
            kotlin.jvm.internal.Intrinsics.d(r8, r0)
            java.lang.String r0 = "typeTable"
            kotlin.jvm.internal.Intrinsics.d(r9, r0)
            java.lang.String r0 = "versionRequirementTable"
            kotlin.jvm.internal.Intrinsics.d(r10, r0)
            if (r22 != 0) goto L38
            ak.O r0 = ak.InterfaceC1170N.f20014i0
            r6 = r0
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            r0 = r11
            goto L3f
        L38:
            r6 = r22
            r0 = r11
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
        L3f:
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r11.f11482E = r7
            r11.f11483F = r8
            r11.f11484G = r9
            r11.f11485H = r10
            r1 = r21
            r11.f11486I = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Ok.c.<init>(ak.e, ak.i, bk.h, boolean, int, uk.l, wk.e, I3.k, wk.f, Ok.k, ak.N):void");
    }

    @Override // dk.C3013i, dk.AbstractC3023t
    public final /* bridge */ /* synthetic */ AbstractC3023t f3(int i10, InterfaceC1191j interfaceC1191j, InterfaceC1201t interfaceC1201t, InterfaceC1170N interfaceC1170N, InterfaceC1536h interfaceC1536h, C5435f c5435f) {
        return u3(interfaceC1191j, interfaceC1201t, i10, interfaceC1536h, interfaceC1170N);
    }

    @Override // dk.AbstractC3023t, ak.InterfaceC1201t
    public final boolean g0() {
        return false;
    }

    @Override // dk.AbstractC3023t, ak.InterfaceC1205x
    public final boolean isExternal() {
        return false;
    }

    @Override // dk.AbstractC3023t, ak.InterfaceC1201t
    public final boolean isInline() {
        return false;
    }

    @Override // dk.AbstractC3023t, ak.InterfaceC1201t
    public final boolean isSuspend() {
        return false;
    }

    @Override // Ok.l
    public final I3.k j0() {
        return this.f11484G;
    }

    @Override // Ok.l
    public final AbstractC0105b j1() {
        return this.f11482E;
    }

    @Override // dk.C3013i
    /* renamed from: o3 */
    public final /* bridge */ /* synthetic */ C3013i f3(int i10, InterfaceC1191j interfaceC1191j, InterfaceC1201t interfaceC1201t, InterfaceC1170N interfaceC1170N, InterfaceC1536h interfaceC1536h, C5435f c5435f) {
        return u3(interfaceC1191j, interfaceC1201t, i10, interfaceC1536h, interfaceC1170N);
    }

    @Override // Ok.l
    public final InterfaceC5126e p0() {
        return this.f11483F;
    }

    @Override // Ok.l
    public final k t0() {
        return this.f11486I;
    }

    public final c u3(InterfaceC1191j newOwner, InterfaceC1201t interfaceC1201t, int i10, InterfaceC1536h annotations, InterfaceC1170N interfaceC1170N) {
        Intrinsics.d(newOwner, "newOwner");
        AbstractC3533l.p(i10, "kind");
        Intrinsics.d(annotations, "annotations");
        c cVar = new c((InterfaceC1186e) newOwner, (InterfaceC1190i) interfaceC1201t, annotations, this.f42838D, i10, this.f11482E, this.f11483F, this.f11484G, this.f11485H, this.f11486I, interfaceC1170N);
        cVar.f42900v = this.f42900v;
        return cVar;
    }
}
