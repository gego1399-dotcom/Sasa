package M5;

import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class B implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10148a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.braze.managers.w f10149b;

    public /* synthetic */ B(int i10, com.braze.managers.w wVar) {
        this.f10148a = i10;
        this.f10149b = wVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f10148a) {
            case 0:
                return com.braze.managers.w.d(this.f10149b);
            case 1:
                return com.braze.managers.w.e(this.f10149b);
            case 2:
                return com.braze.managers.w.b(this.f10149b);
            default:
                return com.braze.managers.w.c(this.f10149b);
        }
    }
}
