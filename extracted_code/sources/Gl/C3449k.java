package gl;

import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* renamed from: gl.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3449k extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f45619j;

    /* renamed from: k, reason: collision with root package name */
    public int f45620k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ S4.j f45621l;
    public InterfaceC3448j m;
    public Iterator n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3449k(S4.j jVar, Continuation continuation) {
        super(continuation);
        this.f45621l = jVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f45619j = obj;
        this.f45620k |= LinearLayoutManager.INVALID_OFFSET;
        return this.f45621l.collect(null, this);
    }
}
