package Aj;

import dl.H0;
import il.y;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class h implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f840a;

    public /* synthetic */ h(int i10) {
        this.f840a = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        e eVar;
        switch (this.f840a) {
            case 0:
                k acc = (k) obj;
                i element = (i) obj2;
                Intrinsics.d(acc, "acc");
                Intrinsics.d(element, "element");
                k minusKey = acc.minusKey(element.getKey());
                l lVar = l.f841a;
                if (minusKey == lVar) {
                    return element;
                }
                f fVar = f.f839a;
                g gVar = (g) minusKey.get(fVar);
                if (gVar == null) {
                    eVar = new e(element, minusKey);
                } else {
                    k minusKey2 = minusKey.minusKey(fVar);
                    if (minusKey2 == lVar) {
                        return new e(gVar, element);
                    }
                    eVar = new e(gVar, new e(element, minusKey2));
                }
                return eVar;
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case 2:
                return ((k) obj).plus((i) obj2);
            case 3:
                return ((k) obj).plus((i) obj2);
            case 4:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 5:
                i iVar = (i) obj2;
                if (!(iVar instanceof H0)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int intValue = num != null ? num.intValue() : 1;
                return intValue == 0 ? iVar : Integer.valueOf(intValue + 1);
            case 6:
                H0 h02 = (H0) obj;
                i iVar2 = (i) obj2;
                if (h02 != null) {
                    return h02;
                }
                if (iVar2 instanceof H0) {
                    return (H0) iVar2;
                }
                return null;
            default:
                y yVar = (y) obj;
                i iVar3 = (i) obj2;
                if (iVar3 instanceof H0) {
                    H0 h03 = (H0) iVar3;
                    yVar.a(h03, h03.v(yVar.f47262a));
                }
                return yVar;
        }
    }
}
