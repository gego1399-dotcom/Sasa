package s4;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Ls4/d;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* renamed from: s4.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C4776d extends RuntimeException {

    /* renamed from: a, reason: collision with root package name */
    public final EnumC4777e f54750a;

    /* renamed from: b, reason: collision with root package name */
    public final Throwable f54751b;

    public C4776d(EnumC4777e enumC4777e, Throwable th2) {
        super(th2);
        this.f54750a = enumC4777e;
        this.f54751b = th2;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f54751b;
    }
}
