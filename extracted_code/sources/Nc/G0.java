package nc;

/* loaded from: classes.dex */
public final class G0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f52312a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f52313b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f52314c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f52315d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ O0 f52316e;

    public G0(O0 o02, String str, String str2, Object obj, long j10) {
        this.f52312a = str;
        this.f52313b = str2;
        this.f52314c = obj;
        this.f52315d = j10;
        this.f52316e = o02;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f52314c;
        this.f52316e.M(this.f52315d, obj, this.f52312a, this.f52313b);
    }
}
