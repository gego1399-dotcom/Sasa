package dc;

import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes3.dex */
public final class o1 extends j1 {

    /* renamed from: e, reason: collision with root package name */
    public static final o1 f42194e = new o1("BREAK");

    /* renamed from: f, reason: collision with root package name */
    public static final o1 f42195f = new o1("CONTINUE");

    /* renamed from: g, reason: collision with root package name */
    public static final o1 f42196g = new o1("NULL");

    /* renamed from: h, reason: collision with root package name */
    public static final o1 f42197h = new o1("UNDEFINED");

    /* renamed from: b, reason: collision with root package name */
    public final String f42198b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f42199c;

    /* renamed from: d, reason: collision with root package name */
    public final j1 f42200d;

    public o1(j1 j1Var) {
        Preconditions.checkNotNull(j1Var);
        this.f42198b = "RETURN";
        this.f42199c = true;
        this.f42200d = j1Var;
    }

    @Override // dc.j1
    public final /* synthetic */ Object a() {
        return this.f42200d;
    }

    @Override // dc.j1
    public final String toString() {
        return this.f42198b;
    }

    public o1(String str) {
        this.f42198b = str;
        this.f42199c = false;
        this.f42200d = null;
    }
}
