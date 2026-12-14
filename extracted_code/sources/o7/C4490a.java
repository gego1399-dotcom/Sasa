package o7;

import nf.C4430a;
import rh.InterfaceC4725d;

/* renamed from: o7.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4490a implements InterfaceC4725d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53405a;

    /* renamed from: b, reason: collision with root package name */
    public final C4491b f53406b;

    public /* synthetic */ C4490a(C4491b c4491b, int i10) {
        this.f53405a = i10;
        this.f53406b = c4491b;
    }

    @Override // wj.InterfaceC5121a
    public Object get() {
        switch (this.f53405a) {
            case 0:
                return new C4490a(this.f53406b.f53423p, 9);
            case 1:
                return new C4490a(this.f53406b.f53423p, 7);
            case 2:
                return new C4490a(this.f53406b.f53423p, 8);
            case 3:
                return new C4490a(this.f53406b.f53423p, 10);
            case 4:
                return new C4430a(this.f53406b.f53423p);
            case 5:
                return new C4490a(this.f53406b.f53423p, 11);
            default:
                return new C4490a(this.f53406b.f53423p, 12);
        }
    }
}
