package fh;

import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class o extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public String f44760j;

    /* renamed from: k, reason: collision with root package name */
    public LinkedHashMap f44761k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f44762l;
    public int m;

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f44762l = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return p.e(null, null, this);
    }
}
