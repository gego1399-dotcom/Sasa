package androidx.compose.ui.graphics;

import A.AbstractC0032a;
import A.B;
import A.P;
import A0.C0076u;
import A0.M;
import A0.Q;
import A0.S;
import A0.W;
import S0.AbstractC0863d0;
import S0.AbstractC0880o;
import androidx.compose.ui.node.NodeCoordinator;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/GraphicsLayerElement;", "LS0/d0;", "LA0/S;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final /* data */ class GraphicsLayerElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final float f20890a;

    /* renamed from: b, reason: collision with root package name */
    public final float f20891b;

    /* renamed from: c, reason: collision with root package name */
    public final float f20892c;

    /* renamed from: d, reason: collision with root package name */
    public final float f20893d;

    /* renamed from: e, reason: collision with root package name */
    public final long f20894e;

    /* renamed from: f, reason: collision with root package name */
    public final Q f20895f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f20896g;

    /* renamed from: h, reason: collision with root package name */
    public final long f20897h;

    /* renamed from: i, reason: collision with root package name */
    public final long f20898i;

    public GraphicsLayerElement(float f6, float f10, float f11, float f12, long j10, Q q5, boolean z5, long j11, long j12) {
        this.f20890a = f6;
        this.f20891b = f10;
        this.f20892c = f11;
        this.f20893d = f12;
        this.f20894e = j10;
        this.f20895f = q5;
        this.f20896g = z5;
        this.f20897h = j11;
        this.f20898i = j12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GraphicsLayerElement)) {
            return false;
        }
        GraphicsLayerElement graphicsLayerElement = (GraphicsLayerElement) obj;
        return Float.compare(this.f20890a, graphicsLayerElement.f20890a) == 0 && Float.compare(this.f20891b, graphicsLayerElement.f20891b) == 0 && Float.compare(this.f20892c, graphicsLayerElement.f20892c) == 0 && Float.compare(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) == 0 && Float.compare(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) == 0 && Float.compare(this.f20893d, graphicsLayerElement.f20893d) == 0 && Float.compare(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) == 0 && Float.compare(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) == 0 && Float.compare(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) == 0 && Float.compare(8.0f, 8.0f) == 0 && W.a(this.f20894e, graphicsLayerElement.f20894e) && Intrinsics.areEqual(this.f20895f, graphicsLayerElement.f20895f) && this.f20896g == graphicsLayerElement.f20896g && Intrinsics.areEqual(null, null) && C0076u.c(this.f20897h, graphicsLayerElement.f20897h) && C0076u.c(this.f20898i, graphicsLayerElement.f20898i) && Intrinsics.areEqual(null, null);
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        S s6 = new S();
        s6.f268o = this.f20890a;
        s6.f269p = this.f20891b;
        s6.f270q = this.f20892c;
        s6.f271r = this.f20893d;
        s6.f272s = 8.0f;
        s6.f273t = this.f20894e;
        s6.u = this.f20895f;
        s6.f274v = this.f20896g;
        s6.f275w = this.f20897h;
        s6.f276x = this.f20898i;
        s6.f277y = 3;
        s6.f278z = new P(1, s6);
        return s6;
    }

    public final int hashCode() {
        int c2 = AbstractC0032a.c(8.0f, AbstractC0032a.c(BitmapDescriptorFactory.HUE_RED, AbstractC0032a.c(BitmapDescriptorFactory.HUE_RED, AbstractC0032a.c(BitmapDescriptorFactory.HUE_RED, AbstractC0032a.c(this.f20893d, AbstractC0032a.c(BitmapDescriptorFactory.HUE_RED, AbstractC0032a.c(BitmapDescriptorFactory.HUE_RED, AbstractC0032a.c(this.f20892c, AbstractC0032a.c(this.f20891b, Float.hashCode(this.f20890a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
        int i10 = W.f284c;
        int h6 = B.h((this.f20895f.hashCode() + B.f(c2, 31, this.f20894e)) * 31, 961, this.f20896g);
        int i11 = C0076u.f327i;
        return B.e(3, B.e(0, B.f(B.f(h6, 31, this.f20897h), 31, this.f20898i), 31), 31);
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        S s6 = (S) abstractC4836q;
        s6.f268o = this.f20890a;
        s6.f269p = this.f20891b;
        s6.f270q = this.f20892c;
        s6.f271r = this.f20893d;
        s6.f272s = 8.0f;
        s6.f273t = this.f20894e;
        s6.u = this.f20895f;
        s6.f274v = this.f20896g;
        s6.f275w = this.f20897h;
        s6.f276x = this.f20898i;
        s6.f277y = 3;
        NodeCoordinator nodeCoordinator = AbstractC0880o.e(s6, 2).f20991q;
        if (nodeCoordinator != null) {
            nodeCoordinator.o1(s6.f278z, true);
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GraphicsLayerElement(scaleX=");
        sb2.append(this.f20890a);
        sb2.append(", scaleY=");
        sb2.append(this.f20891b);
        sb2.append(", alpha=");
        sb2.append(this.f20892c);
        sb2.append(", translationX=0.0, translationY=0.0, shadowElevation=");
        sb2.append(this.f20893d);
        sb2.append(", rotationX=0.0, rotationY=0.0, rotationZ=0.0, cameraDistance=8.0, transformOrigin=");
        sb2.append((Object) W.d(this.f20894e));
        sb2.append(", shape=");
        sb2.append(this.f20895f);
        sb2.append(", clip=");
        sb2.append(this.f20896g);
        sb2.append(", renderEffect=null, ambientShadowColor=");
        AbstractC0032a.l(this.f20897h, ", spotShadowColor=", sb2);
        sb2.append((Object) C0076u.i(this.f20898i));
        sb2.append(", compositingStrategy=CompositingStrategy(value=0), blendMode=");
        sb2.append((Object) M.C(3));
        sb2.append(", colorFilter=null)");
        return sb2.toString();
    }
}
