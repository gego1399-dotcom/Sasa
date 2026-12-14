package Ki;

import androidx.recyclerview.widget.LinearLayoutManager;
import io.ktor.utils.io.InterfaceC3796t;
import java.nio.charset.Charset;

/* loaded from: classes4.dex */
public final class c extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Charset f9244j;

    /* renamed from: k, reason: collision with root package name */
    public Object f9245k;

    /* renamed from: l, reason: collision with root package name */
    public InterfaceC3796t f9246l;
    public /* synthetic */ Object m;
    public final /* synthetic */ i n;

    /* renamed from: o, reason: collision with root package name */
    public int f9247o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(i iVar, Cj.c cVar) {
        super(cVar);
        this.n = iVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.f9247o |= LinearLayoutManager.INVALID_OFFSET;
        return this.n.a(null, null, null, this);
    }
}
