package Rk;

import M0.C0585d;
import Qk.F;
import Qk.M;
import Qk.Q;
import Qk.U;
import Qk.e0;
import h1.AbstractC3533l;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class h extends F implements Tk.b {

    /* renamed from: b, reason: collision with root package name */
    public final int f14590b;

    /* renamed from: c, reason: collision with root package name */
    public final i f14591c;

    /* renamed from: d, reason: collision with root package name */
    public final e0 f14592d;

    /* renamed from: e, reason: collision with root package name */
    public final M f14593e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f14594f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f14595g;

    public h(int i10, i constructor, e0 e0Var, M attributes, boolean z5, boolean z6) {
        AbstractC3533l.p(i10, "captureStatus");
        Intrinsics.d(constructor, "constructor");
        Intrinsics.d(attributes, "attributes");
        this.f14590b = i10;
        this.f14591c = constructor;
        this.f14592d = e0Var;
        this.f14593e = attributes;
        this.f14594f = z5;
        this.f14595g = z6;
    }

    @Override // Qk.F, Qk.e0
    public final e0 B(boolean z5) {
        return new h(this.f14590b, this.f14591c, this.f14592d, this.f14593e, z5, 32);
    }

    @Override // Qk.F
    /* renamed from: F */
    public final F B(boolean z5) {
        return new h(this.f14590b, this.f14591c, this.f14592d, this.f14593e, z5, 32);
    }

    @Override // Qk.F
    /* renamed from: G */
    public final F E(M newAttributes) {
        Intrinsics.d(newAttributes, "newAttributes");
        return new h(this.f14590b, this.f14591c, this.f14592d, newAttributes, this.f14594f, this.f14595g);
    }

    @Override // Qk.AbstractC0744z
    /* renamed from: H, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final h D(f kotlinTypeRefiner) {
        Intrinsics.d(kotlinTypeRefiner, "kotlinTypeRefiner");
        i iVar = this.f14591c;
        iVar.getClass();
        U d7 = iVar.f14596a.d(kotlinTypeRefiner);
        C0585d c0585d = iVar.f14597b != null ? new C0585d(4, iVar, kotlinTypeRefiner) : null;
        i iVar2 = iVar.f14598c;
        if (iVar2 == null) {
            iVar2 = iVar;
        }
        i iVar3 = new i(d7, c0585d, iVar2, iVar.f14599d);
        e0 e0Var = this.f14592d;
        return new h(this.f14590b, iVar3, e0Var != null ? e0Var : null, this.f14593e, this.f14594f, 32);
    }

    @Override // Qk.AbstractC0744z
    public final Jk.o n0() {
        return Sk.i.b(1, new String[0], true);
    }

    @Override // Qk.AbstractC0744z
    public final List t() {
        return CollectionsKt.emptyList();
    }

    @Override // Qk.AbstractC0744z
    public final M w() {
        return this.f14593e;
    }

    @Override // Qk.AbstractC0744z
    public final Q x() {
        return this.f14591c;
    }

    @Override // Qk.AbstractC0744z
    public final boolean y() {
        return this.f14594f;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public h(int r8, Rk.i r9, Qk.e0 r10, Qk.M r11, boolean r12, int r13) {
        /*
            r7 = this;
            r0 = r13 & 8
            if (r0 == 0) goto Lb
            io.sentry.internal.debugmeta.b r11 = Qk.M.f12994b
            r11.getClass()
            Qk.M r11 = Qk.M.f12995c
        Lb:
            r4 = r11
            r11 = r13 & 16
            if (r11 == 0) goto L11
            r12 = 0
        L11:
            r5 = r12
            r6 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Rk.h.<init>(int, Rk.i, Qk.e0, Qk.M, boolean, int):void");
    }
}
