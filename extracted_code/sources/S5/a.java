package S5;

import com.braze.storage.j;
import com.braze.storage.p;
import com.braze.support.StringUtils;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15022a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f15023b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f15024c;

    public /* synthetic */ a(String str, String str2, int i10) {
        this.f15022a = i10;
        this.f15023b = str;
        this.f15024c = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String cacheFileSuffix$lambda$2;
        switch (this.f15022a) {
            case 0:
                return com.braze.models.outgoing.event.a.f(this.f15023b, this.f15024c);
            case 1:
                return j.a(this.f15023b, this.f15024c);
            case 2:
                return p.a(this.f15023b, this.f15024c);
            default:
                cacheFileSuffix$lambda$2 = StringUtils.getCacheFileSuffix$lambda$2(this.f15023b, this.f15024c);
                return cacheFileSuffix$lambda$2;
        }
    }
}
