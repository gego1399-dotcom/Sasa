package h0;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import y.AbstractC5257O;
import y.AbstractC5269l;
import y.C5248F;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lh0/l;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* renamed from: h0.l, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
final class C3494l extends Exception {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC5257O f45836a;

    /* renamed from: b, reason: collision with root package name */
    public final C5248F f45837b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC5269l f45838c;

    /* renamed from: d, reason: collision with root package name */
    public final int f45839d;

    public C3494l(AbstractC5257O abstractC5257O, C5248F c5248f, AbstractC5269l abstractC5269l, int i10, Exception exc) {
        super(exc);
        this.f45836a = abstractC5257O;
        this.f45837b = c5248f;
        this.f45838c = abstractC5269l;
        this.f45839d = i10;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return kotlin.text.l.Z0("\n            |Exception while applying pausable composition. Last 10 operations:\n            |" + CollectionsKt.T(CollectionsKt.A0(10, al.m.p2(new al.n(new C3492k(this, null)))), "\n", null, null, null, 62) + "\n            ");
    }
}
