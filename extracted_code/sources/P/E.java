package P;

import androidx.compose.ui.node.NodeCoordinator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import q1.InterfaceC4633e;

/* loaded from: classes3.dex */
public final class E implements Q0.M {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Z f11618a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f11619b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i1.w f11620c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1.q f11621d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4633e f11622e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f11623f;

    public E(Z z5, Function1 function1, i1.w wVar, i1.q qVar, InterfaceC4633e interfaceC4633e, int i10) {
        this.f11618a = z5;
        this.f11619b = function1;
        this.f11620c = wVar;
        this.f11621d = qVar;
        this.f11622e = interfaceC4633e;
        this.f11623f = i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01e0  */
    @Override // Q0.M
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Q0.N f(Q0.O r30, java.util.List r31, long r32) {
        /*
            Method dump skipped, instructions count: 597
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: P.E.f(Q0.O, java.util.List, long):Q0.N");
    }

    @Override // Q0.M
    public final int j(Q0.r rVar, List list, int i10) {
        Z z5 = this.f11618a;
        z5.f11750a.a(((NodeCoordinator) rVar).f20990p.f20971y);
        Km.f fVar = z5.f11750a.f11837j;
        if (fVar != null) {
            return W.o(fVar.g());
        }
        throw new IllegalStateException("layoutIntrinsics must be called first");
    }
}
