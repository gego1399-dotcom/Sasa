package A;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* renamed from: A.z, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0056z extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f223c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f224d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0056z(int i10, ArrayList arrayList) {
        super(1);
        this.f223c = i10;
        this.f224d = arrayList;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f223c) {
            case 0:
                Q0.a0 a0Var = (Q0.a0) obj;
                ArrayList arrayList = this.f224d;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Q0.a0.f(a0Var, (Q0.b0) arrayList.get(i10), 0, 0);
                }
                break;
            case 1:
                Q0.a0 a0Var2 = (Q0.a0) obj;
                ArrayList arrayList2 = this.f224d;
                int size2 = arrayList2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    Q0.a0.j(a0Var2, (Q0.b0) arrayList2.get(i11), 0, 0);
                }
                break;
            case 2:
                Q0.a0 a0Var3 = (Q0.a0) obj;
                ArrayList arrayList3 = this.f224d;
                int size3 = arrayList3.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    Q0.a0.i(a0Var3, (Q0.b0) arrayList3.get(i12), 0, 0);
                }
                break;
            default:
                Q0.a0 a0Var4 = (Q0.a0) obj;
                ArrayList arrayList4 = this.f224d;
                int O6 = CollectionsKt.O(arrayList4);
                if (O6 >= 0) {
                    int i13 = 0;
                    while (true) {
                        Q0.a0.i(a0Var4, (Q0.b0) arrayList4.get(i13), 0, 0);
                        if (i13 != O6) {
                            i13++;
                        }
                    }
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
