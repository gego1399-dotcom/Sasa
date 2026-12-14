package l7;

import com.checkout.components.interfaces.model.AddressComponentConfig;
import dl.G;
import h0.InterfaceC3475b0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import q1.t;

/* loaded from: classes3.dex */
public final class h extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3475b0 f51305j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ AddressComponentConfig f51306k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ j7.b f51307l;
    public final /* synthetic */ t m;
    public final /* synthetic */ L8.a n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ L8.a f51308o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3475b0 f51309p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(InterfaceC3475b0 interfaceC3475b0, AddressComponentConfig addressComponentConfig, j7.b bVar, t tVar, L8.a aVar, L8.a aVar2, InterfaceC3475b0 interfaceC3475b02, Continuation continuation) {
        super(2, continuation);
        this.f51305j = interfaceC3475b0;
        this.f51306k = addressComponentConfig;
        this.f51307l = bVar;
        this.m = tVar;
        this.n = aVar;
        this.f51308o = aVar2;
        this.f51309p = interfaceC3475b02;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f51305j, this.f51306k, this.f51307l, this.m, this.n, this.f51308o, this.f51309p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((h) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ef, code lost:
    
        if (r13 == null) goto L58;
     */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l7.h.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
