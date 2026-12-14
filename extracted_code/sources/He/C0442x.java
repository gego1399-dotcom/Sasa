package He;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: He.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0442x extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Object f6498j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f6499k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0437s f6500l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0442x(C0437s c0437s, Cj.c cVar) {
        super(cVar);
        this.f6500l = c0437s;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f6499k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f6500l.a(null, this);
    }
}
