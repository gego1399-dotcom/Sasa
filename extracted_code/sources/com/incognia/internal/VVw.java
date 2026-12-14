package com.incognia.internal;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt__IterablesKt;

/* loaded from: classes.dex */
public final class VVw implements M1 {

    /* renamed from: b, reason: collision with root package name */
    public final Lazy f36570b = LazyKt.lazy(kY6.f37561b);

    static {
    }

    @Override // com.incognia.internal.M1
    public final boolean W() {
        return false;
    }

    @Override // com.incognia.internal.M1
    public final int b() {
        return 6;
    }

    @Override // com.incognia.internal.M1
    public final void b(Context context) {
        int collectionSizeOrDefault;
        List<String> list = (List) this.f36570b.getValue();
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        for (String str : list) {
            String str2 = VD2.f36555b;
            arrayList.add(VD2.f36555b + '.' + str + '.' + VD2.f36554W);
        }
        QHn.f36286b.b(arrayList);
    }
}
