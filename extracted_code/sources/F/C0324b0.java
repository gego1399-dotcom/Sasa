package F;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* renamed from: F.b0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0324b0 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public F0 f4629j;

    /* renamed from: k, reason: collision with root package name */
    public kotlin.jvm.internal.t f4630k;

    /* renamed from: l, reason: collision with root package name */
    public float f4631l;
    public /* synthetic */ Object m;
    public final /* synthetic */ C0336h0 n;

    /* renamed from: o, reason: collision with root package name */
    public int f4632o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0324b0(C0336h0 c0336h0, Cj.c cVar) {
        super(cVar);
        this.n = c0336h0;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.f4632o |= LinearLayoutManager.INVALID_OFFSET;
        return C0336h0.a(this.n, null, null, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, this);
    }
}
