package Z;

import A0.InterfaceC0077v;
import Rj.x;
import S0.C;
import S0.D0;
import S0.InterfaceC0883s;
import U.m;
import a1.AbstractC1110j;
import a1.C1101a;
import a1.C1111k;
import a1.InterfaceC1098A;
import a1.v;
import a1.z;
import d1.C2836g;
import d1.M;
import h1.InterfaceC3529h;
import java.util.HashMap;
import kotlin.collections.o;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

/* loaded from: classes3.dex */
public final class k extends AbstractC4836q implements C, InterfaceC0883s, D0 {

    /* renamed from: o, reason: collision with root package name */
    public String f19037o;

    /* renamed from: p, reason: collision with root package name */
    public M f19038p;

    /* renamed from: q, reason: collision with root package name */
    public InterfaceC3529h f19039q;

    /* renamed from: r, reason: collision with root package name */
    public int f19040r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f19041s;

    /* renamed from: t, reason: collision with root package name */
    public int f19042t;
    public int u;

    /* renamed from: v, reason: collision with root package name */
    public InterfaceC0077v f19043v;

    /* renamed from: w, reason: collision with root package name */
    public HashMap f19044w;

    /* renamed from: x, reason: collision with root package name */
    public e f19045x;

    /* renamed from: y, reason: collision with root package name */
    public i f19046y;

    /* renamed from: z, reason: collision with root package name */
    public j f19047z;

