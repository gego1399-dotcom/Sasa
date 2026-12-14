package Ok;

import Ak.AbstractC0105b;
import ak.InterfaceC1170N;
import ak.InterfaceC1191j;
import ak.InterfaceC1201t;
import bk.InterfaceC1536h;
import dk.AbstractC3023t;
import dk.L;
import h1.AbstractC3533l;
import kotlin.jvm.internal.Intrinsics;
import uk.C5005y;
import wk.C5127f;
import wk.InterfaceC5126e;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class s extends L implements b {

    /* renamed from: D, reason: collision with root package name */
    public final C5005y f11547D;

    /* renamed from: E, reason: collision with root package name */
    public final InterfaceC5126e f11548E;

    /* renamed from: F, reason: collision with root package name */
    public final I3.k f11549F;

    /* renamed from: G, reason: collision with root package name */
    public final C5127f f11550G;

    /* renamed from: H, reason: collision with root package name */
    public final k f11551H;

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public s(ak.InterfaceC1191j r12, dk.L r13, bk.InterfaceC1536h r14, zk.C5435f r15, int r16, uk.C5005y r17, wk.InterfaceC5126e r18, I3.k r19, wk.C5127f r20, Ok.k r21, ak.InterfaceC1170N r22) {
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
            r11.f11547D = r7
            r11.f11548E = r8
            r11.f11549F = r9
            r11.f11550G = r10
            r1 = r21
            r11.f11551H = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Ok.s.<init>(ak.j, dk.L, bk.h, zk.f, int, uk.y, wk.e, I3.k, wk.f, Ok.k, ak.N):void");
    }

    @Override // dk.L, dk.AbstractC3023t
    public final AbstractC3023t f3(int i10, InterfaceC1191j newOwner, InterfaceC1201t interfaceC1201t, InterfaceC1170N interfaceC1170N, InterfaceC1536h annotations, C5435f c5435f) {
        C5435f c5435f2;
        Intrinsics.d(newOwner, "newOwner");
        AbstractC3533l.p(i10, "kind");
        Intrinsics.d(annotations, "annotations");
        L l10 = (L) interfaceC1201t;
        if (c5435f == null) {
            C5435f name = getName();
            Intrinsics.c(name, "name");
            c5435f2 = name;
        } else {
            c5435f2 = c5435f;
        }
        s sVar = new s(newOwner, l10, annotations, c5435f2, i10, this.f11547D, this.f11548E, this.f11549F, this.f11550G, this.f11551H, interfaceC1170N);
        sVar.f42900v = this.f42900v;
        return sVar;
    }

    @Override // Ok.l
    public final I3.k j0() {
        return this.f11549F;
    }

    @Override // Ok.l
    public final AbstractC0105b j1() {
        return this.f11547D;
    }

    @Override // Ok.l
    public final InterfaceC5126e p0() {
        return this.f11548E;
    }

    @Override // Ok.l
    public final k t0() {
        return this.f11551H;
    }
}
