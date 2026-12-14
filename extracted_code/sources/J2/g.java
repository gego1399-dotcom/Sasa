package J2;

import A2.j;
import C2.AbstractC0209b;
import E6.m;
import android.content.Context;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.util.Pair;
import c3.C1550C;
import java.util.HashMap;
import java.util.concurrent.Executor;
import z2.C5395v;
import z2.G;
import z2.O;
import z2.P;
import z2.Q;

/* loaded from: classes.dex */
public final class g implements b {

    /* renamed from: A, reason: collision with root package name */
    public int f8169A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f8170B;

    /* renamed from: a, reason: collision with root package name */
    public final Context f8171a;

    /* renamed from: c, reason: collision with root package name */
    public final f f8173c;

    /* renamed from: d, reason: collision with root package name */
    public final PlaybackSession f8174d;

    /* renamed from: j, reason: collision with root package name */
    public String f8180j;

    /* renamed from: k, reason: collision with root package name */
    public PlaybackMetrics.Builder f8181k;

    /* renamed from: l, reason: collision with root package name */
    public int f8182l;

    /* renamed from: o, reason: collision with root package name */
    public G f8183o;

    /* renamed from: p, reason: collision with root package name */
    public m f8184p;

    /* renamed from: q, reason: collision with root package name */
    public m f8185q;

    /* renamed from: r, reason: collision with root package name */
    public m f8186r;

    /* renamed from: s, reason: collision with root package name */
    public androidx.media3.common.b f8187s;

    /* renamed from: t, reason: collision with root package name */
    public androidx.media3.common.b f8188t;
    public androidx.media3.common.b u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f8189v;

    /* renamed from: w, reason: collision with root package name */
    public int f8190w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f8191x;

    /* renamed from: y, reason: collision with root package name */
    public int f8192y;

    /* renamed from: z, reason: collision with root package name */
    public int f8193z;

    /* renamed from: b, reason: collision with root package name */
    public final Executor f8172b = AbstractC0209b.e();

    /* renamed from: f, reason: collision with root package name */
    public final P f8176f = new P();

    /* renamed from: g, reason: collision with root package name */
    public final O f8177g = new O();

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f8179i = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f8178h = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final long f8175e = SystemClock.elapsedRealtime();
    public int m = 0;
    public int n = 0;

    public g(Context context, PlaybackSession playbackSession) {
        this.f8171a = context.getApplicationContext();
        this.f8174d = playbackSession;
        f fVar = new f();
        this.f8173c = fVar;
        fVar.f8165d = this;
    }

    public static g g(Context context) {
        MediaMetricsManager mediaMetricsManager = (MediaMetricsManager) context.getSystemService("media_metrics");
        if (mediaMetricsManager == null) {
            return null;
        }
        return new g(context, mediaMetricsManager.createPlaybackSession());
    }

    public final boolean f(m mVar) {
        String str;
        if (mVar == null) {
            return false;
        }
        String str2 = (String) mVar.f4072c;
        f fVar = this.f8173c;
        synchronized (fVar) {
            str = fVar.f8167f;
        }
        return str2.equals(str);
    }

    public final void h() {
        PlaybackMetrics.Builder builder = this.f8181k;
        if (builder != null && this.f8170B) {
            builder.setAudioUnderrunCount(this.f8169A);
            this.f8181k.setVideoFramesDropped(this.f8192y);
            this.f8181k.setVideoFramesPlayed(this.f8193z);
            Long l10 = (Long) this.f8178h.get(this.f8180j);
            this.f8181k.setNetworkTransferDurationMillis(l10 == null ? 0L : l10.longValue());
            Long l11 = (Long) this.f8179i.get(this.f8180j);
            this.f8181k.setNetworkBytesRead(l11 == null ? 0L : l11.longValue());
            this.f8181k.setStreamSource((l11 == null || l11.longValue() <= 0) ? 0 : 1);
            this.f8172b.execute(new j(10, this, this.f8181k.build()));
        }
        this.f8181k = null;
        this.f8180j = null;
        this.f8169A = 0;
        this.f8192y = 0;
        this.f8193z = 0;
        this.f8187s = null;
        this.f8188t = null;
        this.u = null;
        this.f8170B = false;
    }

