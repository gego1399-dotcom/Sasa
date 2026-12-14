package fl;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.room.I;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class u extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Function0 f44844j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f44845k;

    /* renamed from: l, reason: collision with root package name */
    public int f44846l;

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f44845k = obj;
        this.f44846l |= LinearLayoutManager.INVALID_OFFSET;
        return I.L(null, null, this);
    }
}
