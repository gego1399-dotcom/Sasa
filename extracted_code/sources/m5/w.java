package M5;

import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class w implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10197a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.braze.managers.r f10198b;

    public /* synthetic */ w(com.braze.managers.r rVar, int i10) {
        this.f10197a = i10;
        this.f10198b = rVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f10197a) {
            case 0:
                return com.braze.managers.r.c(this.f10198b);
            case 1:
                return com.braze.managers.r.d(this.f10198b);
            case 2:
                return com.braze.managers.r.e(this.f10198b);
            case 3:
                return com.braze.managers.r.a(this.f10198b);
            default:
                return com.braze.managers.r.f(this.f10198b);
        }
    }
}
