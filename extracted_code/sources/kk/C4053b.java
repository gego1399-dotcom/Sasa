package kk;

import Qk.F;
import ak.InterfaceC1187f;
import bk.InterfaceC1536h;
import fk.C3318b;
import gk.C3402B;
import jk.y;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import mk.C4327a;
import mk.C4330d;
import nk.q;
import nk.v;
import zk.C5432c;

/* renamed from: kk.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4053b extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f50723c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f50724d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f50725e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4053b(int i10, Object obj, Object obj2) {
        super(0);
        this.f50723c = i10;
        this.f50724d = obj;
        this.f50725e = obj2;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f50723c) {
            case 0:
                F m = ((C4327a) ((Km.f) this.f50724d).f9360b).f52093o.i().i(((C4054c) this.f50725e).f50727a).m();
                Intrinsics.c(m, "c.module.builtIns.getBui…qName(fqName).defaultType");
                return m;
            case 1:
                Km.f fVar = (Km.f) this.f50724d;
                InterfaceC1536h additionalAnnotations = ((InterfaceC1187f) this.f50725e).getAnnotations();
                Intrinsics.d(fVar, "<this>");
                Intrinsics.d(additionalAnnotations, "additionalAnnotations");
                return ((C4327a) fVar.f9360b).f52095q.b((y) fVar.f9363e.getValue(), additionalAnnotations);
            case 2:
                Km.f fVar2 = (Km.f) this.f50724d;
                InterfaceC1536h additionalAnnotations2 = (InterfaceC1536h) this.f50725e;
                Intrinsics.d(fVar2, "<this>");
                Intrinsics.d(additionalAnnotations2, "additionalAnnotations");
                return ((C4327a) fVar2.f9360b).f52095q.b((y) fVar2.f9363e.getValue(), additionalAnnotations2);
            case 3:
                return new q(((C4330d) this.f50724d).f52108a, (C3402B) this.f50725e);
            case 4:
                C3318b c3318b = ((C4327a) ((Km.f) this.f50724d).f9360b).f52082b;
                C5432c packageFqName = ((v) this.f50725e).f53279o.f42759e;
                c3318b.getClass();
                Intrinsics.d(packageFqName, "packageFqName");
                return null;
            default:
                ((x0.b) this.f50724d).f57307r.invoke((x0.c) this.f50725e);
                return Unit.INSTANCE;
        }
    }
}
