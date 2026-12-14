package tg;

/* loaded from: classes4.dex */
public final class f implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f55207a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f55208b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f55209c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f55210d;

    public f(h hVar, String str, String str2, Object obj) {
        this.f55210d = hVar;
        this.f55207a = str;
        this.f55208b = str2;
        this.f55209c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f55210d.f55212a.error(this.f55207a, this.f55208b, this.f55209c);
    }
}
