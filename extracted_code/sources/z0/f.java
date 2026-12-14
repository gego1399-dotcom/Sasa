package Z0;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class f extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f19067j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ g f19068k;

    /* renamed from: l, reason: collision with root package name */
    public int f19069l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, Cj.c cVar) {
        super(cVar);
        this.f19068k = gVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f19067j = obj;
        this.f19069l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f19068k.b(BitmapDescriptorFactory.HUE_RED, this);
    }
}
