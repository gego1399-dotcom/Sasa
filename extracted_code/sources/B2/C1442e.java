package b2;

import androidx.recyclerview.widget.LinearLayoutManager;
import java.io.Serializable;
import java.util.Iterator;

/* renamed from: b2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1442e extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Serializable f22726j;

    /* renamed from: k, reason: collision with root package name */
    public Iterator f22727k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f22728l;
    public int m;

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f22728l = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return AbstractC1444g.a(null, null, this);
    }
}
