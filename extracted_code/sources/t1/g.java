package t1;

import S0.w0;
import android.os.Parcelable;
import android.util.SparseArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class g extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f55031c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f55032d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(q qVar, int i10) {
        super(0);
        this.f55031c = i10;
        this.f55032d = qVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        w0 snapshotObserver;
        switch (this.f55031c) {
            case 0:
                this.f55032d.getLayoutNode().D();
                break;
            case 1:
                q qVar = this.f55032d;
                if (qVar.f55038e && qVar.isAttachedToWindow() && qVar.getView().getParent() == qVar) {
                    snapshotObserver = qVar.getSnapshotObserver();
                    snapshotObserver.a(qVar, h.f55033z, qVar.getUpdate());
                }
                break;
            case 2:
                SparseArray<Parcelable> sparseArray = new SparseArray<>();
                this.f55032d.f55082A.saveHierarchyState(sparseArray);
                break;
            case 3:
                q qVar2 = this.f55032d;
                qVar2.getReleaseBlock().invoke(qVar2.f55082A);
                q.g(qVar2);
                break;
            case 4:
                q qVar3 = this.f55032d;
                qVar3.getResetBlock().invoke(qVar3.f55082A);
                break;
            default:
                q qVar4 = this.f55032d;
                qVar4.getUpdateBlock().invoke(qVar4.f55082A);
                break;
        }
        return Unit.INSTANCE;
    }
}
