package ui;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: ui.o, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4972o extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f55923j;

    /* renamed from: k, reason: collision with root package name */
    public int f55924k;

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f55923j = obj;
        this.f55924k |= LinearLayoutManager.INVALID_OFFSET;
        return r.a(null, null, null, this);
    }
}
