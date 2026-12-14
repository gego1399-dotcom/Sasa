package io.ktor.utils.io;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* renamed from: io.ktor.utils.io.j, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3787j extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f47683j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C3790m f47684k;

    /* renamed from: l, reason: collision with root package name */
    public int f47685l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3787j(C3790m c3790m, Continuation continuation) {
        super(continuation);
        this.f47684k = c3790m;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f47683j = obj;
        this.f47685l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f47684k.i(this);
    }
}
