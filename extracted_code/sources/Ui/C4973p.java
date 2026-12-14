package ui;

import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Iterator;

/* renamed from: ui.p, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4973p extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Ci.c f55925j;

    /* renamed from: k, reason: collision with root package name */
    public Iterator f55926k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f55927l;
    public int m;

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f55927l = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return r.b(null, null, this);
    }
}
