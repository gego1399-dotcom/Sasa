package E6;

import java.io.File;
import java.util.List;

/* renamed from: E6.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0291e implements InterfaceC0294h, com.bumptech.glide.load.data.d {

    /* renamed from: a, reason: collision with root package name */
    public final List f4006a;

    /* renamed from: b, reason: collision with root package name */
    public final C0295i f4007b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC0293g f4008c;

    /* renamed from: d, reason: collision with root package name */
    public int f4009d = -1;

    /* renamed from: e, reason: collision with root package name */
    public C6.f f4010e;

    /* renamed from: f, reason: collision with root package name */
    public List f4011f;

    /* renamed from: g, reason: collision with root package name */
    public int f4012g;

    /* renamed from: h, reason: collision with root package name */
    public volatile I6.p f4013h;

    /* renamed from: i, reason: collision with root package name */
    public File f4014i;

    public C0291e(List list, C0295i c0295i, InterfaceC0293g interfaceC0293g) {
        this.f4006a = list;
        this.f4007b = c0295i;
        this.f4008c = interfaceC0293g;
    }

    @Override // E6.InterfaceC0294h
    public final boolean a() {
        while (true) {
            List list = this.f4011f;
            boolean z5 = false;
            if (list != null && this.f4012g < list.size()) {
                this.f4013h = null;
                while (!z5 && this.f4012g < this.f4011f.size()) {
                    List list2 = this.f4011f;
                    int i10 = this.f4012g;
                    this.f4012g = i10 + 1;
                    I6.q qVar = (I6.q) list2.get(i10);
                    File file = this.f4014i;
                    C0295i c0295i = this.f4007b;
                    this.f4013h = qVar.a(file, c0295i.f4021e, c0295i.f4022f, c0295i.f4025i);
                    if (this.f4013h != null && this.f4007b.c(this.f4013h.f7553c.b()) != null) {
                        this.f4013h.f7553c.e(this.f4007b.f4029o, this);
                        z5 = true;
                    }
                }
                return z5;
            }
            int i11 = this.f4009d + 1;
            this.f4009d = i11;
            if (i11 >= this.f4006a.size()) {
                return false;
            }
            C6.f fVar = (C6.f) this.f4006a.get(this.f4009d);
            C0295i c0295i2 = this.f4007b;
            File a2 = c0295i2.f4024h.a().a(new C0292f(fVar, c0295i2.n));
            this.f4014i = a2;
            if (a2 != null) {
                this.f4010e = fVar;
                this.f4011f = this.f4007b.f4019c.a().f(a2);
                this.f4012g = 0;
            }
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void c(Exception exc) {
        this.f4008c.c(this.f4010e, exc, this.f4013h.f7553c, 3);
    }

    @Override // E6.InterfaceC0294h
    public final void cancel() {
        I6.p pVar = this.f4013h;
        if (pVar != null) {
            pVar.f7553c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void f(Object obj) {
        this.f4008c.b(this.f4010e, obj, this.f4013h.f7553c, 3, this.f4010e);
    }
}
