package ji;

import C2.U;
import I2.I;
import androidx.media3.exoplayer.ExoPlayer;
import f3.C3268i;
import f3.C3269j;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import java.util.ArrayList;
import java.util.Iterator;
import z2.C5379e;
import z2.C5398y;
import z2.T;
import z2.X;
import z2.Y;

/* renamed from: ji.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3945A implements InterfaceC3949E {

    /* renamed from: b, reason: collision with root package name */
    public final C3946B f50069b;

    /* renamed from: c, reason: collision with root package name */
    public final TextureRegistry$SurfaceProducer f50070c;

    /* renamed from: d, reason: collision with root package name */
    public Ca.c f50071d;

    /* renamed from: e, reason: collision with root package name */
    public final ExoPlayer f50072e;

    /* renamed from: f, reason: collision with root package name */
    public final f3.q f50073f;

    public AbstractC3945A(C3946B c3946b, C5398y c5398y, U u, TextureRegistry$SurfaceProducer textureRegistry$SurfaceProducer, z zVar) {
        this.f50069b = c3946b;
        this.f50070c = textureRegistry$SurfaceProducer;
        I i10 = zVar.get();
        this.f50072e = i10;
        i10.m0();
        f3.v vVar = i10.f6993j;
        if (vVar instanceof f3.q) {
            i10.m0();
            this.f50073f = (f3.q) vVar;
        }
        i10.z(c5398y);
        i10.S();
        i10.n.a(a(i10, textureRegistry$SurfaceProducer));
        i10.X(new C5379e(3), !u.f2317a);
    }

    public abstract h a(ExoPlayer exoPlayer, TextureRegistry$SurfaceProducer textureRegistry$SurfaceProducer);

    public void b() {
        Ca.c cVar = this.f50071d;
        if (cVar != null) {
            Sh.f fVar = (Sh.f) cVar.f2649c;
            String str = (String) cVar.f2648b;
            InterfaceC3949E.f50079a.getClass();
            C3948D.b(fVar, null, str);
        }
        ((I) this.f50072e).T();
    }

    public final o c() {
        String str;
        Long l10;
        Long l11;
        ArrayList arrayList = new ArrayList();
        Y currentTracks = ((I) this.f50072e).getCurrentTracks();
        int i10 = 0;
        while (i10 < currentTracks.f58861a.size()) {
            X x10 = (X) currentTracks.f58861a.get(i10);
            if (x10.c() == 1) {
                int i11 = 0;
                while (i11 < x10.f58855a) {
                    androidx.media3.common.b b7 = x10.b(i11);
                    boolean e10 = x10.e(i11);
                    long j10 = i10;
                    long j11 = i11;
                    String str2 = b7.f21798b;
                    String str3 = b7.f21800d;
                    int i12 = b7.f21806j;
                    Y y6 = currentTracks;
                    Long valueOf = i12 != -1 ? Long.valueOf(i12) : null;
                    int i13 = b7.f21787G;
                    int i14 = i10;
                    Long valueOf2 = i13 != -1 ? Long.valueOf(i13) : null;
                    int i15 = b7.f21786F;
                    Long valueOf3 = i15 != -1 ? Long.valueOf(i15) : null;
                    String str4 = b7.f21807k;
                    if (str4 != null) {
                        str = str4;
                        l11 = valueOf;
                        l10 = valueOf2;
                    } else {
                        str = null;
                        l10 = valueOf2;
                        l11 = valueOf;
                    }
                    arrayList.add(new C3957g(j10, j11, str2, str3, e10, l11, l10, valueOf3, str));
                    i11++;
                    currentTracks = y6;
                    i10 = i14;
                }
            }
            i10++;
            currentTracks = currentTracks;
        }
        return new o(arrayList);
    }

    public final void d(long j10, long j11) {
        int i10;
        f3.q qVar = this.f50073f;
        if (qVar == null) {
            throw new IllegalStateException("Cannot select audio track: track selector is null");
        }
        Y currentTracks = ((I) this.f50072e).getCurrentTracks();
        if (j10 < 0 || j10 >= currentTracks.f58861a.size()) {
            StringBuilder n = j0.f.n("Cannot select audio track: groupIndex ", j10, " is out of bounds (available groups: ");
            n.append(currentTracks.f58861a.size());
            n.append(")");
            throw new IllegalArgumentException(n.toString());
        }
        X x10 = (X) currentTracks.f58861a.get((int) j10);
        int c2 = x10.c();
        int i11 = x10.f58855a;
        if (c2 != 1) {
            StringBuilder n3 = j0.f.n("Cannot select audio track: group at index ", j10, " is not an audio track (type: ");
            n3.append(x10.c());
            n3.append(")");
            throw new IllegalArgumentException(n3.toString());
        }
        if (j11 < 0 || (i10 = (int) j11) >= i11) {
            throw new IllegalArgumentException("Cannot select audio track: trackIndex " + j11 + " is out of bounds (available tracks in group: " + i11 + ")");
        }
        T t9 = new T(x10.a(), i10);
        C3269j g8 = qVar.g();
        g8.getClass();
        C3268i c3268i = new C3268i(g8);
        int a2 = t9.a();
        Iterator it = c3268i.f58833v.values().iterator();
        while (it.hasNext()) {
            if (((T) it.next()).a() == a2) {
                it.remove();
            }
        }
        c3268i.f58833v.put(t9.f58812a, t9);
        qVar.c(new C3269j(c3268i));
    }
}
