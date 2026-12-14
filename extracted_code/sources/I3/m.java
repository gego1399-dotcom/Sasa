package i3;

import C2.I;
import android.content.Context;
import android.util.Range;

/* loaded from: classes3.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final Context f46770a;

    /* renamed from: b, reason: collision with root package name */
    public final u f46771b;

    /* renamed from: c, reason: collision with root package name */
    public q f46772c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f46773d;

    /* renamed from: e, reason: collision with root package name */
    public I f46774e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f46775f;

    /* renamed from: g, reason: collision with root package name */
    public long f46776g = 15000;

    /* renamed from: h, reason: collision with root package name */
    public final v f46777h;

    public m(Context context, u uVar) {
        this.f46770a = context.getApplicationContext();
        this.f46771b = uVar;
        v vVar = new v();
        Range range = new Range(Double.valueOf(0.0d), Double.valueOf(1.0d / 1.0f));
        vVar.f46817d = range;
        vVar.f46816c = ((Double) range.getUpper()).doubleValue();
        vVar.f46814a = -9223372036854775807L;
        vVar.f46815b = -9223372036854775807L;
        this.f46777h = vVar;
        this.f46774e = I.f2278a;
    }

    public final s a() {
        P4.y.x(!this.f46775f);
        if (this.f46772c == null) {
            this.f46772c = new q();
        }
        s sVar = new s(this);
        this.f46775f = true;
        return sVar;
    }

    public final void b(long j10) {
        this.f46776g = j10;
    }

    public final void c(I i10) {
        this.f46774e = i10;
    }

    public final void d() {
        this.f46773d = true;
    }
}
