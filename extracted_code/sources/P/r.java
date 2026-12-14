package P;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import h0.H0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final /* synthetic */ class r implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11936a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A0 f11937b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f11938c;

    public /* synthetic */ r(A0 a02, Function1 function1, int i10) {
        this.f11936a = i10;
        this.f11937b = a02;
        this.f11938c = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f11936a) {
            case 0:
                d1.J j10 = (d1.J) obj;
                A0 a02 = this.f11937b;
                if (a02 != null) {
                    ((H0) a02.f11593a).setValue(j10);
                }
                Function1 function1 = this.f11938c;
                if (function1 != null) {
                    function1.invoke(j10);
                }
                return Unit.INSTANCE;
            default:
                A0 a03 = this.f11937b;
                SnapshotStateList snapshotStateList = a03.f11595c;
                Function1 function12 = this.f11938c;
                snapshotStateList.add(function12);
                return new B.N(7, a03, function12);
        }
    }
}