    /* JADX WARN: Code restructure failed: missing block: B:8:0x000e, code lost:
    
        if (r2 != null) goto L12;
     */
    @Override // S0.C
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int C(androidx.compose.ui.node.c r1, Q0.L r2, int r3) {
        /*
            r0 = this;
            Z.j r2 = r0.f19047z
            if (r2 == 0) goto L10
            boolean r3 = r2.f19035c
            if (r3 == 0) goto L9
            goto La
        L9:
            r2 = 0
        La:
            if (r2 == 0) goto L10
            Z.e r2 = r2.f19036d
            if (r2 != 0) goto L14
        L10:
            Z.e r2 = r0.K0()
        L14:
            r2.d(r1)
            q1.t r1 = r1.getLayoutDirection()
            d1.r r1 = r2.e(r1)
            float r1 = r1.h()
            int r1 = P.W.o(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Z.k.C(androidx.compose.ui.node.c, Q0.L, int):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0014, code lost:
    
        if (r0 != null) goto L15;
     */
    @Override // S0.InterfaceC0883s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I(S0.M r11) {
        /*
            r10 = this;
            boolean r0 = r10.n
            if (r0 != 0) goto L6
            goto La2
        L6:
            Z.j r0 = r10.f19047z
            if (r0 == 0) goto L16
            boolean r1 = r0.f19035c
            if (r1 == 0) goto Lf
            goto L10
        Lf:
            r0 = 0
        L10:
            if (r0 == 0) goto L16
            Z.e r0 = r0.f19036d
            if (r0 != 0) goto L1a
        L16:
            Z.e r0 = r10.K0()
        L1a:
            d1.a r1 = r0.f19002j
            if (r1 == 0) goto La9
            C0.b r11 = r11.f14674a
            com.google.android.gms.auth.api.signin.internal.i r11 = r11.f2201b
            A0.s r2 = r11.v()
            boolean r11 = r0.f19003k
            if (r11 == 0) goto L43
            long r3 = r0.f19004l
            r0 = 32
            long r5 = r3 >> r0
            int r0 = (int) r5
            float r5 = (float) r0
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r6
            int r0 = (int) r3
            float r6 = (float) r0
            r2.k()
            r4 = 0
            r7 = 1
            r3 = 0
            r2.g(r3, r4, r5, r6, r7)
        L43:
            d1.M r0 = r10.f19038p     // Catch: java.lang.Throwable -> L4f
            d1.E r0 = r0.f41649a     // Catch: java.lang.Throwable -> L4f
            o1.l r3 = r0.m     // Catch: java.lang.Throwable -> L4f
            if (r3 != 0) goto L4d
            o1.l r3 = o1.C4475l.f53339b     // Catch: java.lang.Throwable -> L4f
        L4d:
            r6 = r3
            goto L51
        L4f:
            r0 = move-exception
            goto La3
        L51:
            A0.P r3 = r0.n     // Catch: java.lang.Throwable -> L4f
            if (r3 != 0) goto L57
            A0.P r3 = A0.P.f264d     // Catch: java.lang.Throwable -> L4f
        L57:
            r5 = r3
            C0.e r3 = r0.f41617p     // Catch: java.lang.Throwable -> L4f
            if (r3 != 0) goto L5e
            C0.g r3 = C0.g.f2206a     // Catch: java.lang.Throwable -> L4f
        L5e:
            r7 = r3
            o1.o r0 = r0.f41604a     // Catch: java.lang.Throwable -> L4f
            A0.q r3 = r0.b()     // Catch: java.lang.Throwable -> L4f
            if (r3 == 0) goto L75
            d1.M r0 = r10.f19038p     // Catch: java.lang.Throwable -> L4f
            d1.E r0 = r0.f41649a     // Catch: java.lang.Throwable -> L4f
            o1.o r0 = r0.f41604a     // Catch: java.lang.Throwable -> L4f
            float r4 = r0.getAlpha()     // Catch: java.lang.Throwable -> L4f
            r1.g(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L4f
            goto L9d
        L75:
            A0.v r0 = r10.f19043v     // Catch: java.lang.Throwable -> L4f
            if (r0 == 0) goto L7e
            long r3 = r0.a()     // Catch: java.lang.Throwable -> L4f
            goto L80
        L7e:
            long r3 = A0.C0076u.f326h     // Catch: java.lang.Throwable -> L4f
        L80:
            r8 = 16
            int r0 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r0 == 0) goto L87
            goto L9a
        L87:
            d1.M r0 = r10.f19038p     // Catch: java.lang.Throwable -> L4f
            long r3 = r0.b()     // Catch: java.lang.Throwable -> L4f
            int r0 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r0 == 0) goto L98
            d1.M r0 = r10.f19038p     // Catch: java.lang.Throwable -> L4f
            long r3 = r0.b()     // Catch: java.lang.Throwable -> L4f
            goto L9a
        L98:
            long r3 = A0.C0076u.f320b     // Catch: java.lang.Throwable -> L4f
        L9a:
            r1.f(r2, r3, r5, r6, r7)     // Catch: java.lang.Throwable -> L4f
        L9d:
            if (r11 == 0) goto La2
            r2.i()
        La2:
            return
        La3:
            if (r11 == 0) goto La8
            r2.i()
        La8:
            throw r0
        La9:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r0 = "Internal Error: ParagraphLayoutCache could not provide a Paragraph during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: (layoutCache="
            r11.<init>(r0)
            Z.e r0 = r10.f19045x
            r11.append(r0)
            java.lang.String r0 = ", textSubstitution="
            r11.append(r0)
            Z.j r0 = r10.f19047z
            r11.append(r0)
            r0 = 41
            r11.append(r0)
            java.lang.String r11 = r11.toString()
            H.b.b(r11)
            kotlin.g r11 = new kotlin.g
            r11.<init>()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: Z.k.I(S0.M):void");
    }

    public final e K0() {
        if (this.f19045x == null) {
            this.f19045x = new e(this.f19037o, this.f19038p, this.f19039q, this.f19040r, this.f19041s, this.f19042t, this.u);
        }
        e eVar = this.f19045x;
        Intrinsics.checkNotNull(eVar);
        return eVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x000e, code lost:
    
        if (r3 != null) goto L12;
     */
    @Override // S0.C
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int W(androidx.compose.ui.node.c r2, Q0.L r3, int r4) {
        /*
            r1 = this;
            Z.j r3 = r1.f19047z
            if (r3 == 0) goto L10
            boolean r0 = r3.f19035c
            if (r0 == 0) goto L9
            goto La
        L9:
            r3 = 0
        La:
            if (r3 == 0) goto L10
            Z.e r3 = r3.f19036d
            if (r3 != 0) goto L14
        L10:
            Z.e r3 = r1.K0()
        L14:
            r3.d(r2)
            q1.t r2 = r2.getLayoutDirection()
            int r2 = r3.a(r4, r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: Z.k.W(androidx.compose.ui.node.c, Q0.L, int):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0013, code lost:
    
        if (r0 != null) goto L13;
     */
    @Override // S0.C
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Q0.N c(Q0.O r6, Q0.L r7, long r8) {
        /*
            r5 = this;
            java.lang.String r0 = "TextStringSimpleNode::measure"
            android.os.Trace.beginSection(r0)
            Z.j r0 = r5.f19047z     // Catch: java.lang.Throwable -> L4a
            if (r0 == 0) goto L15
            boolean r1 = r0.f19035c     // Catch: java.lang.Throwable -> L4a
            if (r1 == 0) goto Le
            goto Lf
        Le:
            r0 = 0
        Lf:
            if (r0 == 0) goto L15
            Z.e r0 = r0.f19036d     // Catch: java.lang.Throwable -> L4a
            if (r0 != 0) goto L19
        L15:
            Z.e r0 = r5.K0()     // Catch: java.lang.Throwable -> L4a
        L19:
            r0.d(r6)     // Catch: java.lang.Throwable -> L4a
            q1.t r1 = r6.getLayoutDirection()     // Catch: java.lang.Throwable -> L4a
            boolean r8 = r0.b(r8, r1)     // Catch: java.lang.Throwable -> L4a
            d1.r r9 = r0.n     // Catch: java.lang.Throwable -> L4a
            if (r9 == 0) goto L2b
            r9.a()     // Catch: java.lang.Throwable -> L4a
        L2b:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L4a
            d1.a r9 = r0.f19002j     // Catch: java.lang.Throwable -> L4a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)     // Catch: java.lang.Throwable -> L4a
            long r0 = r0.f19004l     // Catch: java.lang.Throwable -> L4a
            if (r8 == 0) goto L77
            r8 = 2
            androidx.compose.ui.node.NodeCoordinator r2 = S0.AbstractC0880o.e(r5, r8)     // Catch: java.lang.Throwable -> L4a
            r2.W0()     // Catch: java.lang.Throwable -> L4a
            java.util.HashMap r2 = r5.f19044w     // Catch: java.lang.Throwable -> L4a
            if (r2 != 0) goto L4c
            java.util.HashMap r2 = new java.util.HashMap     // Catch: java.lang.Throwable -> L4a
            r2.<init>(r8)     // Catch: java.lang.Throwable -> L4a
            r5.f19044w = r2     // Catch: java.lang.Throwable -> L4a
            goto L4c
        L4a:
            r6 = move-exception
            goto L9e
        L4c:
            Q0.m r8 = Q0.AbstractC0697c.f12602a     // Catch: java.lang.Throwable -> L4a
            e1.q r3 = r9.f41657d     // Catch: java.lang.Throwable -> L4a
            r4 = 0
            float r3 = r3.d(r4)     // Catch: java.lang.Throwable -> L4a
            int r3 = java.lang.Math.round(r3)     // Catch: java.lang.Throwable -> L4a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L4a
            r2.put(r8, r3)     // Catch: java.lang.Throwable -> L4a
            Q0.m r8 = Q0.AbstractC0697c.f12603b     // Catch: java.lang.Throwable -> L4a
            e1.q r9 = r9.f41657d     // Catch: java.lang.Throwable -> L4a
            int r3 = r9.f43893g     // Catch: java.lang.Throwable -> L4a
            int r3 = r3 + (-1)
            float r9 = r9.d(r3)     // Catch: java.lang.Throwable -> L4a
            int r9 = java.lang.Math.round(r9)     // Catch: java.lang.Throwable -> L4a
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L4a
            r2.put(r8, r9)     // Catch: java.lang.Throwable -> L4a
        L77:
            r8 = 32
            long r8 = r0 >> r8
            int r8 = (int) r8     // Catch: java.lang.Throwable -> L4a
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r9 = (int) r0     // Catch: java.lang.Throwable -> L4a
            long r0 = q1.AbstractC4630b.i(r8, r8, r9, r9)     // Catch: java.lang.Throwable -> L4a
            Q0.b0 r7 = r7.L(r0)     // Catch: java.lang.Throwable -> L4a
            java.util.HashMap r0 = r5.f19044w     // Catch: java.lang.Throwable -> L4a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> L4a
            I.z r1 = new I.z     // Catch: java.lang.Throwable -> L4a
            r2 = 7
            r1.<init>(r7, r2)     // Catch: java.lang.Throwable -> L4a
            Q0.N r6 = r6.Q(r8, r9, r0, r1)     // Catch: java.lang.Throwable -> L4a
            android.os.Trace.endSection()
            return r6
        L9e:
            android.os.Trace.endSection()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Z.k.c(Q0.O, Q0.L, long):Q0.N");
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x000e, code lost:
    
        if (r3 != null) goto L12;
     */
    @Override // S0.C
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int e0(androidx.compose.ui.node.c r2, Q0.L r3, int r4) {
        /*
            r1 = this;
            Z.j r3 = r1.f19047z
            if (r3 == 0) goto L10
            boolean r0 = r3.f19035c
            if (r0 == 0) goto L9
            goto La
        L9:
            r3 = 0
        La:
            if (r3 == 0) goto L10
            Z.e r3 = r3.f19036d
            if (r3 != 0) goto L14
        L10:
            Z.e r3 = r1.K0()
        L14:
            r3.d(r2)
            q1.t r2 = r2.getLayoutDirection()
            int r2 = r3.a(r4, r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: Z.k.e0(androidx.compose.ui.node.c, Q0.L, int):int");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [Z.i] */
    @Override // S0.D0
    public final void o(InterfaceC1098A interfaceC1098A) {
        i iVar = this.f19046y;
        i iVar2 = iVar;
        if (iVar == null) {
            final int i10 = 0;
            ?? r02 = new Function1(this) { // from class: Z.i

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ k f19032b;

                {
                    this.f19032b = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:27:0x0132  */
                /* JADX WARN: Removed duplicated region for block: B:29:0x0138  */
                /* JADX WARN: Removed duplicated region for block: B:32:0x013a  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invoke(java.lang.Object r32) {
                    /*
                        Method dump skipped, instructions count: 328
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: Z.i.invoke(java.lang.Object):java.lang.Object");
                }
            };
            this.f19046y = r02;
            iVar2 = r02;
        }
        C2836g c2836g = new C2836g(this.f19037o);
        x[] xVarArr = a1.x.f19737a;
        C1111k c1111k = (C1111k) interfaceC1098A;
        c1111k.s(v.f19697A, o.h(c2836g));
        j jVar = this.f19047z;
        if (jVar != null) {
            boolean z5 = jVar.f19035c;
            z zVar = v.f19699C;
            x[] xVarArr2 = a1.x.f19737a;
            x xVar = xVarArr2[16];
            zVar.a(interfaceC1098A, Boolean.valueOf(z5));
            C2836g c2836g2 = new C2836g(jVar.f19034b);
            z zVar2 = v.f19698B;
            x xVar2 = xVarArr2[15];
            zVar2.a(interfaceC1098A, c2836g2);
        }
        final int i11 = 1;
        c1111k.s(AbstractC1110j.f19642k, new C1101a(null, new Function1(this) { // from class: Z.i

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k f19032b;

            {
                this.f19032b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                /*
                    Method dump skipped, instructions count: 328
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: Z.i.invoke(java.lang.Object):java.lang.Object");
            }
        }));
        final int i12 = 2;
        c1111k.s(AbstractC1110j.f19643l, new C1101a(null, new Function1(this) { // from class: Z.i

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k f19032b;

            {
                this.f19032b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                /*
                    Method dump skipped, instructions count: 328
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: Z.i.invoke(java.lang.Object):java.lang.Object");
            }
        }));
        c1111k.s(AbstractC1110j.m, new C1101a(null, new m(22, this)));
        a1.x.a(interfaceC1098A, iVar2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x000e, code lost:
    
        if (r2 != null) goto L12;
     */
    @Override // S0.C
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int r(androidx.compose.ui.node.c r1, Q0.L r2, int r3) {
        /*
            r0 = this;
            Z.j r2 = r0.f19047z
            if (r2 == 0) goto L10
            boolean r3 = r2.f19035c
            if (r3 == 0) goto L9
            goto La
        L9:
            r2 = 0
        La:
            if (r2 == 0) goto L10
            Z.e r2 = r2.f19036d
            if (r2 != 0) goto L14
        L10:
            Z.e r2 = r0.K0()
        L14:
            r2.d(r1)
            q1.t r1 = r1.getLayoutDirection()
            d1.r r1 = r2.e(r1)
            float r1 = r1.g()
            int r1 = P.W.o(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Z.k.r(androidx.compose.ui.node.c, Q0.L, int):int");
    }

    @Override // t0.AbstractC4836q
    public final boolean z0() {
        return false;
    }
}
