package d9;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Ld9/g;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "rememberme_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: d9.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* data */ class C2875g extends Exception {

    /* renamed from: a, reason: collision with root package name */
    public final EnumC2872d f41868a;

    public C2875g(EnumC2872d enumC2872d) {
        super(enumC2872d.f41865a);
        this.f41868a = enumC2872d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2875g) && this.f41868a == ((C2875g) obj).f41868a;
    }

    public final int hashCode() {
        return this.f41868a.hashCode();
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return "RememberMeError(code=" + this.f41868a + ")";
    }
}
