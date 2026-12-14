package Q9;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"LQ9/b;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "rememberme_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class b extends Exception {

    /* renamed from: a, reason: collision with root package name */
    public final a f12801a;

    public b(a aVar) {
        super(aVar.f12800a);
        this.f12801a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f12801a == ((b) obj).f12801a;
    }

    public final int hashCode() {
        return this.f12801a.hashCode();
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return "RememberMeError(code=" + this.f12801a + ")";
    }
}
