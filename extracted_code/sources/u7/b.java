package u7;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ b[] f55390a;

    static {
        b[] bVarArr = {new b("CARD_METADATA_RESPONSE_ERROR", 0)};
        f55390a = bVarArr;
        y.P(bVarArr);
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f55390a.clone();
    }
}
