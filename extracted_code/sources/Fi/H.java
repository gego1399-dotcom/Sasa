package Fi;

import com.adjust.sdk.Constants;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class H implements Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final H f5185c;

    /* renamed from: d, reason: collision with root package name */
    public static final H f5186d;

    /* renamed from: e, reason: collision with root package name */
    public static final LinkedHashMap f5187e;

    /* renamed from: a, reason: collision with root package name */
    public final String f5188a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5189b;

    static {
        int collectionSizeOrDefault;
        H h6 = new H("http", 80);
        f5185c = h6;
        H h10 = new H(Constants.SCHEME, 443);
        f5186d = h10;
        List listOf = CollectionsKt.listOf(h6, h10, new H("ws", 80), new H("wss", 443), new H("socks", 1080));
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(listOf, 10);
        int l10 = kotlin.collections.z.l(collectionSizeOrDefault);
        if (l10 < 16) {
            l10 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(l10);
        for (Object obj : listOf) {
            linkedHashMap.put(((H) obj).f5188a, obj);
        }
        f5187e = linkedHashMap;
    }

    public H(String name, int i10) {
        Intrinsics.d(name, "name");
        this.f5188a = name;
        this.f5189b = i10;
        for (int i11 = 0; i11 < name.length(); i11++) {
            char charAt = name.charAt(i11);
            if (Character.toLowerCase(charAt) != charAt) {
                throw new IllegalArgumentException("All characters should be lower case");
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H)) {
            return false;
        }
        H h6 = (H) obj;
        return Intrinsics.areEqual(this.f5188a, h6.f5188a) && this.f5189b == h6.f5189b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f5189b) + (this.f5188a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("URLProtocol(name=");
        sb2.append(this.f5188a);
        sb2.append(", defaultPort=");
        return j0.f.j(sb2, this.f5189b, ')');
    }
}
