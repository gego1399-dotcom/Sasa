package ug;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lug/s;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "universal_ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: ug.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4946s extends RuntimeException {

    /* renamed from: a, reason: collision with root package name */
    public final String f55754a;

    /* renamed from: b, reason: collision with root package name */
    public final String f55755b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f55756c;

    public C4946s(String code, String str, String str2) {
        Intrinsics.d(code, "code");
        this.f55754a = code;
        this.f55755b = str;
        this.f55756c = str2;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f55755b;
    }
}
