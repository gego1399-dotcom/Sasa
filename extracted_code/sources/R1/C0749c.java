package R1;

import V7.C1001f;
import android.content.ClipData;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import android.view.ScrollCaptureTarget;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.platform.AndroidComposeView;
import java.util.function.Consumer;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import z0.C5365c;

/* renamed from: R1.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0749c implements InterfaceC0751d, InterfaceC0755f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13134a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f13135b;

    public C0749c() {
        this.f13134a = 2;
        this.f13135b = androidx.compose.runtime.d.j(Boolean.FALSE);
    }

    @Override // R1.InterfaceC0751d
    public void a(Uri uri) {
        ((ContentInfo.Builder) this.f13135b).setLinkUri(uri);
    }

    @Override // R1.InterfaceC0755f
    public int b() {
        return ((ContentInfo) this.f13135b).getSource();
    }

    @Override // R1.InterfaceC0751d
    public C0757g build() {
        return new C0757g(new C0749c(((ContentInfo.Builder) this.f13135b).build()));
    }

    @Override // R1.InterfaceC0755f
    public ContentInfo c() {
        return (ContentInfo) this.f13135b;
    }

    @Override // R1.InterfaceC0755f
    public ClipData d() {
        return ((ContentInfo) this.f13135b).getClip();
    }

    @Override // R1.InterfaceC0751d
    public void e(int i10) {
        ((ContentInfo.Builder) this.f13135b).setFlags(i10);
    }

    public void f(AndroidComposeView androidComposeView, a1.s sVar, Aj.k kVar, Consumer consumer) {
        j0.e eVar = new j0.e(new Z0.h[16]);
        kc.d.T(sVar.a(), 0, new C1001f(1, eVar, j0.e.class, "add", "add(Ljava/lang/Object;)Z", 8, 1));
        ArraysKt.b0(eVar.f49735a, new T2.t(1, new Function1[]{Z0.b.f19054e, Z0.b.f19055f}), 0, eVar.f49737c);
        int i10 = eVar.f49737c;
        Z0.h hVar = (Z0.h) (i10 == 0 ? null : eVar.f49735a[i10 - 1]);
        if (hVar == null) {
            return;
        }
        q1.p pVar = hVar.f19075c;
        Z0.d dVar = new Z0.d(hVar.f19073a, pVar, dl.J.b(kVar), this, androidComposeView);
        NodeCoordinator nodeCoordinator = hVar.f19076d;
        C5365c v10 = Q0.j0.h(nodeCoordinator).v(nodeCoordinator, true);
        long c2 = pVar.c();
        ScrollCaptureTarget scrollCaptureTarget = new ScrollCaptureTarget(androidComposeView, A0.M.u(q1.q.h(v10)), new Point((int) (c2 >> 32), (int) (c2 & 4294967295L)), dVar);
        scrollCaptureTarget.setScrollBounds(A0.M.u(pVar));
        consumer.accept(scrollCaptureTarget);
    }

    @Override // R1.InterfaceC0755f
    public int getFlags() {
        return ((ContentInfo) this.f13135b).getFlags();
    }

    @Override // R1.InterfaceC0751d
    public void setExtras(Bundle bundle) {
        ((ContentInfo.Builder) this.f13135b).setExtras(bundle);
    }

    public String toString() {
        switch (this.f13134a) {
            case 1:
                return "ContentInfoCompat{" + ((ContentInfo) this.f13135b) + "}";
            default:
                return super.toString();
        }
    }

    public C0749c(ContentInfo contentInfo) {
        this.f13134a = 1;
        contentInfo.getClass();
        this.f13135b = contentInfo;
    }

    public C0749c(ClipData clipData, int i10) {
        this.f13134a = 0;
        this.f13135b = I1.d.d(clipData, i10);
    }
}
