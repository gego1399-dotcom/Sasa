package He;

import java.util.Locale;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class W {

    /* renamed from: a, reason: collision with root package name */
    public final j0 f6370a;

    /* renamed from: b, reason: collision with root package name */
    public final k0 f6371b;

    public W(j0 timeProvider, k0 uuidGenerator) {
        Intrinsics.d(timeProvider, "timeProvider");
        Intrinsics.d(uuidGenerator, "uuidGenerator");
        this.f6370a = timeProvider;
        this.f6371b = uuidGenerator;
    }

    public final O a(O o3) {
        String str;
        this.f6371b.getClass();
        UUID randomUUID = UUID.randomUUID();
        Intrinsics.c(randomUUID, "randomUUID(...)");
        String uuid = randomUUID.toString();
        Intrinsics.c(uuid, "toString(...)");
        String lowerCase = kotlin.text.p.k1(uuid, "-", "").toLowerCase(Locale.ROOT);
        Intrinsics.c(lowerCase, "toLowerCase(...)");
        return new O(lowerCase, (o3 == null || (str = o3.f6346b) == null) ? lowerCase : str, o3 != null ? o3.f6347c + 1 : 0, this.f6370a.a().f6468b);
    }
}
