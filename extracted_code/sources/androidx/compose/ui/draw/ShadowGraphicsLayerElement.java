package androidx.compose.ui.draw;

import A.AbstractC0032a;
import A.B;
import A0.C0072p;
import A0.C0076u;
import A0.Q;
import S0.AbstractC0863d0;
import S0.AbstractC0880o;
import androidx.compose.ui.node.NodeCoordinator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import nk.C4449i;
import q1.i;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/draw/ShadowGraphicsLayerElement;", "LS0/d0;", "LA0/p;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ShadowGraphicsLayerElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final float f20879a;

    /* renamed from: b, reason: collision with root package name */
    public final Q f20880b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f20881c;

    /* renamed from: d, reason: collision with root package name */
    public final long f20882d;

    /* renamed from: e, reason: collision with root package name */
    public final long f20883e;

    public ShadowGraphicsLayerElement(float f6, Q q5, boolean z5, long j10, long j11) {
        this.f20879a = f6;
        this.f20880b = q5;
        this.f20881c = z5;
        this.f20882d = j10;
        this.f20883e = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShadowGraphicsLayerElement)) {
            return false;
        }
        ShadowGraphicsLayerElement shadowGraphicsLayerElement = (ShadowGraphicsLayerElement) obj;
        return i.a(this.f20879a, shadowGraphicsLayerElement.f20879a) && Intrinsics.areEqual(this.f20880b, shadowGraphicsLayerElement.f20880b) && this.f20881c == shadowGraphicsLayerElement.f20881c && C0076u.c(this.f20882d, shadowGraphicsLayerElement.f20882d) && C0076u.c(this.f20883e, shadowGraphicsLayerElement.f20883e);
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        return new C0072p(new C4449i(9, this));
    }

    public final int hashCode() {
        int h6 = B.h((this.f20880b.hashCode() + (Float.hashCode(this.f20879a) * 31)) * 31, 31, this.f20881c);
        int i10 = C0076u.f327i;
        return Long.hashCode(this.f20883e) + B.f(h6, 31, this.f20882d);
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        C0072p c0072p = (C0072p) abstractC4836q;
        c0072p.f317o = new C4449i(9, this);
        NodeCoordinator nodeCoordinator = AbstractC0880o.e(c0072p, 2).f20991q;
        if (nodeCoordinator != null) {
            nodeCoordinator.o1(c0072p.f317o, true);
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ShadowGraphicsLayerElement(elevation=");
        sb2.append((Object) i.b(this.f20879a));
        sb2.append(", shape=");
        sb2.append(this.f20880b);
        sb2.append(", clip=");
        sb2.append(this.f20881c);
        sb2.append(", ambientColor=");
        AbstractC0032a.l(this.f20882d, ", spotColor=", sb2);
        sb2.append((Object) C0076u.i(this.f20883e));
        sb2.append(')');
        return sb2.toString();
    }
}
