package A;

import V3.C0978h;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: A.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0040i extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f139c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f140d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0040i(int i10, Object obj) {
        super(1);
        this.f139c = i10;
        this.f140d = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f139c) {
            case 0:
                return Boolean.valueOf(Intrinsics.areEqual(obj, this.f140d));
            default:
                V3.E startDestination = (V3.E) obj;
                Intrinsics.d(startDestination, "startDestination");
                Map y6 = kotlin.collections.y.y(startDestination.f16578e);
                LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.collections.z.l(y6.size()));
                for (Map.Entry entry : y6.entrySet()) {
                    linkedHashMap.put(entry.getKey(), ((C0978h) entry.getValue()).f16659a);
                }
                return X3.d.d(this.f140d, linkedHashMap);
        }
    }
}
