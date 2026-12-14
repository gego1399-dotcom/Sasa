package v9;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.checkout.components.paymentmethods.core.savedcard.model.SavedCardRowItem;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class i extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public SavedCardRowItem f56739j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f56740k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ k f56741l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar, Continuation continuation) {
        super(continuation);
        this.f56741l = kVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f56740k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f56741l.a(null, this);
    }
}
