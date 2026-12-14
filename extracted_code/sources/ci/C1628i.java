package ci;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lci/i;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "google_maps_flutter_android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: ci.i, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1628i extends RuntimeException {

    /* renamed from: a, reason: collision with root package name */
    public final String f23928a;

    /* renamed from: b, reason: collision with root package name */
    public final String f23929b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f23930c;

    public C1628i(String str, String str2, String str3) {
        this.f23928a = str;
        this.f23929b = str2;
        this.f23930c = str3;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f23929b;
    }
}
