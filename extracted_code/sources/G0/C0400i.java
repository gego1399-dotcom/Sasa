package G0;

import A0.AbstractC0069m;
import A0.AbstractC0073q;
import A0.C0067k;
import A0.C0068l;
import android.graphics.Path;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.List;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: G0.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0400i extends E {

    /* renamed from: b, reason: collision with root package name */
    public AbstractC0073q f5389b;

    /* renamed from: f, reason: collision with root package name */
    public float f5393f;

    /* renamed from: g, reason: collision with root package name */
    public AbstractC0073q f5394g;

    /* renamed from: k, reason: collision with root package name */
    public float f5398k;
    public float m;

    /* renamed from: p, reason: collision with root package name */
    public boolean f5401p;

    /* renamed from: q, reason: collision with root package name */
    public C0.h f5402q;

    /* renamed from: r, reason: collision with root package name */
    public final C0067k f5403r;

    /* renamed from: s, reason: collision with root package name */
    public C0067k f5404s;

    /* renamed from: t, reason: collision with root package name */
    public final Object f5405t;

    /* renamed from: c, reason: collision with root package name */
    public float f5390c = 1.0f;

    /* renamed from: d, reason: collision with root package name */
    public List f5391d = J.f5315a;

    /* renamed from: e, reason: collision with root package name */
    public float f5392e = 1.0f;

    /* renamed from: h, reason: collision with root package name */
    public int f5395h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f5396i = 0;

    /* renamed from: j, reason: collision with root package name */
    public float f5397j = 4.0f;

    /* renamed from: l, reason: collision with root package name */
    public float f5399l = 1.0f;
    public boolean n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f5400o = true;

    public C0400i() {
        C0067k a2 = AbstractC0069m.a();
        this.f5403r = a2;
        this.f5404s = a2;
        this.f5405t = LazyKt.a(kotlin.j.f50884b, C0399h.f5386d);
    }

    @Override // G0.E
    public final void a(C0.d dVar) {
        C0.d dVar2;
        C0.h hVar;
        if (this.n) {
            D.b(this.f5391d, this.f5403r);
            e();
        } else if (this.f5401p) {
            e();
        }
        this.n = false;
        this.f5401p = false;
        AbstractC0073q abstractC0073q = this.f5389b;
        if (abstractC0073q != null) {
            dVar2 = dVar;
            C0.d.x0(dVar2, this.f5404s, abstractC0073q, this.f5390c, null, 56);
        } else {
            dVar2 = dVar;
        }
        AbstractC0073q abstractC0073q2 = this.f5394g;
        if (abstractC0073q2 != null) {
            C0.h hVar2 = this.f5402q;
            if (this.f5400o || hVar2 == null) {
                C0.h hVar3 = new C0.h(this.f5393f, this.f5397j, this.f5395h, this.f5396i, 16);
                this.f5402q = hVar3;
                this.f5400o = false;
                hVar = hVar3;
            } else {
                hVar = hVar2;
            }
            C0.d.x0(dVar2, this.f5404s, abstractC0073q2, this.f5392e, hVar, 48);
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Object, kotlin.Lazy] */
    public final void e() {
        float f6 = this.f5398k;
        C0067k c0067k = this.f5403r;
        if (f6 == BitmapDescriptorFactory.HUE_RED && this.f5399l == 1.0f) {
            this.f5404s = c0067k;
            return;
        }
        if (Intrinsics.areEqual(this.f5404s, c0067k)) {
            this.f5404s = AbstractC0069m.a();
        } else {
            Path.FillType fillType = this.f5404s.f309a.getFillType();
            Path.FillType fillType2 = Path.FillType.EVEN_ODD;
            boolean z5 = fillType == fillType2;
            this.f5404s.f309a.rewind();
            Path path = this.f5404s.f309a;
            if (!z5) {
                fillType2 = Path.FillType.WINDING;
            }
            path.setFillType(fillType2);
        }
        ?? r02 = this.f5405t;
        ((C0068l) r02.getValue()).f313a.setPath(c0067k != null ? c0067k.f309a : null, false);
        float length = ((C0068l) r02.getValue()).f313a.getLength();
        float f10 = this.f5398k;
        float f11 = this.m;
        float f12 = ((f10 + f11) % 1.0f) * length;
        float f13 = ((this.f5399l + f11) % 1.0f) * length;
        if (f12 <= f13) {
            ((C0068l) r02.getValue()).a(f12, f13, this.f5404s);
        } else {
            ((C0068l) r02.getValue()).a(f12, length, this.f5404s);
            ((C0068l) r02.getValue()).a(BitmapDescriptorFactory.HUE_RED, f13, this.f5404s);
        }
    }

    public final String toString() {
        return this.f5403r.toString();
    }
}
