package W2;

/* renamed from: W2.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1030g implements k3.n {

    /* renamed from: a, reason: collision with root package name */
    public final X2.i f17342a;

    /* renamed from: b, reason: collision with root package name */
    public final C2.y f17343b;

    /* renamed from: c, reason: collision with root package name */
    public final C2.y f17344c;

    /* renamed from: d, reason: collision with root package name */
    public final int f17345d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f17346e;

    /* renamed from: f, reason: collision with root package name */
    public final C1034k f17347f;

    /* renamed from: g, reason: collision with root package name */
    public k3.p f17348g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f17349h;

    /* renamed from: i, reason: collision with root package name */
    public volatile long f17350i;

    /* renamed from: j, reason: collision with root package name */
    public volatile int f17351j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f17352k;

    /* renamed from: l, reason: collision with root package name */
    public long f17353l;
    public long m;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public C1030g(l lVar, int i10) {
        char c2;
        X2.i dVar;
        X2.i iVar;
        this.f17345d = i10;
        String str = lVar.f17375c.n;
        str.getClass();
        switch (str.hashCode()) {
            case -1664118616:
                if (str.equals("video/3gpp")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case -1662541442:
                if (str.equals("video/hevc")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case -1606874997:
                if (str.equals("audio/amr-wb")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case -53558318:
                if (str.equals("audio/mp4a-latm")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case 187078296:
                if (str.equals("audio/ac3")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case 187094639:
                if (str.equals("audio/raw")) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            case 1187890754:
                if (str.equals("video/mp4v-es")) {
                    c2 = 6;
                    break;
                }
                c2 = 65535;
                break;
            case 1331836730:
                if (str.equals("video/avc")) {
                    c2 = 7;
                    break;
                }
                c2 = 65535;
                break;
            case 1503095341:
                if (str.equals("audio/3gpp")) {
                    c2 = '\b';
                    break;
                }
                c2 = 65535;
                break;
            case 1504891608:
                if (str.equals("audio/opus")) {
                    c2 = '\t';
                    break;
                }
                c2 = 65535;
                break;
            case 1599127256:
                if (str.equals("video/x-vnd.on2.vp8")) {
                    c2 = '\n';
                    break;
                }
                c2 = 65535;
                break;
            case 1599127257:
                if (str.equals("video/x-vnd.on2.vp9")) {
                    c2 = 11;
                    break;
                }
                c2 = 65535;
                break;
            case 1903231877:
                if (str.equals("audio/g711-alaw")) {
                    c2 = '\f';
                    break;
                }
                c2 = 65535;
                break;
            case 1903589369:
                if (str.equals("audio/g711-mlaw")) {
                    c2 = '\r';
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        switch (c2) {
            case 0:
                dVar = new X2.d(lVar, 0);
                iVar = dVar;
                break;
            case 1:
                dVar = new X2.e(lVar, 1);
                iVar = dVar;
                break;
            case 2:
            case '\b':
                dVar = new X2.c(lVar);
                iVar = dVar;
                break;
            case 3:
                dVar = lVar.f17377e.equals("MP4A-LATM") ? new X2.f(lVar) : new X2.a(lVar);
                iVar = dVar;
                break;
            case 4:
                dVar = new X2.b(lVar);
                iVar = dVar;
                break;
            case 5:
            case '\f':
            case '\r':
                dVar = new X2.j(lVar);
                iVar = dVar;
                break;
            case 6:
                dVar = new X2.g(lVar);
                iVar = dVar;
                break;
            case 7:
                dVar = new X2.e(lVar, 0);
                iVar = dVar;
                break;
            case '\t':
                dVar = new X2.h(lVar);
                iVar = dVar;
                break;
            case '\n':
                dVar = new X2.k(lVar);
                iVar = dVar;
                break;
            case 11:
                dVar = new X2.d(lVar, 1);
                iVar = dVar;
                break;
            default:
                iVar = null;
                break;
        }
        iVar.getClass();
        this.f17342a = iVar;
        this.f17343b = new C2.y(65507);
        this.f17344c = new C2.y();
        this.f17346e = new Object();
        this.f17347f = new C1034k();
        this.f17350i = -9223372036854775807L;
        this.f17351j = -1;
        this.f17353l = -9223372036854775807L;
        this.m = -9223372036854775807L;
    }

    @Override // k3.n
    public final void a(long j10, long j11) {
        synchronized (this.f17346e) {
            try {
                if (!this.f17352k) {
                    this.f17352k = true;
                }
                this.f17353l = j10;
                this.m = j11;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // k3.n
    public final void b(k3.p pVar) {
        this.f17342a.b(pVar, this.f17345d);
        pVar.y();
        pVar.q(new k3.r(-9223372036854775807L));
        this.f17348g = pVar;
    }

    @Override // k3.n
    public final boolean c(k3.o oVar) {
        throw new UnsupportedOperationException("RTP packets are transmitted in a packet stream do not support sniffing.");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00cc  */
    @Override // k3.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int d(k3.o r18, fe.C3304a r19) {
        /*
            Method dump skipped, instructions count: 461
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: W2.C1030g.d(k3.o, fe.a):int");
    }

    @Override // k3.n
    public final void release() {
    }
}
