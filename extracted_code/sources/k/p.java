package K;

import L.w;
import com.deliveryhero.perseus.PerseusApp;
import com.deliveryhero.perseus.PerseusParamsConfig;
import com.deliveryhero.perseus.core.config.DefaultPerseusConfigProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import nf.C4430a;
import r0.AbstractC4681f;

/* loaded from: classes3.dex */
public final /* synthetic */ class p implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8740a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f8741b;

    public /* synthetic */ p(int i10, int i11) {
        this.f8740a = i11;
        this.f8741b = i10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit batchSize$lambda$0;
        Unit batchSize$lambda$02;
        switch (this.f8740a) {
            case 0:
                w wVar = (w) obj;
                AbstractC4681f j10 = C4430a.j();
                C4430a.r(j10, C4430a.n(j10), j10 != null ? j10.e() : null);
                wVar.getClass();
                return Unit.INSTANCE;
            case 1:
                batchSize$lambda$0 = PerseusApp.setBatchSize$lambda$0(this.f8741b, (PerseusParamsConfig) obj);
                return batchSize$lambda$0;
            case 2:
                batchSize$lambda$02 = DefaultPerseusConfigProvider.setBatchSize$lambda$0(this.f8741b, (PerseusParamsConfig) obj);
                return batchSize$lambda$02;
            default:
                ((Integer) obj).intValue();
                throw new IndexOutOfBoundsException("Collection doesn't contain element at index " + this.f8741b + '.');
        }
    }

    public /* synthetic */ p(s sVar, int i10) {
        this.f8740a = 0;
        this.f8741b = i10;
    }
}
