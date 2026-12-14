package androidx.fragment.app;

import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: androidx.fragment.app.l, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1313l extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f21555c = 0;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1315n f21556d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f21557e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f21558f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1313l(C1315n c1315n, ViewGroup viewGroup, Object obj) {
        super(0);
        this.f21556d = c1315n;
        this.f21558f = viewGroup;
        this.f21557e = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f21555c) {
            case 0:
                this.f21556d.f21566f.e(this.f21558f, this.f21557e);
                break;
            default:
                C1315n c1315n = this.f21556d;
                ArrayList arrayList = c1315n.f21563c;
                C0 c0 = c1315n.f21566f;
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (!((C1316o) it.next()).f21510a.f21441g) {
                            k0.L(2);
                            N1.b bVar = new N1.b();
                            c0.u(((C1316o) arrayList.get(0)).f21510a.f21437c, this.f21557e, bVar, new Ye.p(4, c1315n));
                            bVar.a();
                            break;
                        }
                    }
                }
                k0.L(2);
                Object obj = c1315n.f21575q;
                Intrinsics.checkNotNull(obj);
                c0.d(obj, new T2.p(17, c1315n, this.f21558f));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1313l(C1315n c1315n, Object obj, ViewGroup viewGroup) {
        super(0);
        this.f21556d = c1315n;
        this.f21557e = obj;
        this.f21558f = viewGroup;
    }
}
