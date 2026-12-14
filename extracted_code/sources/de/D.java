package de;

import ee.C3205c;
import ee.C3207e;
import ee.C3208f;
import fe.InterfaceC3305b;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public final class D implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42335a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2957h f42336b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ F f42337c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f42338d;

    public D(F f6, C2957h c2957h, le.r rVar) {
        this.f42337c = f6;
        this.f42336b = c2957h;
        this.f42338d = rVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f42335a) {
            case 0:
                F f6 = this.f42337c;
                InterfaceC3305b interfaceC3305b = f6.f42346g;
                C2957h c2957h = this.f42336b;
                ie.g a2 = ie.g.a(c2957h);
                le.r rVar = (le.r) this.f42338d;
                interfaceC3305b.r(a2, rVar);
                return F.a(f6, new C3208f(C3207e.f44073e, c2957h, rVar));
            default:
                C2951b w6 = C2951b.w((HashMap) this.f42338d);
                F f10 = this.f42337c;
                InterfaceC3305b interfaceC3305b2 = f10.f42346g;
                C2957h c2957h2 = this.f42336b;
                interfaceC3305b2.m(c2957h2, w6);
                return F.a(f10, new C3205c(C3207e.f44073e, c2957h2, w6));
        }
    }

    public D(F f6, HashMap hashMap, C2957h c2957h) {
        this.f42337c = f6;
        this.f42338d = hashMap;
        this.f42336b = c2957h;
    }
}
