package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import ci.y0;
import java.util.List;
import y.C5263f;

/* loaded from: classes3.dex */
public final class e extends ContextWrapper {

    /* renamed from: k, reason: collision with root package name */
    public static final a f25491k;

    /* renamed from: a, reason: collision with root package name */
    public final F6.f f25492a;

    /* renamed from: b, reason: collision with root package name */
    public final E6.n f25493b;

    /* renamed from: c, reason: collision with root package name */
    public final V2.f f25494c;

    /* renamed from: d, reason: collision with root package name */
    public final y0 f25495d;

    /* renamed from: e, reason: collision with root package name */
    public final List f25496e;

    /* renamed from: f, reason: collision with root package name */
    public final C5263f f25497f;

    /* renamed from: g, reason: collision with root package name */
    public final E6.o f25498g;

    /* renamed from: h, reason: collision with root package name */
    public final Mf.a f25499h;

    /* renamed from: i, reason: collision with root package name */
    public final int f25500i;

    /* renamed from: j, reason: collision with root package name */
    public U6.f f25501j;

    static {
        a aVar = new a();
        aVar.f25475a = W6.b.f17621a;
        f25491k = aVar;
    }

    public e(Context context, F6.f fVar, R6.p pVar, V2.f fVar2, y0 y0Var, C5263f c5263f, List list, E6.o oVar, Mf.a aVar) {
        super(context.getApplicationContext());
        this.f25492a = fVar;
        this.f25494c = fVar2;
        this.f25495d = y0Var;
        this.f25496e = list;
        this.f25497f = c5263f;
        this.f25498g = oVar;
        this.f25499h = aVar;
        this.f25500i = 4;
        this.f25493b = new E6.n(pVar);
    }

    public final l a() {
        return (l) this.f25493b.get();
    }
}
