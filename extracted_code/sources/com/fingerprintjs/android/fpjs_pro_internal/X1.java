package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro_internal.C1981n2;
import com.google.android.gms.tasks.OnFailureListener;

/* loaded from: classes3.dex */
public final /* synthetic */ class X1 implements OnFailureListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27847a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1915a1 f27848b;

    public /* synthetic */ X1(InterfaceC1915a1 interfaceC1915a1, int i10) {
        this.f27847a = i10;
        this.f27848b = interfaceC1915a1;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        switch (this.f27847a) {
            case 0:
                int i10 = Y1.f27857d;
                Y1.f27858e = (((i10 | 121) << 1) - (i10 ^ 121)) % 128;
                ((C1930d1) this.f27848b).a(null);
                Y1.f27857d = (Y1.f27858e + 65) % 128;
                break;
            case 1:
                C1926c2.a(new Object[]{this.f27848b, exc}, 1617057226, C1935e1.vD14832N6715(), C1935e1.vD14832N6715(), C1935e1.vD14832N6715(), -1617057226, C1935e1.vD14832N6715());
                break;
            default:
                Object[] objArr = {this.f27848b, exc};
                int vD14832N6715 = C2.vD14832N6715();
                C1981n2.a.b(objArr, C2.vD14832N6715(), -1205674381, 1205674382, C2.vD14832N6715(), vD14832N6715, C2.vD14832N6715());
                break;
        }
    }
}
