package M0;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import z0.C5364b;

/* loaded from: classes3.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final long f10026a;

    /* renamed from: b, reason: collision with root package name */
    public final long f10027b;

    /* renamed from: c, reason: collision with root package name */
    public final long f10028c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f10029d;

    /* renamed from: e, reason: collision with root package name */
    public final float f10030e;

    /* renamed from: f, reason: collision with root package name */
    public final long f10031f;

    /* renamed from: g, reason: collision with root package name */
    public final long f10032g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f10033h;

    /* renamed from: i, reason: collision with root package name */
    public final int f10034i;

    /* renamed from: j, reason: collision with root package name */
    public final long f10035j;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f10036k;

    /* renamed from: l, reason: collision with root package name */
    public final long f10037l;
    public boolean m;
    public boolean n;

    /* renamed from: o, reason: collision with root package name */
    public w f10038o;

    public w(long j10, long j11, long j12, boolean z5, float f6, long j13, long j14, boolean z6, boolean z10, int i10, long j15) {
        this.f10026a = j10;
        this.f10027b = j11;
        this.f10028c = j12;
        this.f10029d = z5;
        this.f10030e = f6;
        this.f10031f = j13;
        this.f10032g = j14;
        this.f10033h = z6;
        this.f10034i = i10;
        this.f10035j = j15;
        this.f10037l = 0L;
        this.m = z10;
        this.n = z10;
    }

    public final void a() {
        w wVar = this.f10038o;
        if (wVar == null) {
            this.m = true;
            this.n = true;
        } else if (wVar != null) {
            wVar.a();
        }
    }

    public final boolean b() {
        w wVar = this.f10038o;
        return wVar != null ? wVar.b() : this.m || this.n;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PointerInputChange(id=");
        sb2.append((Object) ("PointerId(value=" + this.f10026a + ')'));
        sb2.append(", uptimeMillis=");
        sb2.append(this.f10027b);
        sb2.append(", position=");
        sb2.append((Object) C5364b.h(this.f10028c));
        sb2.append(", pressed=");
        sb2.append(this.f10029d);
        sb2.append(", pressure=");
        sb2.append(this.f10030e);
        sb2.append(", previousUptimeMillis=");
        sb2.append(this.f10031f);
        sb2.append(", previousPosition=");
        sb2.append((Object) C5364b.h(this.f10032g));
        sb2.append(", previousPressed=");
        sb2.append(this.f10033h);
        sb2.append(", isConsumed=");
        sb2.append(b());
        sb2.append(", type=");
        int i10 = this.f10034i;
        sb2.append((Object) (i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? "Unknown" : "Eraser" : "Stylus" : "Mouse" : "Touch"));
        sb2.append(", historical=");
        Object obj = this.f10036k;
        if (obj == null) {
            obj = CollectionsKt.emptyList();
        }
        sb2.append(obj);
        sb2.append(",scrollDelta=");
        sb2.append((Object) C5364b.h(this.f10035j));
        sb2.append(')');
        return sb2.toString();
    }

    public w(long j10, long j11, long j12, boolean z5, float f6, long j13, long j14, boolean z6, int i10, ArrayList arrayList, long j15, long j16) {
        this(j10, j11, j12, z5, f6, j13, j14, z6, false, i10, j15);
        this.f10036k = arrayList;
        this.f10037l = j16;
    }
}