    public final LogSessionId i() {
        return this.f8174d.getSessionId();
    }

    public final void j(Q q5, C1550C c1550c) {
        int b7;
        PlaybackMetrics.Builder builder = this.f8181k;
        if (c1550c == null || (b7 = q5.b(c1550c.f23255a)) == -1) {
            return;
        }
        O o3 = this.f8177g;
        int i10 = 0;
        q5.f(b7, o3, false);
        int i11 = o3.f58785c;
        P p10 = this.f8176f;
        q5.n(i11, p10);
        C5395v c5395v = p10.f58794c.f58972b;
        if (c5395v != null) {
            int J10 = C2.P.J(c5395v.f58964a, c5395v.f58965b);
            i10 = J10 != 0 ? J10 != 1 ? J10 != 2 ? 1 : 4 : 5 : 3;
        }
        builder.setStreamType(i10);
        if (p10.m != -9223372036854775807L && !p10.f58802k && !p10.f58800i && !p10.a()) {
            builder.setMediaDurationMillis(C2.P.e0(p10.m));
        }
        builder.setPlaybackType(p10.a() ? 2 : 1);
        this.f8170B = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:164:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0583  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x05ad  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x05b5  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x05cd  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0623  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0651  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x06a1 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x05ba  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x056b  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0571  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0576  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0578  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x057a  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x057c  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x057e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k(z2.M r23, Ae.d r24) {
        /*
            Method dump skipped, instructions count: 1748
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: J2.g.k(z2.M, Ae.d):void");
    }

    public final void l(a aVar, String str) {
        C1550C c1550c = aVar.f8136d;
        if (c1550c == null || !c1550c.b()) {
            h();
            this.f8180j = str;
            this.f8181k = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.9.2");
            j(aVar.f8134b, c1550c);
        }
    }

    public final void m(a aVar, String str) {
        C1550C c1550c = aVar.f8136d;
        if ((c1550c == null || !c1550c.b()) && str.equals(this.f8180j)) {
            h();
        }
        this.f8178h.remove(str);
        this.f8179i.remove(str);
    }

    public final void n(int i10, long j10, androidx.media3.common.b bVar, int i11) {
        int i12;
        TrackChangeEvent.Builder timeSinceCreatedMillis = I1.d.c(i10).setTimeSinceCreatedMillis(j10 - this.f8175e);
        if (bVar != null) {
            timeSinceCreatedMillis.setTrackState(1);
            if (i11 != 1) {
                i12 = 3;
                if (i11 != 2) {
                    i12 = i11 != 3 ? 1 : 4;
                }
            } else {
                i12 = 2;
            }
            timeSinceCreatedMillis.setTrackChangeReason(i12);
            String str = bVar.m;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = bVar.n;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = bVar.f21807k;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i13 = bVar.f21806j;
            if (i13 != -1) {
                timeSinceCreatedMillis.setBitrate(i13);
            }
            int i14 = bVar.u;
            if (i14 != -1) {
                timeSinceCreatedMillis.setWidth(i14);
            }
            int i15 = bVar.f21815v;
            if (i15 != -1) {
                timeSinceCreatedMillis.setHeight(i15);
            }
            int i16 = bVar.f21786F;
            if (i16 != -1) {
                timeSinceCreatedMillis.setChannelCount(i16);
            }
            int i17 = bVar.f21787G;
            if (i17 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i17);
            }
            String str4 = bVar.f21800d;
            if (str4 != null) {
                String str5 = C2.P.f2293a;
                String[] split = str4.split("-", -1);
                Pair create = Pair.create(split[0], split.length >= 2 ? split[1] : null);
                timeSinceCreatedMillis.setLanguage((String) create.first);
                Object obj = create.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f6 = bVar.f21818y;
            if (f6 != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f6);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.f8170B = true;
        this.f8172b.execute(new Aa.c(12, this, timeSinceCreatedMillis.build()));
    }
}
