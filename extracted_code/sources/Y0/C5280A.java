package y0;

import A.C0043l;
import Q0.InterfaceC0698d;
import S0.AbstractC0880o;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import z0.C5365c;

/* renamed from: y0.A, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5280A extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f57969c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f57970d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f57971e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f57972f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0043l f57973g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f57974h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5280A(x xVar, x xVar2, Object obj, int i10, C0043l c0043l, int i11) {
        super(1);
        this.f57969c = i11;
        this.f57970d = xVar;
        this.f57971e = xVar2;
        this.f57974h = obj;
        this.f57972f = i10;
        this.f57973g = c0043l;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f57969c) {
            case 0:
                InterfaceC0698d interfaceC0698d = (InterfaceC0698d) obj;
                x xVar = this.f57971e;
                if (this.f57970d != ((l) AbstractC0880o.h(xVar).getFocusOwner()).f58001h) {
                    return Boolean.TRUE;
                }
                boolean m = g.m(xVar, (x) this.f57974h, this.f57972f, this.f57973g);
                Boolean valueOf = Boolean.valueOf(m);
                if (m || !interfaceC0698d.a()) {
                    return valueOf;
                }
                return null;
            default:
                InterfaceC0698d interfaceC0698d2 = (InterfaceC0698d) obj;
                x xVar2 = this.f57971e;
                if (this.f57970d != ((l) AbstractC0880o.h(xVar2).getFocusOwner()).f58001h) {
                    return Boolean.TRUE;
                }
                boolean j10 = AbstractC5282C.j(this.f57972f, this.f57973g, xVar2, (C5365c) this.f57974h);
                Boolean valueOf2 = Boolean.valueOf(j10);
                if (j10 || !interfaceC0698d2.a()) {
                    return valueOf2;
                }
                return null;
        }
    }
}
