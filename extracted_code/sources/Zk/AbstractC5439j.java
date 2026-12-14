package zk;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.z;

/* renamed from: zk.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5439j {
    static {
        new C5432c("java.lang").c(C5435f.e("annotation"));
    }

    public static final C5431b a(String str) {
        C5432c c5432c = C5438i.f59225a;
        return new C5431b(C5438i.f59225a, C5435f.e(str));
    }

    public static final C5431b b(String str) {
        C5432c c5432c = C5438i.f59225a;
        return new C5431b(C5438i.f59227c, C5435f.e(str));
    }

    public static final void c(LinkedHashMap linkedHashMap) {
        int collectionSizeOrDefault;
        Set<Map.Entry> entrySet = linkedHashMap.entrySet();
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(entrySet, 10);
        int l10 = z.l(collectionSizeOrDefault);
        if (l10 < 16) {
            l10 = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(l10);
        for (Map.Entry entry : entrySet) {
            Pair pair = new Pair(entry.getValue(), entry.getKey());
            linkedHashMap2.put(pair.getFirst(), pair.getSecond());
        }
    }

    public static final C5431b d(C5435f c5435f) {
        C5432c c5432c = C5438i.f59225a;
        C5431b c5431b = C5438i.f59232h;
        return new C5431b(c5431b.g(), C5435f.e(c5435f.c().concat(c5431b.i().c())));
    }

    public static final C5431b e(String str) {
        C5432c c5432c = C5438i.f59225a;
        return new C5431b(C5438i.f59226b, C5435f.e(str));
    }

    public static final C5431b f(C5431b c5431b) {
        C5432c c5432c = C5438i.f59225a;
        return new C5431b(C5438i.f59225a, C5435f.e("U".concat(c5431b.i().c())));
    }
}
