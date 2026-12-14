package i3;

import C2.I;
import C2.K;
import C2.L;
import C2.P;
import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import com.google.firebase.messaging.ExecutorC2638h;
import hd.J;
import hd.l0;
import java.util.concurrent.CopyOnWriteArraySet;
import z2.C5387m;

/* loaded from: classes3.dex */
public final class s {

    /* renamed from: r, reason: collision with root package name */
    public static final ExecutorC2638h f46786r = new ExecutorC2638h(1);

    /* renamed from: a, reason: collision with root package name */
    public final Context f46787a;

    /* renamed from: b, reason: collision with root package name */
    public final q f46788b;

    /* renamed from: c, reason: collision with root package name */
    public final SparseArray f46789c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f46790d;

    /* renamed from: e, reason: collision with root package name */
    public final C3667c f46791e;

    /* renamed from: f, reason: collision with root package name */
    public final I f46792f;

    /* renamed from: g, reason: collision with root package name */
    public final CopyOnWriteArraySet f46793g;

    /* renamed from: h, reason: collision with root package name */
    public final long f46794h;

    /* renamed from: i, reason: collision with root package name */
    public final v f46795i;

    /* renamed from: j, reason: collision with root package name */
    public L f46796j = new L();

    /* renamed from: k, reason: collision with root package name */
    public K f46797k;

    /* renamed from: l, reason: collision with root package name */
    public Pair f46798l;
    public int m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public long f46799o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f46800p;

    /* renamed from: q, reason: collision with root package name */
    public int f46801q;

    public s(m mVar) {
        this.f46787a = mVar.f46770a;
        q qVar = mVar.f46772c;
        qVar.getClass();
        this.f46788b = qVar;
        this.f46789c = new SparseArray();
        hd.F f6 = J.f46228b;
        l0 l0Var = l0.f46302e;
        this.f46790d = mVar.f46773d;
        I i10 = mVar.f46774e;
        this.f46792f = i10;
        long j10 = mVar.f46776g;
        this.f46794h = j10 != -9223372036854775807L ? -j10 : -9223372036854775807L;
        v vVar = mVar.f46777h;
        this.f46795i = vVar;
        this.f46791e = new C3667c(mVar.f46771b, vVar, i10);
        this.f46793g = new CopyOnWriteArraySet();
        new C5387m().a();
        this.f46799o = -9223372036854775807L;
        this.f46801q = -1;
        this.n = 0;
    }

    public final InterfaceC3664H a() {
        SparseArray sparseArray = this.f46789c;
        if (P.l(0, sparseArray)) {
            return (InterfaceC3664H) sparseArray.get(0);
        }
        n nVar = new n(this, this.f46787a);
        this.f46793g.add(nVar);
        sparseArray.put(0, nVar);
        return nVar;
    }

    public final void b() {
        if (1 < this.f46801q) {
            return;
        }
        this.f46801q = 1;
    }
}
