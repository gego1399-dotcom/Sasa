package c3;

import C2.InterfaceC0214g;
import java.io.IOException;

/* renamed from: c3.G, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1554G implements InterfaceC0214g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O2.e f23268a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1575t f23269b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1580y f23270c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IOException f23271d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f23272e;

    public /* synthetic */ C1554G(O2.e eVar, C1575t c1575t, C1580y c1580y, IOException iOException, boolean z5) {
        this.f23268a = eVar;
        this.f23269b = c1575t;
        this.f23270c = c1580y;
        this.f23271d = iOException;
        this.f23272e = z5;
    }

    @Override // C2.InterfaceC0214g
    public final void accept(Object obj) {
        InterfaceC1556I interfaceC1556I = (InterfaceC1556I) obj;
        O2.e eVar = this.f23268a;
        interfaceC1556I.f(eVar.f11046a, eVar.f11047b, this.f23269b, this.f23270c, this.f23271d, this.f23272e);
    }
}
