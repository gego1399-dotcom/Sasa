package A;

import R1.C0770n;
import V3.C0983m;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.lifecycle.InterfaceC1349x;
import f.C3231g;
import java.util.Map;
import kotlin.jvm.internal.Ref;
import q0.C4621d;
import q0.C4626i;
import y.C5252J;

/* renamed from: A.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0042k implements h0.H {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f146a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f147b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f148c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f149d;

    public /* synthetic */ C0042k(Object obj, Object obj2, Object obj3, int i10) {
        this.f146a = i10;
        this.f147b = obj;
        this.f148c = obj2;
        this.f149d = obj3;
    }

    @Override // h0.H
    public final void dispose() {
        switch (this.f146a) {
            case 0:
                SnapshotStateList snapshotStateList = (SnapshotStateList) this.f147b;
                Object obj = this.f148c;
                snapshotStateList.remove(obj);
                ((C0055y) this.f149d).f222d.k(obj);
                break;
            case 1:
                W3.o oVar = (W3.o) this.f148c;
                C0983m c0983m = (C0983m) this.f149d;
                oVar.b().b(c0983m);
                ((SnapshotStateList) this.f147b).remove(c0983m);
                break;
            case 2:
                C4621d c4621d = (C4621d) this.f147b;
                C5252J c5252j = c4621d.f54231b;
                Object obj2 = this.f148c;
                Object k10 = c5252j.k(obj2);
                C4626i c4626i = (C4626i) this.f149d;
                if (k10 == c4626i) {
                    Map map = c4621d.f54230a;
                    Map e10 = c4626i.e();
                    if (!e10.isEmpty()) {
                        map.put(obj2, e10);
                        break;
                    } else {
                        map.remove(obj2);
                        break;
                    }
                }
                break;
            default:
                ((InterfaceC1349x) this.f147b).getLifecycle().c((C0770n) this.f148c);
                C3231g c3231g = (C3231g) ((Ref.ObjectRef) this.f149d).f50892a;
                if (c3231g != null) {
                    c3231g.a();
                    break;
                }
                break;
        }
    }

    public C0042k(W3.o oVar, C0983m c0983m, SnapshotStateList snapshotStateList) {
        this.f146a = 1;
        this.f148c = oVar;
        this.f149d = c0983m;
        this.f147b = snapshotStateList;
    }
}
