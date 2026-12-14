package M0;

import Q0.InterfaceC0716w;
import y.C5248F;
import y.C5276t;

/* renamed from: M0.n, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public class C0595n {

    /* renamed from: a, reason: collision with root package name */
    public final j0.e f10009a = new j0.e(new C0594m[16]);

    /* renamed from: b, reason: collision with root package name */
    public final C5248F f10010b = new C5248F(10);

    public boolean a(C5276t c5276t, InterfaceC0716w interfaceC0716w, R6.p pVar, boolean z5) {
        j0.e eVar = this.f10009a;
        Object[] objArr = eVar.f49735a;
        int i10 = eVar.f49737c;
        boolean z6 = false;
        for (int i11 = 0; i11 < i10; i11++) {
            z6 = ((C0594m) objArr[i11]).a(c5276t, interfaceC0716w, pVar, z5) || z6;
        }
        return z6;
    }

    public void b(R6.p pVar) {
        j0.e eVar = this.f10009a;
        int i10 = eVar.f49737c;
        while (true) {
            i10--;
            if (-1 >= i10) {
                return;
            }
            if (((C0594m) eVar.f49735a[i10]).f10002d.f2369b == 0) {
                eVar.n(i10);
            }
        }
    }
}
