package b6;

import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class i implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22867a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.braze.storage.b f22868b;

    public /* synthetic */ i(com.braze.storage.b bVar, int i10) {
        this.f22867a = i10;
        this.f22868b = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f22867a) {
            case 0:
                return com.braze.storage.b.a(this.f22868b);
            default:
                return com.braze.storage.b.b(this.f22868b);
        }
    }
}
