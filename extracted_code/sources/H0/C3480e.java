package h0;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import p0.C4556a;

/* renamed from: h0.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3480e implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3478d f45786a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3482f f45787b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.u f45788c;

    public C3480e(C3478d c3478d, C3482f c3482f, kotlin.jvm.internal.u uVar) {
        this.f45786a = c3478d;
        this.f45787b = c3482f;
        this.f45788c = uVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i10;
        C3478d c3478d = this.f45786a;
        c3478d.f45783a = null;
        c3478d.f45784b = null;
        C4556a c4556a = this.f45787b.f45795d;
        int i11 = this.f45788c.f50900a;
        do {
            i10 = c4556a.get();
        } while (!c4556a.compareAndSet(i10, ((i10 >>> 27) & 15) == i11 ? i10 - 1 : i10));
        return Unit.INSTANCE;
    }
}
