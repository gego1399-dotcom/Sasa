package androidx.compose.foundation.text.modifiers;

import A.B;
import A0.InterfaceC0077v;
import Re.j;
import S0.AbstractC0863d0;
import Z.k;
import d1.M;
import h1.InterfaceC3529h;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/foundation/text/modifiers/TextStringSimpleElement;", "LS0/d0;", "LZ/k;", "LA0/v;", "color", "LA0/v;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class TextStringSimpleElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f20825a;

    /* renamed from: b, reason: collision with root package name */
    public final M f20826b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC3529h f20827c;
    private final InterfaceC0077v color;

    /* renamed from: d, reason: collision with root package name */
    public final int f20828d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f20829e;

    /* renamed from: f, reason: collision with root package name */
    public final int f20830f;

    /* renamed from: g, reason: collision with root package name */
    public final int f20831g;

    public TextStringSimpleElement(String str, M m, InterfaceC3529h interfaceC3529h, int i10, boolean z5, int i11, int i12, InterfaceC0077v interfaceC0077v) {
        this.f20825a = str;
        this.f20826b = m;
        this.f20827c = interfaceC3529h;
        this.f20828d = i10;
        this.f20829e = z5;
        this.f20830f = i11;
        this.f20831g = i12;
        this.color = interfaceC0077v;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextStringSimpleElement)) {
            return false;
        }
        TextStringSimpleElement textStringSimpleElement = (TextStringSimpleElement) obj;
        return Intrinsics.areEqual(this.color, textStringSimpleElement.color) && Intrinsics.areEqual(this.f20825a, textStringSimpleElement.f20825a) && Intrinsics.areEqual(this.f20826b, textStringSimpleElement.f20826b) && Intrinsics.areEqual(this.f20827c, textStringSimpleElement.f20827c) && this.f20828d == textStringSimpleElement.f20828d && this.f20829e == textStringSimpleElement.f20829e && this.f20830f == textStringSimpleElement.f20830f && this.f20831g == textStringSimpleElement.f20831g;
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        InterfaceC0077v interfaceC0077v = this.color;
        k kVar = new k();
        kVar.f19037o = this.f20825a;
        kVar.f19038p = this.f20826b;
        kVar.f19039q = this.f20827c;
        kVar.f19040r = this.f20828d;
        kVar.f19041s = this.f20829e;
        kVar.f19042t = this.f20830f;
        kVar.u = this.f20831g;
        kVar.f19043v = interfaceC0077v;
        return kVar;
    }

    public final int hashCode() {
        int h6 = (((B.h(B.e(this.f20828d, (this.f20827c.hashCode() + j.l(this.f20825a.hashCode() * 31, 31, this.f20826b)) * 31, 31), 31, this.f20829e) + this.f20830f) * 31) + this.f20831g) * 31;
        InterfaceC0077v interfaceC0077v = this.color;
        return h6 + (interfaceC0077v != null ? interfaceC0077v.hashCode() : 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if (r3.f41649a.b(r1.f41649a) != false) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0071  */
    @Override // S0.AbstractC0863d0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(t0.AbstractC4836q r12) {
        /*
            r11 = this;
            Z.k r12 = (Z.k) r12
            A0.v r0 = r11.color
            A0.v r1 = r12.f19043v
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            r12.f19043v = r0
            r0 = 0
            r2 = 1
            d1.M r3 = r11.f20826b
            if (r1 == 0) goto L26
            d1.M r1 = r12.f19038p
            if (r3 == r1) goto L21
            d1.E r4 = r3.f41649a
            d1.E r1 = r1.f41649a
            boolean r1 = r4.b(r1)
            if (r1 == 0) goto L26
            goto L24
        L21:
            r3.getClass()
        L24:
            r1 = r0
            goto L27
        L26:
            r1 = r2
        L27:
            java.lang.String r4 = r12.f19037o
            java.lang.String r5 = r11.f20825a
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r4 == 0) goto L32
            goto L38
        L32:
            r12.f19037o = r5
            r0 = 0
            r12.f19047z = r0
            r0 = r2
        L38:
            d1.M r4 = r12.f19038p
            boolean r4 = r4.c(r3)
            r4 = r4 ^ r2
            r12.f19038p = r3
            int r3 = r12.u
            int r5 = r11.f20831g
            if (r3 == r5) goto L4a
            r12.u = r5
            r4 = r2
        L4a:
            int r3 = r12.f19042t
            int r5 = r11.f20830f
            if (r3 == r5) goto L53
            r12.f19042t = r5
            r4 = r2
        L53:
            boolean r3 = r12.f19041s
            boolean r5 = r11.f20829e
            if (r3 == r5) goto L5c
            r12.f19041s = r5
            r4 = r2
        L5c:
            h1.h r3 = r12.f19039q
            h1.h r5 = r11.f20827c
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r5)
            if (r3 != 0) goto L69
            r12.f19039q = r5
            r4 = r2
        L69:
            int r3 = r12.f19040r
            int r5 = r11.f20828d
            if (r3 != r5) goto L71
            r2 = r4
            goto L73
        L71:
            r12.f19040r = r5
        L73:
            if (r0 != 0) goto L77
            if (r2 == 0) goto La3
        L77:
            Z.e r3 = r12.K0()
            java.lang.String r4 = r12.f19037o
            d1.M r5 = r12.f19038p
            h1.h r6 = r12.f19039q
            int r7 = r12.f19040r
            boolean r8 = r12.f19041s
            int r9 = r12.f19042t
            int r10 = r12.u
            r3.f18993a = r4
            r3.f18994b = r5
            r3.f18995c = r6
            r3.f18996d = r7
            r3.f18997e = r8
            r3.f18998f = r9
            r3.f18999g = r10
            long r4 = r3.f19009s
            r6 = 2
            long r4 = r4 << r6
            r6 = 2
            long r4 = r4 | r6
            r3.f19009s = r4
            r3.c()
        La3:
            boolean r3 = r12.n
            if (r3 != 0) goto La8
            goto Lc2
        La8:
            if (r0 != 0) goto Lb0
            if (r1 == 0) goto Lb3
            Z.i r3 = r12.f19046y
            if (r3 == 0) goto Lb3
        Lb0:
            S0.AbstractC0882q.k(r12)
        Lb3:
            if (r0 != 0) goto Lb7
            if (r2 == 0) goto Lbd
        Lb7:
            S0.AbstractC0882q.j(r12)
            S0.AbstractC0882q.i(r12)
        Lbd:
            if (r1 == 0) goto Lc2
            S0.AbstractC0882q.i(r12)
        Lc2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.modifiers.TextStringSimpleElement.i(t0.q):void");
    }
}
