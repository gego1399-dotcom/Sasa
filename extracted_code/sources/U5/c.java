package U5;

import com.braze.models.response.m;
import com.braze.storage.k2;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16106a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f16107b;

    public /* synthetic */ c(m mVar, int i10) {
        this.f16106a = i10;
        this.f16107b = mVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f16106a) {
            case 0:
                return m.a(this.f16107b);
            default:
                return k2.b(this.f16107b);
        }
    }
}
