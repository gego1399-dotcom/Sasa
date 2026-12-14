package fd;

import Bj.h;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Result;

/* renamed from: fd.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3299a extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f44656j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C3300b f44657k;

    /* renamed from: l, reason: collision with root package name */
    public int f44658l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3299a(C3300b c3300b, Cj.c cVar) {
        super(cVar);
        this.f44657k = c3300b;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f44656j = obj;
        this.f44658l |= LinearLayoutManager.INVALID_OFFSET;
        Object a2 = this.f44657k.a(null, null, 0L, this);
        return a2 == h.getCOROUTINE_SUSPENDED() ? a2 : Result.m65boximpl(a2);
    }
}
