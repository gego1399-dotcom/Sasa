package aa;

import A.B;
import W4.p;
import d1.M;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t0.C4834o;
import t0.InterfaceC4837r;

/* renamed from: aa.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1138d {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC4837r f19884a;

    /* renamed from: b, reason: collision with root package name */
    public final int f19885b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f19886c;

    /* renamed from: d, reason: collision with root package name */
    public final int f19887d;

    /* renamed from: e, reason: collision with root package name */
    public final Function1 f19888e;

    /* renamed from: f, reason: collision with root package name */
    public final M f19889f;

    public C1138d(InterfaceC4837r interfaceC4837r, int i10, boolean z5, int i11, Function1 function1, M m) {
        this.f19884a = interfaceC4837r;
        this.f19885b = i10;
        this.f19886c = z5;
        this.f19887d = i11;
        this.f19888e = function1;
        this.f19889f = m;
    }

    public static C1138d a(C1138d c1138d, InterfaceC4837r interfaceC4837r, M m, int i10) {
        if ((i10 & 1) != 0) {
            interfaceC4837r = c1138d.f19884a;
        }
        InterfaceC4837r modifier = interfaceC4837r;
        int i11 = c1138d.f19885b;
        boolean z5 = c1138d.f19886c;
        int i12 = c1138d.f19887d;
        Function1 onTextLayout = c1138d.f19888e;
        if ((i10 & 32) != 0) {
            m = c1138d.f19889f;
        }
        c1138d.getClass();
        c1138d.getClass();
        Intrinsics.d(modifier, "modifier");
        Intrinsics.d(onTextLayout, "onTextLayout");
        return new C1138d(modifier, i11, z5, i12, onTextLayout, m);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1138d)) {
            return false;
        }
        C1138d c1138d = (C1138d) obj;
        return Intrinsics.areEqual(this.f19884a, c1138d.f19884a) && this.f19885b == c1138d.f19885b && this.f19886c == c1138d.f19886c && this.f19887d == c1138d.f19887d && Intrinsics.areEqual(this.f19888e, c1138d.f19888e) && Intrinsics.areEqual(this.f19889f, c1138d.f19889f);
    }

    public final int hashCode() {
        int hashCode = (this.f19888e.hashCode() + B.e(this.f19887d, B.h(B.e(this.f19885b, this.f19884a.hashCode() * 31, 31), 31, this.f19886c), 31)) * 31;
        M m = this.f19889f;
        return Boolean.hashCode(false) + ((hashCode + (m == null ? 0 : m.hashCode())) * 31);
    }

    public final String toString() {
        return "TextLabelViewStyle(modifier=" + this.f19884a + ", overflow=" + K0.c.R(this.f19885b) + ", softWrap=" + this.f19886c + ", maxLines=" + this.f19887d + ", onTextLayout=" + this.f19888e + ", style=" + this.f19889f + ", textMaxWidth=false)";
    }

    public /* synthetic */ C1138d(int i10, int i11, M m) {
        this(C4834o.f54997a, 1, true, (i11 & 8) != 0 ? Integer.MAX_VALUE : i10, new p(12), (i11 & 32) != 0 ? null : m);
    }
}
