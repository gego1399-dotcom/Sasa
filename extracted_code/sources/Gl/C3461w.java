package gl;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.jvm.internal.Ref;

/* renamed from: gl.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3461w extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Ref.ObjectRef f45668j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f45669k;

    /* renamed from: l, reason: collision with root package name */
    public int f45670l;

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f45669k = obj;
        this.f45670l |= LinearLayoutManager.INVALID_OFFSET;
        return a0.h(null, null, this);
    }
}
