package P;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: P.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0661f implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11814a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f11815b;

    public /* synthetic */ C0661f(int i10, ArrayList arrayList) {
        this.f11814a = i10;
        this.f11815b = arrayList;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Q0.a0 a0Var = (Q0.a0) obj;
        switch (this.f11814a) {
            case 0:
                ArrayList arrayList = this.f11815b;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Q0.a0.i(a0Var, (Q0.b0) arrayList.get(i10), 0, 0);
                }
                break;
            default:
                ArrayList arrayList2 = this.f11815b;
                int size2 = arrayList2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    Q0.a0.f(a0Var, (Q0.b0) arrayList2.get(i11), 0, 0);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
