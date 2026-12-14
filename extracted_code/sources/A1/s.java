package a1;

import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.AndroidComposeView;
import d1.C2836g;
import kotlin.jvm.internal.Intrinsics;
import o2.C4479d;
import y.AbstractC5271n;
import y.C5243A;
import y.C5248F;

/* loaded from: classes3.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final LayoutNode f19675a;

    /* renamed from: b, reason: collision with root package name */
    public final C1104d f19676b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC5271n f19677c;

    /* renamed from: d, reason: collision with root package name */
    public final C5248F f19678d = new C5248F(2);

    public s(LayoutNode layoutNode, C1104d c1104d, y.z zVar) {
        this.f19675a = layoutNode;
        this.f19676b = c1104d;
        this.f19677c = zVar;
    }

    public final C1117q a() {
        return new C1117q(this.f19676b, false, this.f19675a, new C1111k());
    }

    public final void b(LayoutNode layoutNode, C1111k c1111k) {
        C2836g c2836g;
        C2836g c2836g2;
        C5248F c5248f = this.f19678d;
        Object[] objArr = c5248f.f57893a;
        int i10 = c5248f.f57894b;
        for (int i11 = 0; i11 < i10; i11++) {
            u0.c cVar = (u0.c) objArr[i11];
            C5243A c5243a = cVar.f55292h;
            AndroidComposeView androidComposeView = cVar.f55287c;
            C4479d c4479d = cVar.f55285a;
            C1111k x10 = layoutNode.x();
            int i12 = layoutNode.f20951b;
            String str = null;
            String str2 = (c1111k == null || (c2836g2 = (C2836g) t.d(c1111k, v.f19700D)) == null) ? null : c2836g2.f41673b;
            if (x10 != null && (c2836g = (C2836g) t.d(x10, v.f19700D)) != null) {
                str = c2836g.f41673b;
            }
            if (str2 != str) {
                if (str2 == null) {
                    c4479d.r(androidComposeView, i12, true);
                } else if (str == null) {
                    c4479d.r(androidComposeView, i12, false);
                } else if (Intrinsics.areEqual((u0.d) t.d(x10, v.f19727r), u0.j.f55297a)) {
                    ((AutofillManager) c4479d.f53358b).notifyValueChanged(androidComposeView, i12, AutofillValue.forText(str.toString()));
                }
            }
            boolean z5 = c1111k != null && c1111k.f19655a.b(v.f19726q);
            boolean z6 = x10 != null && x10.f19655a.b(v.f19726q);
            if (z5 != z6) {
                if (z6) {
                    c5243a.a(i12);
                } else {
                    c5243a.e(i12);
                }
            }
        }
    }
}
