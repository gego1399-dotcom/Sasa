package Dl;

import Rj.J;
import Tc.i;
import Tc.j;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import ib.C3733l;

/* loaded from: classes4.dex */
public final class c {
    public static c m;

    /* renamed from: a, reason: collision with root package name */
    public Object f3583a;

    /* renamed from: b, reason: collision with root package name */
    public Object f3584b;

    /* renamed from: c, reason: collision with root package name */
    public Object f3585c;

    /* renamed from: d, reason: collision with root package name */
    public Object f3586d;

    /* renamed from: e, reason: collision with root package name */
    public Object f3587e;

    /* renamed from: f, reason: collision with root package name */
    public Object f3588f;

    /* renamed from: g, reason: collision with root package name */
    public Object f3589g;

    /* renamed from: h, reason: collision with root package name */
    public Object f3590h;

    /* renamed from: i, reason: collision with root package name */
    public Object f3591i;

    /* renamed from: j, reason: collision with root package name */
    public Object f3592j;

    /* renamed from: k, reason: collision with root package name */
    public Object f3593k;

    /* renamed from: l, reason: collision with root package name */
    public Object f3594l;

    public c(int i10) {
        switch (i10) {
            case 2:
                break;
            default:
                this.f3583a = new i();
                this.f3584b = new i();
                this.f3585c = new i();
                this.f3586d = new i();
                this.f3587e = new Tc.a(BitmapDescriptorFactory.HUE_RED);
                this.f3588f = new Tc.a(BitmapDescriptorFactory.HUE_RED);
                this.f3589g = new Tc.a(BitmapDescriptorFactory.HUE_RED);
                this.f3590h = new Tc.a(BitmapDescriptorFactory.HUE_RED);
                int i11 = 0;
                this.f3591i = new Tc.e(i11);
                this.f3592j = new Tc.e(i11);
                this.f3593k = new Tc.e(i11);
                this.f3594l = new Tc.e(i11);
                break;
        }
    }

    public j a() {
        j jVar = new j();
        jVar.f15764a = (J) this.f3583a;
        jVar.f15765b = (J) this.f3584b;
        jVar.f15766c = (J) this.f3585c;
        jVar.f15767d = (J) this.f3586d;
        jVar.f15768e = (Tc.c) this.f3587e;
        jVar.f15769f = (Tc.c) this.f3588f;
        jVar.f15770g = (Tc.c) this.f3589g;
        jVar.f15771h = (Tc.c) this.f3590h;
        jVar.f15772i = (Tc.e) this.f3591i;
        jVar.f15773j = (Tc.e) this.f3592j;
        jVar.f15774k = (Tc.e) this.f3593k;
        jVar.f15775l = (Tc.e) this.f3594l;
        return jVar;
    }

    public C3733l b() {
        return new C3733l((Integer) this.f3583a, (String) this.f3584b, (String) this.f3585c, (String) this.f3586d, (String) this.f3587e, (String) this.f3588f, (String) this.f3589g, (String) this.f3590h, (String) this.f3591i, (String) this.f3592j, (String) this.f3593k, (String) this.f3594l);
    }

    public void c(String str) {
        this.f3594l = str;
    }

    public void d(String str) {
        this.f3592j = str;
    }

    public void e(String str) {
        this.f3586d = str;
    }

    public void f(String str) {
        this.f3590h = str;
    }

    public void g(String str) {
        this.f3585c = str;
    }

    public void h(String str) {
        this.f3591i = str;
    }

    public void i(String str) {
        this.f3589g = str;
    }

    public void j(String str) {
        this.f3593k = str;
    }

    public void k(String str) {
        this.f3584b = str;
    }

    public void l(String str) {
        this.f3588f = str;
    }

    public void m(String str) {
        this.f3587e = str;
    }

    public void n(Integer num) {
        this.f3583a = num;
    }
}
