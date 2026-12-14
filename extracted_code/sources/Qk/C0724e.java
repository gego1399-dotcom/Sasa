package Qk;

import V3.AbstractC0990u;
import V3.C0983m;
import android.os.Bundle;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: Qk.e, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0724e extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f13029c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Serializable f13030d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f13031e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f13032f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f13033g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0724e(Serializable serializable, Object obj, Object obj2, Object obj3, int i10) {
        super(1);
        this.f13029c = i10;
        this.f13030d = serializable;
        this.f13031e = obj;
        this.f13032f = obj2;
        this.f13033g = obj3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f13029c) {
            case 0:
                N runForkingPoint = (N) obj;
                Intrinsics.d(runForkingPoint, "$this$runForkingPoint");
                Iterator it = ((ArrayList) this.f13030d).iterator();
                while (it.hasNext()) {
                    C0723d c0723d = new C0723d((P) this.f13031e, (Rk.b) this.f13032f, (Tk.d) it.next(), (Tk.d) this.f13033g, 0);
                    if (!runForkingPoint.f12996a) {
                        runForkingPoint.f12996a = ((Boolean) c0723d.invoke()).booleanValue();
                    }
                }
                break;
            default:
                C0983m it2 = (C0983m) obj;
                Intrinsics.d(it2, "it");
                ((kotlin.jvm.internal.s) this.f13030d).f50898a = true;
                ((AbstractC0990u) this.f13031e).a((V3.E) this.f13032f, (Bundle) this.f13033g, it2, CollectionsKt.emptyList());
                break;
        }
        return Unit.INSTANCE;
    }
}
