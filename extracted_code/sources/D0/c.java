package D0;

import A.P;
import A0.C0065i;
import A0.C0067k;
import A0.G;
import A0.H;
import A0.I;
import A0.M;
import android.graphics.Outline;
import android.graphics.RectF;
import android.os.Build;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.Locale;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import q1.InterfaceC4633e;
import q1.q;
import q1.s;
import q1.t;
import y.C5253K;
import y.T;
import z0.C5364b;
import z0.C5365c;
import z0.C5367e;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final e f3058a;

    /* renamed from: f, reason: collision with root package name */
    public Outline f3063f;

    /* renamed from: j, reason: collision with root package name */
    public float f3067j;

    /* renamed from: k, reason: collision with root package name */
    public M f3068k;

    /* renamed from: l, reason: collision with root package name */
    public C0067k f3069l;
    public C0067k m;
    public boolean n;

    /* renamed from: o, reason: collision with root package name */
    public C0.b f3070o;

    /* renamed from: p, reason: collision with root package name */
    public C0065i f3071p;

    /* renamed from: q, reason: collision with root package name */
    public int f3072q;

    /* renamed from: s, reason: collision with root package name */
    public boolean f3074s;

    /* renamed from: t, reason: collision with root package name */
    public long f3075t;
    public long u;

    /* renamed from: v, reason: collision with root package name */
    public long f3076v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f3077w;

    /* renamed from: x, reason: collision with root package name */
    public RectF f3078x;

    /* renamed from: b, reason: collision with root package name */
    public InterfaceC4633e f3059b = C0.c.f2204a;

    /* renamed from: c, reason: collision with root package name */
    public t f3060c = t.f54259a;

    /* renamed from: d, reason: collision with root package name */
    public Function1 f3061d = b.f3055d;

    /* renamed from: e, reason: collision with root package name */
    public final P f3062e = new P(3, this);

    /* renamed from: g, reason: collision with root package name */
    public boolean f3064g = true;

    /* renamed from: h, reason: collision with root package name */
    public long f3065h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f3066i = 9205357640488583168L;

    /* renamed from: r, reason: collision with root package name */
    public final a f3073r = new a();

    static {
        String lowerCase = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        Intrinsics.c(lowerCase, "toLowerCase(...)");
        Intrinsics.areEqual(lowerCase, "robolectric");
    }

    public c(e eVar) {
        this.f3058a = eVar;
        eVar.r(false);
        this.f3075t = 0L;
        this.u = 0L;
        this.f3076v = 9205357640488583168L;
    }

    public final void a() {
        Outline outline;
        if (this.f3064g) {
            boolean z5 = this.f3077w;
            Outline outline2 = null;
            e eVar = this.f3058a;
            if (z5 || eVar.K() > BitmapDescriptorFactory.HUE_RED) {
                C0067k c0067k = this.f3069l;
                if (c0067k != null) {
                    RectF rectF = this.f3078x;
                    if (rectF == null) {
                        rectF = new RectF();
                        this.f3078x = rectF;
                    }
                    boolean z6 = c0067k instanceof C0067k;
                    if (!z6) {
                        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                    }
                    c0067k.f309a.computeBounds(rectF, false);
                    int i10 = Build.VERSION.SDK_INT;
                    if (i10 > 28 || c0067k.f309a.isConvex()) {
                        outline = this.f3063f;
                        if (outline == null) {
                            outline = new Outline();
                            this.f3063f = outline;
                        }
                        if (i10 >= 30) {
                            j.l(outline, c0067k);
                        } else {
                            if (!z6) {
                                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                            }
                            outline.setConvexPath(c0067k.f309a);
                        }
                        this.n = !outline.canClip();
                    } else {
                        Outline outline3 = this.f3063f;
                        if (outline3 != null) {
                            outline3.setEmpty();
                        }
                        this.n = true;
                        outline = null;
                    }
                    this.f3069l = c0067k;
                    if (outline != null) {
                        outline.setAlpha(eVar.getAlpha());
                        outline2 = outline;
                    }
                    eVar.B(outline2, (4294967295L & Math.round(rectF.height())) | (Math.round(rectF.width()) << 32));
                    if (this.n && this.f3077w) {
                        eVar.r(false);
                        eVar.c();
                    } else {
                        eVar.r(this.f3077w);
                    }
                } else {
                    eVar.r(this.f3077w);
                    Outline outline4 = this.f3063f;
                    if (outline4 == null) {
                        outline4 = new Outline();
                        this.f3063f = outline4;
                    }
                    Outline outline5 = outline4;
                    long k10 = s.k(this.u);
                    long j10 = this.f3065h;
                    long j11 = this.f3066i;
                    if (j11 != 9205357640488583168L) {
                        k10 = j11;
                    }
                    int i11 = (int) (j10 >> 32);
                    int i12 = (int) (j10 & 4294967295L);
                    int i13 = (int) (k10 >> 32);
                    outline5.setRoundRect(Math.round(Float.intBitsToFloat(i11)), Math.round(Float.intBitsToFloat(i12)), Math.round(Float.intBitsToFloat(i13) + Float.intBitsToFloat(i11)), Math.round(Float.intBitsToFloat((int) (k10 & 4294967295L)) + Float.intBitsToFloat(i12)), this.f3067j);
                    outline5.setAlpha(eVar.getAlpha());
                    eVar.B(outline5, (4294967295L & Math.round(Float.intBitsToFloat(r15))) | (Math.round(Float.intBitsToFloat(i13)) << 32));
                }
            } else {
                eVar.r(false);
                eVar.B(null, 0L);
            }
        }
        this.f3064g = false;
    }

    public final void b() {
        if (this.f3074s && this.f3072q == 0) {
            a aVar = this.f3073r;
            c cVar = (c) aVar.f3051b;
            if (cVar != null) {
                cVar.e();
                aVar.f3051b = null;
            }
            C5253K c5253k = (C5253K) aVar.f3053d;
            if (c5253k != null) {
                Object[] objArr = c5253k.f57877b;
                long[] jArr = c5253k.f57876a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i10 = 0;
                    while (true) {
                        long j10 = jArr[i10];
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                            for (int i12 = 0; i12 < i11; i12++) {
                                if ((255 & j10) < 128) {
                                    ((c) objArr[(i10 << 3) + i12]).e();
                                }
                                j10 >>= 8;
                            }
                            if (i11 != 8) {
                                break;
                            }
                        }
                        if (i10 == length) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
                c5253k.b();
            }
            this.f3058a.c();
        }
    }

    public final void c(C0.d dVar) {
        a aVar = this.f3073r;
        aVar.f3052c = (c) aVar.f3051b;
        C5253K c5253k = (C5253K) aVar.f3053d;
        if (c5253k != null && c5253k.h()) {
            C5253K c5253k2 = (C5253K) aVar.f3054e;
            if (c5253k2 == null) {
                C5253K c5253k3 = T.f57899a;
                c5253k2 = new C5253K();
                aVar.f3054e = c5253k2;
            }
            c5253k2.k(c5253k);
            c5253k.b();
        }
        aVar.f3050a = true;
        this.f3061d.invoke(dVar);
        aVar.f3050a = false;
        c cVar = (c) aVar.f3052c;
        if (cVar != null) {
            cVar.e();
        }
        C5253K c5253k4 = (C5253K) aVar.f3054e;
        if (c5253k4 == null || !c5253k4.h()) {
            return;
        }
        Object[] objArr = c5253k4.f57877b;
        long[] jArr = c5253k4.f57876a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            ((c) objArr[(i10 << 3) + i12]).e();
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                }
                if (i10 == length) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        c5253k4.b();
    }

    public final M d() {
        M h6;
        M m = this.f3068k;
        C0067k c0067k = this.f3069l;
        if (m != null) {
            return m;
        }
        if (c0067k != null) {
            G g8 = new G(c0067k);
            this.f3068k = g8;
            return g8;
        }
        long k10 = s.k(this.u);
        long j10 = this.f3065h;
        long j11 = this.f3066i;
        if (j11 != 9205357640488583168L) {
            k10 = j11;
        }
        float intBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        float intBitsToFloat3 = Float.intBitsToFloat((int) (k10 >> 32)) + intBitsToFloat;
        float intBitsToFloat4 = Float.intBitsToFloat((int) (k10 & 4294967295L)) + intBitsToFloat2;
        if (this.f3067j > BitmapDescriptorFactory.HUE_RED) {
            h6 = new I(q.c(intBitsToFloat, intBitsToFloat2, intBitsToFloat3, intBitsToFloat4, (Float.floatToRawIntBits(r0) << 32) | (4294967295L & Float.floatToRawIntBits(r0))));
        } else {
            h6 = new H(new C5365c(intBitsToFloat, intBitsToFloat2, intBitsToFloat3, intBitsToFloat4));
        }
        this.f3068k = h6;
        return h6;
    }

    public final void e() {
        this.f3072q--;
        b();
    }

    public final void f(long j10, long j11, float f6) {
        if (C5364b.b(this.f3065h, j10) && C5367e.a(this.f3066i, j11) && this.f3067j == f6 && this.f3069l == null) {
            return;
        }
        this.f3068k = null;
        this.f3069l = null;
        this.f3064g = true;
        this.n = false;
        this.f3065h = j10;
        this.f3066i = j11;
        this.f3067j = f6;
        a();
    }
}
