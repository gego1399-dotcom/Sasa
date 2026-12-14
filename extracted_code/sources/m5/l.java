package M5;

import com.braze.models.Banner;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class l implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10176a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Banner f10177b;

    public /* synthetic */ l(Banner banner, int i10) {
        this.f10176a = i10;
        this.f10177b = banner;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f10176a) {
            case 0:
                return com.braze.managers.j.a(this.f10177b);
            case 1:
                return com.braze.managers.j.c(this.f10177b);
            default:
                return com.braze.managers.j.b(this.f10177b);
        }
    }
}
