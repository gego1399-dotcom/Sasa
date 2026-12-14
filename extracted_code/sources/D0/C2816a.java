package d0;

import A0.AbstractC0060d;
import A0.C0076u;
import A0.InterfaceC0074s;
import D.Y;
import S0.M;
import android.view.ViewGroup;
import com.google.android.recaptcha.internal.I7;
import h0.H0;
import h0.InterfaceC3475b0;
import h0.s0;
import java.util.LinkedHashMap;

/* renamed from: d0.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2816a implements s0, InterfaceC2823h, Y {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f41537a;

    /* renamed from: b, reason: collision with root package name */
    public final D0.a f41538b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f41539c;

    /* renamed from: d, reason: collision with root package name */
    public final float f41540d;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC3475b0 f41541e;

    /* renamed from: f, reason: collision with root package name */
    public final InterfaceC3475b0 f41542f;

    /* renamed from: g, reason: collision with root package name */
    public final ViewGroup f41543g;

    /* renamed from: h, reason: collision with root package name */
    public C2822g f41544h;

    /* renamed from: i, reason: collision with root package name */
    public final InterfaceC3475b0 f41545i = androidx.compose.runtime.d.j(null);

    /* renamed from: j, reason: collision with root package name */
    public final InterfaceC3475b0 f41546j = androidx.compose.runtime.d.j(Boolean.TRUE);

    /* renamed from: k, reason: collision with root package name */
    public long f41547k = 0;

    /* renamed from: l, reason: collision with root package name */
    public int f41548l = -1;
    public final com.deliveryhero.perseus.e m = new com.deliveryhero.perseus.e(1, this);

    public C2816a(boolean z5, float f6, InterfaceC3475b0 interfaceC3475b0, InterfaceC3475b0 interfaceC3475b02, ViewGroup viewGroup) {
        this.f41537a = z5;
        this.f41538b = new D0.a(new G7.b(interfaceC3475b02, 10), z5);
        this.f41539c = z5;
        this.f41540d = f6;
        this.f41541e = interfaceC3475b0;
        this.f41542f = interfaceC3475b02;
        this.f41543g = viewGroup;
    }

    @Override // d0.InterfaceC2823h
    public final void Y() {
        ((H0) this.f41545i).setValue(null);
    }

    @Override // h0.s0
    public final void a() {
    }

    @Override // D.Y
    public final void b(M m) {
        C0.b bVar = m.f14674a;
        this.f41547k = bVar.d();
        float f6 = this.f41540d;
        this.f41548l = Float.isNaN(f6) ? Mj.a.R(AbstractC2821f.a(m, this.f41539c, bVar.d())) : bVar.F(f6);
        long j10 = ((C0076u) this.f41541e.getValue()).f328a;
        float f10 = ((C2820e) this.f41542f.getValue()).f41558d;
        m.a();
        this.f41538b.h(m, Float.isNaN(f6) ? AbstractC2821f.a(m, this.f41537a, bVar.d()) : m.i0(f6), j10);
        InterfaceC0074s v10 = bVar.f2201b.v();
        ((Boolean) ((H0) this.f41546j).getValue()).booleanValue();
        C2824i c2824i = (C2824i) ((H0) this.f41545i).getValue();
        if (c2824i != null) {
            c2824i.e(bVar.d(), this.f41548l, j10, f10);
            c2824i.draw(AbstractC0060d.a(v10));
        }
    }

    @Override // h0.s0
    public final void j() {
        C2822g c2822g = this.f41544h;
        if (c2822g != null) {
            Y();
            I7 i72 = c2822g.f41563d;
            C2824i c2824i = (C2824i) ((LinkedHashMap) i72.f31782a).get(this);
            if (c2824i != null) {
                c2824i.c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) i72.f31782a;
                C2824i c2824i2 = (C2824i) linkedHashMap.get(this);
                if (c2824i2 != null) {
                }
                linkedHashMap.remove(this);
                c2822g.f41562c.add(c2824i);
            }
        }
    }

    @Override // h0.s0
    public final void n() {
        C2822g c2822g = this.f41544h;
        if (c2822g != null) {
            Y();
            I7 i72 = c2822g.f41563d;
            C2824i c2824i = (C2824i) ((LinkedHashMap) i72.f31782a).get(this);
            if (c2824i != null) {
                c2824i.c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) i72.f31782a;
                C2824i c2824i2 = (C2824i) linkedHashMap.get(this);
                if (c2824i2 != null) {
                }
                linkedHashMap.remove(this);
                c2822g.f41562c.add(c2824i);
            }
        }
    }
}
