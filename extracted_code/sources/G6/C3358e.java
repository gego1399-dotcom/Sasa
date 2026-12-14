package g6;

import kotlin.jvm.functions.Function0;

/* renamed from: g6.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C3358e implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45218a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.braze.triggers.events.b f45219b;

    public /* synthetic */ C3358e(com.braze.triggers.events.b bVar, int i10) {
        this.f45218a = i10;
        this.f45219b = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f45218a) {
            case 0:
                return com.braze.triggers.managers.f.b(this.f45219b);
            case 1:
                return com.braze.triggers.managers.f.c(this.f45219b);
            default:
                return com.braze.triggers.managers.f.e(this.f45219b);
        }
    }
}
