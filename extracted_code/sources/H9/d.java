package H9;

import I.C0475s;
import I.C0478v;
import I.f0;
import Q0.O;
import Q0.a0;
import Q0.b0;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import q1.t;
import y0.q;

/* loaded from: classes3.dex */
public final /* synthetic */ class d implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6223a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6224b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6225c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f6226d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f6227e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6228f;

    public /* synthetic */ d(Function1 function1, List list, Function2 function2, int i10, List list2, int i11) {
        this.f6223a = i11;
        this.f6224b = function1;
        this.f6225c = list;
        this.f6226d = function2;
        this.f6227e = i10;
        this.f6228f = list2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        q qVar;
        q qVar2;
        switch (this.f6223a) {
            case 0:
                Function1 function1 = (Function1) this.f6224b;
                List list = (List) this.f6225c;
                Function2 function2 = (Function2) this.f6226d;
                List list2 = (List) this.f6228f;
                String newValue = (String) obj;
                Intrinsics.d(newValue, "newValue");
                if (newValue.length() <= 1) {
                    int i10 = this.f6227e;
                    boolean booleanValue = ((Boolean) function2.invoke(Integer.valueOf(i10), newValue)).booleanValue();
                    if (booleanValue && newValue.length() == 1 && i10 < list2.size() - 1) {
                        q.b((q) list.get(i10 + 1));
                    } else if (booleanValue && newValue.length() == 0 && i10 > 0) {
                        q.b((q) list.get(i10 - 1));
                    }
                } else if (((Boolean) function1.invoke(newValue)).booleanValue() && (qVar = (q) CollectionsKt.W(list)) != null) {
                    q.b(qVar);
                }
                break;
            case 1:
                Function1 function12 = (Function1) this.f6224b;
                List list3 = (List) this.f6225c;
                Function2 function22 = (Function2) this.f6226d;
                List list4 = (List) this.f6228f;
                String newValue2 = (String) obj;
                Intrinsics.d(newValue2, "newValue");
                if (newValue2.length() <= 1) {
                    int i11 = this.f6227e;
                    boolean booleanValue2 = ((Boolean) function22.invoke(Integer.valueOf(i11), newValue2)).booleanValue();
                    if (booleanValue2 && newValue2.length() == 1 && i11 < list4.size() - 1) {
                        q.b((q) list3.get(i11 + 1));
                    } else if (booleanValue2 && newValue2.length() == 0 && i11 > 0) {
                        q.b((q) list3.get(i11 - 1));
                    }
                } else if (((Boolean) function12.invoke(newValue2)).booleanValue() && (qVar2 = (q) CollectionsKt.W(list3)) != null) {
                    q.b(qVar2);
                }
                break;
            default:
                b0[] b0VarArr = (b0[]) this.f6224b;
                C0475s c0475s = (C0475s) this.f6225c;
                O o3 = (O) this.f6228f;
                int[] iArr = (int[]) this.f6226d;
                a0 a0Var = (a0) obj;
                int length = b0VarArr.length;
                int i12 = 0;
                int i13 = 0;
                while (i12 < length) {
                    b0 b0Var = b0VarArr[i12];
                    int i14 = i13 + 1;
                    Intrinsics.checkNotNull(b0Var);
                    Object j10 = b0Var.j();
                    f0 f0Var = j10 instanceof f0 ? (f0) j10 : null;
                    t layoutDirection = o3.getLayoutDirection();
                    C0478v c0478v = f0Var != null ? f0Var.f6812c : null;
                    int i15 = this.f6227e;
                    a0.f(a0Var, b0Var, c0478v != null ? c0478v.b(i15 - b0Var.f12597a, layoutDirection) : c0475s.f6891b.a(0, i15 - b0Var.f12597a, layoutDirection), iArr[i13]);
                    i12++;
                    i13 = i14;
                }
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ d(b0[] b0VarArr, C0475s c0475s, int i10, O o3, int[] iArr) {
        this.f6223a = 2;
        this.f6224b = b0VarArr;
        this.f6225c = c0475s;
        this.f6227e = i10;
        this.f6228f = o3;
        this.f6226d = iArr;
    }
}
