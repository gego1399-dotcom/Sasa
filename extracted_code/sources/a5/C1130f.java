package a5;

import android.graphics.Bitmap;
import androidx.recyclerview.widget.LinearLayoutManager;
import j5.j;
import j5.p;

/* renamed from: a5.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1130f extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public g f19820j;

    /* renamed from: k, reason: collision with root package name */
    public p f19821k;

    /* renamed from: l, reason: collision with root package name */
    public j f19822l;
    public C1127c m;
    public Bitmap n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f19823o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ g f19824p;

    /* renamed from: q, reason: collision with root package name */
    public int f19825q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1130f(g gVar, Cj.c cVar) {
        super(cVar);
        this.f19824p = gVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f19823o = obj;
        this.f19825q |= LinearLayoutManager.INVALID_OFFSET;
        return g.a(this.f19824p, null, this);
    }
}
