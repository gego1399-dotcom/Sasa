package T0;

import androidx.compose.ui.platform.AndroidComposeView;
import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: T0.x, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0936x extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f15489j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ AndroidComposeView f15490k;

    /* renamed from: l, reason: collision with root package name */
    public int f15491l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0936x(AndroidComposeView androidComposeView, Cj.c cVar) {
        super(cVar);
        this.f15490k = androidComposeView;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f15489j = obj;
        this.f15491l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f15490k.G(null, this);
    }
}
