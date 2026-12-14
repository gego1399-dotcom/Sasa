package M5;

import kotlin.jvm.functions.Function0;

/* renamed from: M5.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0600d implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10161a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.braze.managers.d f10162b;

    public /* synthetic */ C0600d(com.braze.managers.d dVar, int i10) {
        this.f10161a = i10;
        this.f10162b = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f10161a) {
            case 0:
                return com.braze.managers.f.a(this.f10162b);
            case 1:
                return com.braze.managers.f.b(this.f10162b);
            case 2:
                return com.braze.managers.g.b(this.f10162b);
            default:
                return com.braze.managers.g.c(this.f10162b);
        }
    }
}
