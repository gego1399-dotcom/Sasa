package m7;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.checkout.components.interfaces.model.CardTokenDetails;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final class n extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Function0 f51679j;

    /* renamed from: k, reason: collision with root package name */
    public CardTokenDetails f51680k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f51681l;
    public /* synthetic */ Object m;
    public final /* synthetic */ B7.a n;

    /* renamed from: o, reason: collision with root package name */
    public int f51682o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(B7.a aVar, Cj.c cVar) {
        super(cVar);
        this.n = aVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.f51682o |= LinearLayoutManager.INVALID_OFFSET;
        return B7.a.a(this.n, null, null, null, null, false, this);
    }
}
