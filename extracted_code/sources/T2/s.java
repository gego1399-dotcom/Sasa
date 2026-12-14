package T2;

import A.B;
import C2.AbstractC0209b;
import C2.AbstractC0226t;
import C2.P;
import Fi.N;
import I2.AbstractC0483a;
import I2.C0485c;
import I2.C0486d;
import I2.C0487e;
import I2.C0493k;
import I2.L;
import K2.T;
import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.Trace;
import com.huawei.hms.support.api.entity.auth.AuthCode;
import hd.S;
import hd.s0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import k3.AbstractC4011b;
import z2.C5387m;

/* loaded from: classes.dex */
public abstract class s extends AbstractC0483a {

    /* renamed from: u1, reason: collision with root package name */
    public static final byte[] f15573u1 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};

    /* renamed from: A, reason: collision with root package name */
    public final MediaCodec.BufferInfo f15574A;

    /* renamed from: B, reason: collision with root package name */
    public final ArrayDeque f15575B;

    /* renamed from: C, reason: collision with root package name */
    public final T f15576C;

    /* renamed from: D, reason: collision with root package name */
    public final AtomicInteger f15577D;

    /* renamed from: E, reason: collision with root package name */
    public androidx.media3.common.b f15578E;

    /* renamed from: F, reason: collision with root package name */
    public androidx.media3.common.b f15579F;

    /* renamed from: G, reason: collision with root package name */
    public N f15580G;

    /* renamed from: H, reason: collision with root package name */
    public N f15581H;

    /* renamed from: I, reason: collision with root package name */
    public L f15582I;

    /* renamed from: J, reason: collision with root package name */
    public MediaCrypto f15583J;

    /* renamed from: K, reason: collision with root package name */
    public final long f15584K;

    /* renamed from: L, reason: collision with root package name */
    public float f15585L;

    /* renamed from: M, reason: collision with root package name */
    public float f15586M;

    /* renamed from: N, reason: collision with root package name */
    public l f15587N;

    /* renamed from: O, reason: collision with root package name */
    public androidx.media3.common.b f15588O;

    /* renamed from: O0, reason: collision with root package name */
    public long f15589O0;

    /* renamed from: P, reason: collision with root package name */
    public MediaFormat f15590P;

    /* renamed from: P0, reason: collision with root package name */
    public long f15591P0;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f15592Q;

    /* renamed from: Q0, reason: collision with root package name */
    public int f15593Q0;

    /* renamed from: R, reason: collision with root package name */
    public float f15594R;

    /* renamed from: R0, reason: collision with root package name */
    public int f15595R0;

    /* renamed from: S, reason: collision with root package name */
    public ArrayDeque f15596S;

    /* renamed from: S0, reason: collision with root package name */
    public ByteBuffer f15597S0;

    /* renamed from: T, reason: collision with root package name */
    public q f15598T;

    /* renamed from: T0, reason: collision with root package name */
    public boolean f15599T0;

    /* renamed from: U0, reason: collision with root package name */
    public boolean f15600U0;

    /* renamed from: V, reason: collision with root package name */
    public o f15601V;
    public boolean V0;

    /* renamed from: W, reason: collision with root package name */
    public boolean f15602W;

    /* renamed from: W0, reason: collision with root package name */
    public boolean f15603W0;

    /* renamed from: X, reason: collision with root package name */
    public boolean f15604X;

    /* renamed from: X0, reason: collision with root package name */
    public boolean f15605X0;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f15606Y;

    /* renamed from: Y0, reason: collision with root package name */
    public int f15607Y0;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f15608Z;

    /* renamed from: Z0, reason: collision with root package name */
    public int f15609Z0;

    /* renamed from: a1, reason: collision with root package name */
    public int f15610a1;

    /* renamed from: b1, reason: collision with root package name */
    public boolean f15611b1;

    /* renamed from: c1, reason: collision with root package name */
    public boolean f15612c1;

    /* renamed from: d1, reason: collision with root package name */
    public boolean f15613d1;

    /* renamed from: e1, reason: collision with root package name */
    public long f15614e1;

    /* renamed from: f1, reason: collision with root package name */
    public boolean f15615f1;

    /* renamed from: g1, reason: collision with root package name */
    public boolean f15616g1;

    /* renamed from: h1, reason: collision with root package name */
    public boolean f15617h1;

    /* renamed from: i1, reason: collision with root package name */
    public boolean f15618i1;

    /* renamed from: j1, reason: collision with root package name */
    public C0493k f15619j1;

    /* renamed from: k1, reason: collision with root package name */
    public C0486d f15620k1;

    /* renamed from: l1, reason: collision with root package name */
    public r f15621l1;

    /* renamed from: m1, reason: collision with root package name */
    public long f15622m1;

    /* renamed from: n1, reason: collision with root package name */
    public boolean f15623n1;

    /* renamed from: o1, reason: collision with root package name */
    public boolean f15624o1;
    public boolean p1;

    /* renamed from: q1, reason: collision with root package name */
    public long f15625q1;

    /* renamed from: r1, reason: collision with root package name */
    public C0485c f15626r1;

    /* renamed from: s, reason: collision with root package name */
    public final Context f15627s;

    /* renamed from: s1, reason: collision with root package name */
    public C0485c f15628s1;

    /* renamed from: t, reason: collision with root package name */
    public final k f15629t;

    /* renamed from: t1, reason: collision with root package name */
    public S f15630t1;
    public final i u;

    /* renamed from: v, reason: collision with root package name */
    public final float f15631v;

    /* renamed from: w, reason: collision with root package name */
    public final H2.f f15632w;

    /* renamed from: x, reason: collision with root package name */
    public final H2.f f15633x;

    /* renamed from: y, reason: collision with root package name */
    public final H2.f f15634y;

    /* renamed from: z, reason: collision with root package name */
    public final g f15635z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(Context context, int i10, k kVar, float f6) {
        super(i10);
        i iVar = i.f15543b;
        this.f15627s = context.getApplicationContext();
        this.f15629t = kVar;
        this.u = iVar;
        this.f15631v = f6;
        this.f15577D = new AtomicInteger();
        this.f15632w = new H2.f(0);
        this.f15633x = new H2.f(0);
        this.f15634y = new H2.f(2);
        g gVar = new g(2);
        gVar.f15540k = 32;
        this.f15635z = gVar;
        this.f15574A = new MediaCodec.BufferInfo();
        this.f15585L = 1.0f;
        this.f15586M = 1.0f;
        this.f15584K = -9223372036854775807L;
        this.f15575B = new ArrayDeque();
        this.f15621l1 = r.f15567f;
        gVar.m(0);
        gVar.f6104d.order(ByteOrder.nativeOrder());
        T t9 = new T();
        t9.f8944a = A2.p.f573a;
        t9.f8946c = 0;
        t9.f8945b = 2;
        this.f15576C = t9;
        this.f15594R = -1.0f;
        this.f15607Y0 = 0;
        this.f15593Q0 = -1;
        this.f15595R0 = -1;
        this.f15591P0 = -9223372036854775807L;
        this.f15614e1 = -9223372036854775807L;
        this.f15622m1 = -9223372036854775807L;
        this.f15589O0 = -9223372036854775807L;
        this.f15609Z0 = 0;
        this.f15610a1 = 0;
        this.f15620k1 = new C0486d();
        this.p1 = false;
        this.f15625q1 = 0L;
        int i11 = S.f46242c;
        this.f15630t1 = s0.f46331j;
        C0485c c0485c = C0485c.f7171b;
        this.f15626r1 = c0485c;
        this.f15628s1 = c0485c;
    }

    public final boolean A0(androidx.media3.common.b bVar) {
        if (this.f15587N != null && this.f15610a1 != 3 && this.f7142h != 0) {
            float f6 = this.f15586M;
            bVar.getClass();
            androidx.media3.common.b[] bVarArr = this.f7144j;
            bVarArr.getClass();
            float P5 = P(f6, bVar, bVarArr);
            float f10 = this.f15594R;
            if (f10 != P5) {
                if (P5 == -1.0f) {
                    if (this.f15611b1) {
                        this.f15609Z0 = 1;
                        this.f15610a1 = 3;
                        return false;
                    }
                    n0();
                    X();
                    return false;
                }
                if (f10 != -1.0f || P5 > this.f15631v) {
                    Bundle bundle = new Bundle();
                    bundle.putFloat("operating-rate", P5);
                    l lVar = this.f15587N;
                    lVar.getClass();
                    lVar.b(bundle);
                    this.f15594R = P5;
                }
            }
        }
        return true;
    }

    public final void B0() {
        N n = this.f15581H;
        n.getClass();
        if (n.q() instanceof O2.j) {
            try {
                MediaCrypto mediaCrypto = this.f15583J;
                mediaCrypto.getClass();
                mediaCrypto.setMediaDrmSession(null);
            } catch (MediaCryptoException e10) {
                throw g(e10, this.f15578E, false, AuthCode.StatusCode.PERMISSION_EXPIRED);
            }
        }
        s0(this.f15581H);
        this.f15609Z0 = 0;
        this.f15610a1 = 0;
    }

    @Override // I2.AbstractC0483a
    public void C(float f6, float f10) {
        this.f15585L = f6;
        this.f15586M = f10;
        A0(this.f15588O);
    }

    public final void C0(long j10) {
        androidx.media3.common.b bVar = (androidx.media3.common.b) this.f15621l1.f15571d.f(j10);
        if (bVar == null && this.f15623n1 && this.f15590P != null) {
            bVar = (androidx.media3.common.b) this.f15621l1.f15571d.e();
        }
        if (bVar != null) {
            this.f15579F = bVar;
        } else if (!this.f15592Q || this.f15579F == null) {
            return;
        }
        androidx.media3.common.b bVar2 = this.f15579F;
        bVar2.getClass();
        f0(bVar2, this.f15590P);
        this.f15592Q = false;
        this.f15623n1 = false;
    }

    @Override // I2.AbstractC0483a
    public final int D(androidx.media3.common.b bVar) {
        try {
            return z0(this.u, bVar);
        } catch (v e10) {
            throw g(e10, bVar, false, 4002);
        }
    }

    @Override // I2.AbstractC0483a
    public final int E() {
        return 8;
    }

    public final void G(MediaFormat mediaFormat) {
        if (Build.VERSION.SDK_INT >= 29) {
            for (Map.Entry entry : this.f15626r1.f7172a.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value == null) {
                    mediaFormat.setString(str, null);
                } else if (value instanceof Integer) {
                    mediaFormat.setInteger(str, ((Integer) value).intValue());
                } else if (value instanceof Long) {
                    mediaFormat.setLong(str, ((Long) value).longValue());
                } else if (value instanceof Float) {
                    mediaFormat.setFloat(str, ((Float) value).floatValue());
                } else if (value instanceof String) {
                    mediaFormat.setString(str, (String) value);
                } else if (value instanceof ByteBuffer) {
                    mediaFormat.setByteBuffer(str, (ByteBuffer) value);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v5 */
    public final boolean H(long j10, long j11) {
        g gVar;
        int i10;
        int i11;
        int i12;
        P4.y.x(!this.f15616g1);
        g gVar2 = this.f15635z;
        if (gVar2.s()) {
            ByteBuffer byteBuffer = gVar2.f6104d;
            int i13 = this.f15595R0;
            int i14 = gVar2.f15539j;
            long j12 = gVar2.f6106f;
            boolean W5 = W(this.f7146l, gVar2.f15538i);
            boolean b7 = gVar2.b(4);
            androidx.media3.common.b bVar = this.f15579F;
            bVar.getClass();
            gVar = gVar2;
            if (l0(j10, j11, null, byteBuffer, i13, 0, i14, j12, W5, b7, bVar)) {
                h0(gVar.f15538i);
                gVar.k();
            }
        }
        gVar = gVar2;
        if (this.f15615f1) {
            this.f15616g1 = true;
            return false;
        }
        ?? r22 = 0;
        boolean z5 = this.V0;
        H2.f fVar = this.f15634y;
        if (z5) {
            P4.y.x(gVar.r(fVar));
            this.V0 = false;
        }
        if (this.f15603W0) {
            if (gVar.s()) {
                return true;
            }
            this.f15600U0 = false;
            p0();
            this.f15603W0 = false;
            X();
            if (!this.f15600U0) {
                return false;
            }
        }
        P4.y.x(!this.f15615f1);
        io.sentry.internal.debugmeta.b bVar2 = this.f7137c;
        bVar2.D();
        fVar.k();
        while (true) {
            fVar.k();
            int y6 = y(bVar2, fVar, r22);
            if (y6 == -5) {
                e0(bVar2);
                break;
            }
            if (y6 != -4) {
                if (y6 != -3) {
                    throw new IllegalStateException();
                }
                if (l()) {
                    S().f15572e = this.f15614e1;
                }
            } else {
                if (fVar.b(4)) {
                    this.f15615f1 = true;
                    S().f15572e = this.f15614e1;
                    break;
                }
                this.f15614e1 = Math.max(this.f15614e1, fVar.f6106f);
                if (l() || this.f15633x.b(536870912)) {
                    S().f15572e = this.f15614e1;
                }
                byte[] bArr = null;
                if (this.f15617h1) {
                    androidx.media3.common.b bVar3 = this.f15578E;
                    bVar3.getClass();
                    this.f15579F = bVar3;
                    if (Objects.equals(bVar3.n, "audio/opus") && !this.f15579F.f21811q.isEmpty()) {
                        int q5 = AbstractC4011b.q((byte[]) this.f15579F.f21811q.get(r22));
                        C5387m a2 = this.f15579F.a();
                        a2.f58908H = q5;
                        this.f15579F = new androidx.media3.common.b(a2);
                    }
                    f0(this.f15579F, null);
                    this.f15617h1 = r22;
                }
                fVar.p();
                androidx.media3.common.b bVar4 = this.f15579F;
                if (bVar4 != null && Objects.equals(bVar4.n, "audio/opus")) {
                    if (fVar.b(268435456)) {
                        fVar.f6102b = this.f15579F;
                        U(fVar);
                    }
                    if (AbstractC4011b.t(this.f7146l, fVar.f6106f)) {
                        List list = this.f15579F.f21811q;
                        T t9 = this.f15576C;
                        t9.getClass();
                        fVar.f6104d.getClass();
                        if (fVar.f6104d.limit() - fVar.f6104d.position() != 0) {
                            if (t9.f8945b == 2 && (list.size() == 1 || list.size() == 3)) {
                                bArr = (byte[]) list.get(r22);
                            }
                            ByteBuffer byteBuffer2 = fVar.f6104d;
                            int position = byteBuffer2.position();
                            int limit = byteBuffer2.limit();
                            int i15 = limit - position;
                            int i16 = (i15 + 255) / 255;
                            int i17 = i16 + 27 + i15;
                            if (t9.f8945b == 2) {
                                i10 = bArr != null ? bArr.length + 28 : 47;
                                i17 = i10 + 44 + i17;
                            } else {
                                i10 = r22;
                            }
                            if (t9.f8944a.capacity() < i17) {
                                t9.f8944a = ByteBuffer.allocate(i17).order(ByteOrder.LITTLE_ENDIAN);
                            } else {
                                t9.f8944a.clear();
                            }
                            ByteBuffer byteBuffer3 = t9.f8944a;
                            if (t9.f8945b == 2) {
                                if (bArr != null) {
                                    T.a(byteBuffer3, 0L, 0, 1, true);
                                    i12 = limit;
                                    byteBuffer3.put(kc.d.q(bArr.length));
                                    byteBuffer3.put(bArr);
                                    i11 = i10;
                                    byteBuffer3.putInt(22, P.p(byteBuffer3.array(), byteBuffer3.arrayOffset(), bArr.length + 28, 0));
                                    byteBuffer3.position(bArr.length + 28);
                                } else {
                                    i11 = i10;
                                    i12 = limit;
                                    byteBuffer3.put(T.f8942d);
                                }
                                byteBuffer3.put(T.f8943e);
                            } else {
                                i11 = i10;
                                i12 = limit;
                            }
                            int I10 = t9.f8946c + AbstractC4011b.I(byteBuffer2);
                            t9.f8946c = I10;
                            T.a(byteBuffer3, I10, t9.f8945b, i16, false);
                            for (int i18 = 0; i18 < i16; i18++) {
                                if (i15 >= 255) {
                                    byteBuffer3.put((byte) -1);
                                    i15 -= 255;
                                } else {
                                    byteBuffer3.put((byte) i15);
                                    i15 = 0;
                                }
                            }
                            int i19 = i12;
                            while (position < i19) {
                                byteBuffer3.put(byteBuffer2.get(position));
                                position++;
                            }
                            byteBuffer2.position(byteBuffer2.limit());
                            byteBuffer3.flip();
                            if (t9.f8945b == 2) {
                                byteBuffer3.putInt(i11 + 66, P.p(byteBuffer3.array(), byteBuffer3.arrayOffset() + i11 + 44, byteBuffer3.limit() - byteBuffer3.position(), 0));
                            } else {
                                byteBuffer3.putInt(22, P.p(byteBuffer3.array(), byteBuffer3.arrayOffset(), byteBuffer3.limit() - byteBuffer3.position(), 0));
                            }
                            t9.f8945b++;
                            t9.f8944a = byteBuffer3;
                            fVar.k();
                            fVar.m(t9.f8944a.remaining());
                            fVar.f6104d.put(t9.f8944a);
                            fVar.p();
                        }
                    }
                }
                if (gVar.s()) {
                    long j13 = this.f7146l;
                    if (W(j13, gVar.f15538i) != W(j13, fVar.f6106f)) {
                        break;
                    }
                }
                if (!gVar.r(fVar)) {
                    break;
                }
                r22 = 0;
            }
        }
        this.V0 = true;
        if (gVar.s()) {
            gVar.p();
        }
        return gVar.s() || this.f15615f1 || this.f15603W0;
    }

    public abstract C0487e I(o oVar, androidx.media3.common.b bVar, androidx.media3.common.b bVar2);

    public n J(IllegalStateException illegalStateException, o oVar) {
        return new n(illegalStateException, oVar);
    }

    public final boolean K(long j10, long j11) {
        l lVar = this.f15587N;
        lVar.getClass();
        int i10 = this.f15595R0;
        MediaCodec.BufferInfo bufferInfo = this.f15574A;
        if (i10 < 0) {
            int o3 = lVar.o(bufferInfo);
            if (o3 < 0) {
                if (o3 != -2) {
                    if (this.f15608Z && (this.f15615f1 || this.f15609Z0 == 2)) {
                        k0();
                    }
                    long j12 = this.f15589O0;
                    if (j12 != -9223372036854775807L) {
                        long j13 = j12 + 100;
                        this.f7141g.getClass();
                        if (j13 < System.currentTimeMillis()) {
                            k0();
                            return false;
                        }
                    }
                    return false;
                }
                this.f15613d1 = true;
                l lVar2 = this.f15587N;
                lVar2.getClass();
                MediaFormat d7 = lVar2.d();
                if (Build.VERSION.SDK_INT >= 29 && !this.f15630t1.isEmpty()) {
                    C0485c c0485c = new C0485c(C0485c.a(d7, this.f15630t1).f7155a);
                    if (!c0485c.equals(this.f15628s1)) {
                        this.f15628s1 = c0485c;
                        c0(c0485c);
                    }
                }
                this.f15590P = d7;
                this.f15592Q = true;
                return true;
            }
            bufferInfo.presentationTimeUs -= this.f15625q1;
            if (this.f15606Y) {
                this.f15606Y = false;
                lVar.k(o3);
                return true;
            }
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                k0();
                return false;
            }
            this.f15595R0 = o3;
            ByteBuffer p10 = lVar.p(o3);
            this.f15597S0 = p10;
            if (p10 != null) {
                p10.position(bufferInfo.offset);
                this.f15597S0.limit(bufferInfo.offset + bufferInfo.size);
            }
            C0(bufferInfo.presentationTimeUs);
        }
        boolean z5 = this.p1 || bufferInfo.presentationTimeUs < this.f7146l;
        long j14 = this.f15621l1.f15572e;
        boolean z6 = j14 != -9223372036854775807L && j14 <= bufferInfo.presentationTimeUs;
        this.f15599T0 = z6;
        ByteBuffer byteBuffer = this.f15597S0;
        int i11 = this.f15595R0;
        int i12 = bufferInfo.flags;
        long j15 = bufferInfo.presentationTimeUs;
        androidx.media3.common.b bVar = this.f15579F;
        bVar.getClass();
        if (!l0(j10, j11, lVar, byteBuffer, i11, i12, 1, j15, z5, z6, bVar)) {
            return false;
        }
        h0(bufferInfo.presentationTimeUs);
        boolean z10 = (bufferInfo.flags & 4) != 0;
        if (!z10 && this.f15612c1 && this.f15599T0) {
            this.f7141g.getClass();
            this.f15589O0 = System.currentTimeMillis();
        }
        this.f15595R0 = -1;
        this.f15597S0 = null;
        if (!z10) {
            return true;
        }
        k0();
        return false;
    }

    public final boolean L() {
        l lVar = this.f15587N;
        if (lVar != null && this.f15609Z0 != 2 && !this.f15615f1) {
            int i10 = this.f15593Q0;
            H2.f fVar = this.f15633x;
            if (i10 < 0) {
                int n = lVar.n();
                this.f15593Q0 = n;
                if (n >= 0) {
                    fVar.f6104d = lVar.g(n);
                    fVar.k();
                }
            }
            if (this.f15609Z0 == 1) {
                if (!this.f15608Z) {
                    this.f15612c1 = true;
                    lVar.c(this.f15593Q0, 0, 4, 0L);
                    this.f15593Q0 = -1;
                    fVar.f6104d = null;
                }
                this.f15609Z0 = 2;
                return false;
            }
            if (this.f15604X) {
                this.f15604X = false;
                ByteBuffer byteBuffer = fVar.f6104d;
                byteBuffer.getClass();
                byteBuffer.put(f15573u1);
                lVar.c(this.f15593Q0, 38, 0, 0L);
                this.f15593Q0 = -1;
                fVar.f6104d = null;
                this.f15611b1 = true;
                return true;
            }
            if (this.f15607Y0 == 1) {
                int i11 = 0;
                while (true) {
                    androidx.media3.common.b bVar = this.f15588O;
                    bVar.getClass();
                    if (i11 >= bVar.f21811q.size()) {
                        break;
                    }
                    byte[] bArr = (byte[]) this.f15588O.f21811q.get(i11);
                    ByteBuffer byteBuffer2 = fVar.f6104d;
                    byteBuffer2.getClass();
                    byteBuffer2.put(bArr);
                    i11++;
                }
                this.f15607Y0 = 2;
            }
            ByteBuffer byteBuffer3 = fVar.f6104d;
            byteBuffer3.getClass();
            int position = byteBuffer3.position();
            io.sentry.internal.debugmeta.b bVar2 = this.f7137c;
            bVar2.D();
            try {
                lVar.i(new p(0, this, bVar2));
                int i12 = this.f15577D.get();
                if (i12 == -3) {
                    if (l()) {
                        S().f15572e = this.f15614e1;
                        return false;
                    }
                } else {
                    if (i12 == -5) {
                        if (this.f15607Y0 == 2) {
                            fVar.k();
                            this.f15607Y0 = 1;
                        }
                        e0(bVar2);
                        return true;
                    }
                    if (!fVar.b(4)) {
                        if (this.f15611b1 || fVar.b(1)) {
                            long j10 = fVar.f6106f;
                            if (!u0(fVar)) {
                                boolean b7 = fVar.b(1073741824);
                                if (b7) {
                                    H2.b bVar3 = fVar.f6103c;
                                    if (position == 0) {
                                        bVar3.getClass();
                                    } else {
                                        if (bVar3.f6095d == null) {
                                            int[] iArr = new int[1];
                                            bVar3.f6095d = iArr;
                                            bVar3.f6100i.numBytesOfClearData = iArr;
                                        }
                                        int[] iArr2 = bVar3.f6095d;
                                        iArr2[0] = iArr2[0] + position;
                                    }
                                }
                                if (this.f15617h1) {
                                    C2.L l10 = S().f15571d;
                                    androidx.media3.common.b bVar4 = this.f15578E;
                                    bVar4.getClass();
                                    l10.a(j10, bVar4);
                                    this.f15617h1 = false;
                                }
                                this.f15614e1 = Math.max(this.f15614e1, j10);
                                if (l() || fVar.b(536870912)) {
                                    S().f15572e = this.f15614e1;
                                }
                                fVar.p();
                                if (fVar.b(268435456)) {
                                    U(fVar);
                                }
                                if (this.p1) {
                                    long j11 = this.f15614e1;
                                    if (j10 <= j11) {
                                        this.f15625q1 = (j11 - j10) + 1 + this.f15625q1;
                                    }
                                    this.f15614e1 = j10;
                                    this.p1 = false;
                                }
                                j0(fVar);
                                int O6 = O(fVar);
                                long j12 = j10 + this.f15625q1;
                                if (b7) {
                                    lVar.a(this.f15593Q0, fVar.f6103c, j12, O6);
                                } else {
                                    int i13 = this.f15593Q0;
                                    ByteBuffer byteBuffer4 = fVar.f6104d;
                                    byteBuffer4.getClass();
                                    lVar.c(i13, byteBuffer4.limit(), O6, j12);
                                }
                                this.f15593Q0 = -1;
                                fVar.f6104d = null;
                                this.f15611b1 = true;
                                this.f15607Y0 = 0;
                                this.f15620k1.f7175c++;
                                return true;
                            }
                        } else {
                            fVar.k();
                            if (this.f15607Y0 == 2) {
                                this.f15607Y0 = 1;
                                return true;
                            }
                        }
                        return true;
                    }
                    S().f15572e = this.f15614e1;
                    if (this.f15607Y0 == 2) {
                        fVar.k();
                        this.f15607Y0 = 1;
                    }
                    this.f15615f1 = true;
                    if (!this.f15611b1) {
                        k0();
                        return false;
                    }
                    if (!this.f15608Z) {
                        this.f15612c1 = true;
                        lVar.c(this.f15593Q0, 0, 4, 0L);
                        this.f15593Q0 = -1;
                        fVar.f6104d = null;
                        return false;
                    }
                }
            } catch (H2.e e10) {
                a0(e10);
                m0(0);
                M();
                return true;
            }
        }
        return false;
    }

    public final void M() {
        try {
            l lVar = this.f15587N;
            lVar.getClass();
            lVar.flush();
        } finally {
            q0();
        }
    }

    public final List N(boolean z5) {
        androidx.media3.common.b bVar = this.f15578E;
        bVar.getClass();
        i iVar = this.u;
        ArrayList Q7 = Q(iVar, bVar, z5);
        if (!Q7.isEmpty() || !z5) {
            return Q7;
        }
        ArrayList Q10 = Q(iVar, bVar, false);
        if (!Q10.isEmpty()) {
            AbstractC0209b.g("MediaCodecRenderer", "Drm session requires secure decoder for " + bVar.n + ", but no secure decoder available. Trying to proceed with " + Q10 + ".");
        }
        return Q10;
    }

    public int O(H2.f fVar) {
        return 0;
    }

    public abstract float P(float f6, androidx.media3.common.b bVar, androidx.media3.common.b[] bVarArr);

    public abstract ArrayList Q(i iVar, androidx.media3.common.b bVar, boolean z5);

    public long R(long j10, long j11) {
        return super.i(j10, j11);
    }

    public final r S() {
        ArrayDeque arrayDeque = this.f15575B;
        return !arrayDeque.isEmpty() ? (r) arrayDeque.getLast() : this.f15621l1;
    }

    public abstract A8.a T(o oVar, androidx.media3.common.b bVar, MediaCrypto mediaCrypto, float f6);

    public abstract void U(H2.f fVar);

    public final void V(o oVar, MediaCrypto mediaCrypto) {
        this.f15601V = oVar;
        androidx.media3.common.b bVar = this.f15578E;
        bVar.getClass();
        String str = oVar.f15548a;
        float f6 = this.f15586M;
        androidx.media3.common.b[] bVarArr = this.f7144j;
        bVarArr.getClass();
        float P5 = P(f6, bVar, bVarArr);
        if (P5 <= this.f15631v) {
            P5 = -1.0f;
        }
        this.f7141g.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        A8.a T7 = T(oVar, bVar, mediaCrypto, P5);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            J2.i iVar = this.f7140f;
            iVar.getClass();
            AbstractC0226t.l(T7, iVar);
        }
        try {
            Trace.beginSection("createCodec:" + str);
            l a2 = this.f15629t.a(T7);
            this.f15587N = a2;
            a2.j(new P2.u(14, this));
            Trace.endSection();
            this.f7141g.getClass();
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (!oVar.e(this.f15627s, bVar)) {
                String c2 = androidx.media3.common.b.c(bVar);
                Locale locale = Locale.US;
                AbstractC0209b.g("MediaCodecRenderer", B.o("Format exceeds selected codec's capabilities [", c2, ", ", str, "]"));
            }
            this.f15594R = P5;
            this.f15588O = bVar;
            boolean z5 = false;
            this.f15602W = i10 == 29 && "c2.android.aac.decoder".equals(str);
            String str2 = oVar.f15548a;
            if ((i10 <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str2) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str2) || "OMX.bcm.vdec.avc.tunnel".equals(str2) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str2) || "OMX.bcm.vdec.hevc.tunnel".equals(str2) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str2))) || ("Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && oVar.f15553f)) {
                z5 = true;
            }
            this.f15608Z = z5;
            this.f15587N.getClass();
            if (this.f7142h == 2) {
                this.f7141g.getClass();
                this.f15591P0 = SystemClock.elapsedRealtime() + 1000;
            }
            this.f15620k1.f7173a++;
            long j10 = elapsedRealtime2 - elapsedRealtime;
            if (i10 >= 31 && !this.f15630t1.isEmpty()) {
                l lVar = this.f15587N;
                lVar.getClass();
                lVar.q(new ArrayList(this.f15630t1));
            }
            b0(str, elapsedRealtime2, j10);
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final boolean W(long j10, long j11) {
        if (j11 >= j10) {
            return false;
        }
        androidx.media3.common.b bVar = this.f15579F;
        return (bVar != null && Objects.equals(bVar.n, "audio/opus") && AbstractC4011b.t(j10, j11)) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0073, code lost:
    
        if (r7 != 4) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008c, code lost:
    
        if (r2.t() != null) goto L76;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X() {
        /*
            Method dump skipped, instructions count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: T2.s.X():void");
    }

    public final void Y(MediaCrypto mediaCrypto, boolean z5) {
        androidx.media3.common.b bVar = this.f15578E;
        bVar.getClass();
        if (this.f15596S == null) {
            try {
                List N4 = N(z5);
                this.f15596S = new ArrayDeque();
                ArrayList arrayList = (ArrayList) N4;
                if (!arrayList.isEmpty()) {
                    this.f15596S.add((o) arrayList.get(0));
                }
                this.f15598T = null;
            } catch (v e10) {
                throw new q(bVar, e10, z5, -49998);
            }
        }
        if (this.f15596S.isEmpty()) {
            throw new q(bVar, (v) null, z5, -49999);
        }
        ArrayDeque arrayDeque = this.f15596S;
        arrayDeque.getClass();
        while (this.f15587N == null) {
            o oVar = (o) arrayDeque.peekFirst();
            oVar.getClass();
            if (!Z(bVar) || !w0(oVar)) {
                return;
            }
            try {
                V(oVar, mediaCrypto);
            } catch (Exception e11) {
                AbstractC0209b.h("MediaCodecRenderer", "Failed to initialize decoder: " + oVar, e11);
                arrayDeque.removeFirst();
                q qVar = new q(bVar, e11, z5, oVar);
                a0(qVar);
                if (this.f15598T == null) {
                    this.f15598T = qVar;
                } else {
                    this.f15598T = q.a(this.f15598T);
                }
                if (arrayDeque.isEmpty()) {
                    throw this.f15598T;
                }
            }
        }
        this.f15596S = null;
    }

    public boolean Z(androidx.media3.common.b bVar) {
        return true;
    }

    public abstract void a0(Exception exc);

    @Override // I2.AbstractC0483a, I2.o0
    public void b(int i10, Object obj) {
        int i11;
        if (i10 == 11) {
            L l10 = (L) obj;
            l10.getClass();
            this.f15582I = l10;
            return;
        }
        if (i10 != 21) {
            if (i10 == 22 && (i11 = Build.VERSION.SDK_INT) >= 29) {
                obj.getClass();
                S s6 = (S) obj;
                if (this.f15630t1.equals(s6)) {
                    return;
                }
                if (i11 >= 31) {
                    HashSet hashSet = new HashSet(s6);
                    HashSet hashSet2 = new HashSet();
                    cc.i it = this.f15630t1.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        if (!hashSet.remove(str)) {
                            hashSet2.add(str);
                        }
                    }
                    l lVar = this.f15587N;
                    if (lVar != null) {
                        if (!hashSet2.isEmpty()) {
                            lVar.r(new ArrayList(hashSet2));
                        }
                        if (!hashSet.isEmpty()) {
                            lVar.q(new ArrayList(hashSet));
                        }
                    }
                }
                this.f15630t1 = s6;
                return;
            }
            return;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            obj.getClass();
            C0485c c0485c = (C0485c) obj;
            this.f15626r1 = c0485c;
            l lVar2 = this.f15587N;
            if (lVar2 != null) {
                Bundle bundle = new Bundle();
                for (Map.Entry entry : c0485c.f7172a.entrySet()) {
                    String str2 = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value != null) {
                        if (value instanceof Integer) {
                            bundle.putInt(str2, ((Integer) value).intValue());
                        } else if (value instanceof Long) {
                            bundle.putLong(str2, ((Long) value).longValue());
                        } else if (value instanceof Float) {
                            bundle.putFloat(str2, ((Float) value).floatValue());
                        } else if (value instanceof String) {
                            bundle.putString(str2, (String) value);
                        } else if (value instanceof ByteBuffer) {
                            ByteBuffer byteBuffer = (ByteBuffer) value;
                            byte[] bArr = new byte[byteBuffer.remaining()];
                            byteBuffer.duplicate().get(bArr);
                            bundle.putByteArray(str2, bArr);
                        }
                    }
                }
                lVar2.b(bundle);
            }
        }
    }

    public abstract void b0(String str, long j10, long j11);

    public abstract void c0(C0485c c0485c);

    public abstract void d0(String str);

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d9, code lost:
    
        if (r4.B(r2) != false) goto L111;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public I2.C0487e e0(io.sentry.internal.debugmeta.b r13) {
        /*
            Method dump skipped, instructions count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: T2.s.e0(io.sentry.internal.debugmeta.b):I2.e");
    }

    public abstract void f0(androidx.media3.common.b bVar, MediaFormat mediaFormat);

    public void g0() {
    }

    public void h0(long j10) {
        this.f15622m1 = j10;
        while (true) {
            ArrayDeque arrayDeque = this.f15575B;
            if (arrayDeque.isEmpty() || j10 < ((r) arrayDeque.peek()).f15568a) {
                return;
            }
            r rVar = (r) arrayDeque.poll();
            rVar.getClass();
            t0(rVar);
            i0();
        }
    }

    @Override // I2.AbstractC0483a
    public final long i(long j10, long j11) {
        return R(j10, j11);
    }

    public abstract void i0();

    public void j0(H2.f fVar) {
    }

    public final void k0() {
        int i10 = this.f15610a1;
        if (i10 == 1) {
            M();
            return;
        }
        if (i10 == 2) {
            M();
            B0();
        } else if (i10 != 3) {
            this.f15616g1 = true;
            o0();
        } else {
            n0();
            X();
        }
    }

    public abstract boolean l0(long j10, long j11, l lVar, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z5, boolean z6, androidx.media3.common.b bVar);

    public final boolean m0(int i10) {
        io.sentry.internal.debugmeta.b bVar = this.f7137c;
        bVar.D();
        H2.f fVar = this.f15632w;
        fVar.k();
        int y6 = y(bVar, fVar, i10 | 4);
        if (y6 == -5) {
            e0(bVar);
            return true;
        }
        if (y6 != -4 || !fVar.b(4)) {
            return false;
        }
        this.f15615f1 = true;
        k0();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n0() {
        try {
            l lVar = this.f15587N;
            if (lVar != null) {
                lVar.release();
                this.f15620k1.f7174b++;
                o oVar = this.f15601V;
                oVar.getClass();
                d0(oVar.f15548a);
            }
            this.f15587N = null;
            try {
                MediaCrypto mediaCrypto = this.f15583J;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
            }
        } catch (Throwable th2) {
            this.f15587N = null;
            try {
                MediaCrypto mediaCrypto2 = this.f15583J;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th2;
            } finally {
            }
        }
    }

    public abstract void o0();

    @Override // I2.AbstractC0483a
    public void p() {
        this.f15578E = null;
        t0(r.f15567f);
        this.f15575B.clear();
        if (this.f15600U0) {
            this.f15600U0 = false;
            p0();
        } else {
            if (this.f15587N == null) {
                return;
            }
            if (x0()) {
                n0();
            } else if (v0()) {
                M();
            } else {
                this.p1 = true;
            }
        }
    }

    public final void p0() {
        this.f15614e1 = -9223372036854775807L;
        S().f15572e = -9223372036854775807L;
        this.f15622m1 = -9223372036854775807L;
        this.f15603W0 = false;
        this.f15635z.k();
        this.f15634y.k();
        this.V0 = false;
        T t9 = this.f15576C;
        t9.getClass();
        t9.f8944a = A2.p.f573a;
        t9.f8946c = 0;
        t9.f8945b = 2;
    }

    public void q0() {
        this.f15593Q0 = -1;
        this.f15633x.f6104d = null;
        this.f15595R0 = -1;
        this.f15597S0 = null;
        this.f15614e1 = -9223372036854775807L;
        S().f15572e = -9223372036854775807L;
        this.f15622m1 = -9223372036854775807L;
        this.f15591P0 = -9223372036854775807L;
        this.f15612c1 = false;
        this.f15589O0 = -9223372036854775807L;
        this.f15611b1 = false;
        this.f15604X = false;
        this.f15606Y = false;
        this.f15599T0 = false;
        this.f15609Z0 = 0;
        this.f15610a1 = 0;
        this.f15607Y0 = this.f15605X0 ? 1 : 0;
        this.p1 = false;
        this.f15625q1 = 0L;
    }

    @Override // I2.AbstractC0483a
    public void r(long j10, boolean z5, boolean z6) {
        ArrayDeque arrayDeque = this.f15575B;
        if (!arrayDeque.isEmpty()) {
            this.f15621l1 = (r) arrayDeque.getLast();
        }
        arrayDeque.clear();
        if (z6) {
            this.f15615f1 = false;
            this.f15616g1 = false;
            this.f15618i1 = false;
            if (this.f15600U0) {
                p0();
            } else if (this.f15587N != null) {
                if (x0()) {
                    n0();
                    X();
                } else if (v0()) {
                    M();
                } else {
                    this.p1 = true;
                }
            }
            if (this.f15621l1.f15571d.h() > 0) {
                this.f15617h1 = true;
            }
            this.f15621l1.f15571d.b();
        }
    }

    public final void r0() {
        q0();
        this.f15619j1 = null;
        this.f15596S = null;
        this.f15601V = null;
        this.f15588O = null;
        this.f15590P = null;
        this.f15592Q = false;
        this.f15613d1 = false;
        this.f15594R = -1.0f;
        this.f15602W = false;
        this.f15608Z = false;
        this.f15605X0 = false;
        this.f15607Y0 = 0;
    }

    public final void s0(N n) {
        N.z(this.f15580G, n);
        this.f15580G = n;
    }

    public final void t0(r rVar) {
        this.f15621l1 = rVar;
        if (rVar.f15570c != -9223372036854775807L) {
            this.f15623n1 = true;
            g0();
        }
    }

    public boolean u0(H2.f fVar) {
        return false;
    }

    public boolean v0() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        if (r4 >= r0) goto L16;
     */
    @Override // I2.AbstractC0483a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void w(androidx.media3.common.b[] r12, long r13, long r15, c3.C1550C r17) {
        /*
            r11 = this;
            T2.r r12 = r11.f15621l1
            long r0 = r12.f15570c
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r12 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r12 != 0) goto L24
            T2.r r4 = new T2.r
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = r13
            r9 = r15
            r4.<init>(r5, r7, r9)
            r11.t0(r4)
            boolean r12 = r11.f15624o1
            if (r12 == 0) goto L56
            r11.i0()
            return
        L24:
            java.util.ArrayDeque r12 = r11.f15575B
            boolean r0 = r12.isEmpty()
            if (r0 == 0) goto L57
            long r0 = r11.f15614e1
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L3c
            long r4 = r11.f15622m1
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 == 0) goto L57
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto L57
        L3c:
            T2.r r4 = new T2.r
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = r13
            r9 = r15
            r4.<init>(r5, r7, r9)
            r11.t0(r4)
            T2.r r12 = r11.f15621l1
            long r12 = r12.f15570c
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 == 0) goto L56
            r11.i0()
        L56:
            return
        L57:
            T2.r r0 = new T2.r
            long r1 = r11.f15614e1
            r3 = r13
            r5 = r15
            r0.<init>(r1, r3, r5)
            r12.add(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: T2.s.w(androidx.media3.common.b[], long, long, c3.C):void");
    }

    public boolean w0(o oVar) {
        return true;
    }

    public boolean x0() {
        int i10 = this.f15610a1;
        if (i10 == 3 || (this.f15602W && !this.f15613d1)) {
            return true;
        }
        if (i10 != 2) {
            return false;
        }
        try {
            B0();
            return false;
        } catch (C0493k e10) {
            AbstractC0209b.h("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e10);
            return true;
        }
    }

    public boolean y0(androidx.media3.common.b bVar) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0078 A[LOOP:1: B:33:0x0053->B:42:0x0078, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0079 A[EDGE_INSN: B:43:0x0079->B:44:? BREAK  A[LOOP:1: B:33:0x0053->B:42:0x0078], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0099 A[LOOP:2: B:45:0x0079->B:54:0x0099, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009a A[EDGE_INSN: B:55:0x009a->B:56:0x009a BREAK  A[LOOP:2: B:45:0x0079->B:54:0x0099], SYNTHETIC] */
    @Override // I2.AbstractC0483a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void z(long r12, long r14) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: T2.s.z(long, long):void");
    }

    public abstract int z0(i iVar, androidx.media3.common.b bVar);
}
