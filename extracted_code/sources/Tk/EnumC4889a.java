package tk;

import java.util.LinkedHashMap;
import kotlin.collections.z;

/* renamed from: tk.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public enum EnumC4889a {
    UNKNOWN(0),
    CLASS(1),
    FILE_FACADE(2),
    SYNTHETIC_CLASS(3),
    MULTIFILE_CLASS(4),
    MULTIFILE_CLASS_PART(5);


    /* renamed from: b, reason: collision with root package name */
    public static final LinkedHashMap f55247b;

    /* renamed from: a, reason: collision with root package name */
    public final int f55255a;

    static {
        EnumC4889a[] values = values();
        int l10 = z.l(values.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(l10 < 16 ? 16 : l10);
        for (EnumC4889a enumC4889a : values) {
            linkedHashMap.put(Integer.valueOf(enumC4889a.f55255a), enumC4889a);
        }
        f55247b = linkedHashMap;
    }

    EnumC4889a(int i10) {
        this.f55255a = i10;
    }
}
