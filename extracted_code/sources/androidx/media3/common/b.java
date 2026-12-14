package androidx.media3.common;

import A.B;
import A2.k;
import C2.P;
import P4.y;
import Rh.C;
import android.text.TextUtils;
import com.huawei.hms.flutter.map.constants.Param;
import hd.J;
import j0.f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import kd.AbstractC4035c;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import z2.AbstractC5381g;
import z2.C5382h;
import z2.C5387m;
import z2.C5389o;
import z2.D;
import z2.E;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: A, reason: collision with root package name */
    public final float f21781A;

    /* renamed from: B, reason: collision with root package name */
    public final byte[] f21782B;

    /* renamed from: C, reason: collision with root package name */
    public final int f21783C;

    /* renamed from: D, reason: collision with root package name */
    public final C5382h f21784D;

    /* renamed from: E, reason: collision with root package name */
    public final int f21785E;

    /* renamed from: F, reason: collision with root package name */
    public final int f21786F;

    /* renamed from: G, reason: collision with root package name */
    public final int f21787G;

    /* renamed from: H, reason: collision with root package name */
    public final int f21788H;

    /* renamed from: I, reason: collision with root package name */
    public final int f21789I;

    /* renamed from: J, reason: collision with root package name */
    public final int f21790J;

    /* renamed from: K, reason: collision with root package name */
    public final int f21791K;

    /* renamed from: L, reason: collision with root package name */
    public final int f21792L;

    /* renamed from: M, reason: collision with root package name */
    public final int f21793M;

    /* renamed from: N, reason: collision with root package name */
    public final int f21794N;

    /* renamed from: O, reason: collision with root package name */
    public final int f21795O;

    /* renamed from: P, reason: collision with root package name */
    public int f21796P;

    /* renamed from: a, reason: collision with root package name */
    public final String f21797a;

    /* renamed from: b, reason: collision with root package name */
    public final String f21798b;

    /* renamed from: c, reason: collision with root package name */
    public final J f21799c;

    /* renamed from: d, reason: collision with root package name */
    public final String f21800d;

    /* renamed from: e, reason: collision with root package name */
    public final int f21801e;

    /* renamed from: f, reason: collision with root package name */
    public final int f21802f;

    /* renamed from: g, reason: collision with root package name */
    public final int f21803g;

    /* renamed from: h, reason: collision with root package name */
    public final int f21804h;

    /* renamed from: i, reason: collision with root package name */
    public final int f21805i;

    /* renamed from: j, reason: collision with root package name */
    public final int f21806j;

    /* renamed from: k, reason: collision with root package name */
    public final String f21807k;

    /* renamed from: l, reason: collision with root package name */
    public final D f21808l;
    public final String m;
    public final String n;

    /* renamed from: o, reason: collision with root package name */
    public final int f21809o;

    /* renamed from: p, reason: collision with root package name */
    public final int f21810p;

    /* renamed from: q, reason: collision with root package name */
    public final List f21811q;

    /* renamed from: r, reason: collision with root package name */
    public final DrmInitData f21812r;

    /* renamed from: s, reason: collision with root package name */
    public final long f21813s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f21814t;
    public final int u;

    /* renamed from: v, reason: collision with root package name */
    public final int f21815v;

    /* renamed from: w, reason: collision with root package name */
    public final int f21816w;

    /* renamed from: x, reason: collision with root package name */
    public final int f21817x;

    /* renamed from: y, reason: collision with root package name */
    public final float f21818y;

    /* renamed from: z, reason: collision with root package name */
    public final int f21819z;

    static {
        new C5387m().a();
        P.L(0);
        P.L(1);
        P.L(2);
        P.L(3);
        P.L(4);
        f.q(5, 6, 7, 8, 9);
        f.q(10, 11, 12, 13, 14);
        f.q(15, 16, 17, 18, 19);
        f.q(20, 21, 22, 23, 24);
        f.q(25, 26, 27, 28, 29);
        f.q(30, 31, 32, 33, 34);
        P.L(35);
        P.L(36);
    }

    public b(C5387m c5387m) {
        boolean z5;
        String str;
        this.f21797a = c5387m.f58915a;
        String R5 = P.R(c5387m.f58918d);
        this.f21800d = R5;
        if (c5387m.f58917c.isEmpty() && c5387m.f58916b != null) {
            this.f21799c = J.H(new C5389o(R5, c5387m.f58916b));
            this.f21798b = c5387m.f58916b;
        } else if (c5387m.f58917c.isEmpty() || c5387m.f58916b != null) {
            if (!c5387m.f58917c.isEmpty() || c5387m.f58916b != null) {
                for (int i10 = 0; i10 < c5387m.f58917c.size(); i10++) {
                    if (!((C5389o) c5387m.f58917c.get(i10)).f58939b.equals(c5387m.f58916b)) {
                    }
                }
                z5 = false;
                y.x(z5);
                this.f21799c = c5387m.f58917c;
                this.f21798b = c5387m.f58916b;
            }
            z5 = true;
            y.x(z5);
            this.f21799c = c5387m.f58917c;
            this.f21798b = c5387m.f58916b;
        } else {
            J j10 = c5387m.f58917c;
            this.f21799c = j10;
            Iterator it = j10.iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = ((C5389o) j10.get(0)).f58939b;
                    break;
                }
                C5389o c5389o = (C5389o) it.next();
                if (TextUtils.equals(c5389o.f58938a, R5)) {
                    str = c5389o.f58939b;
                    break;
                }
            }
            this.f21798b = str;
        }
        this.f21801e = c5387m.f58919e;
        y.w("Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set", c5387m.f58921g == 0 || (c5387m.f58920f & 32768) != 0);
        this.f21802f = c5387m.f58920f;
        this.f21803g = c5387m.f58921g;
        int i11 = c5387m.f58922h;
        this.f21804h = i11;
        int i12 = c5387m.f58923i;
        this.f21805i = i12;
        this.f21806j = i12 != -1 ? i12 : i11;
        this.f21807k = c5387m.f58924j;
        this.f21808l = c5387m.f58925k;
        this.m = c5387m.f58926l;
        this.n = c5387m.m;
        this.f21809o = c5387m.n;
        this.f21810p = c5387m.f58927o;
        List list = c5387m.f58928p;
        this.f21811q = list == null ? Collections.EMPTY_LIST : list;
        DrmInitData drmInitData = c5387m.f58929q;
        this.f21812r = drmInitData;
        this.f21813s = c5387m.f58930r;
        this.f21814t = c5387m.f58931s;
        this.u = c5387m.f58932t;
        this.f21815v = c5387m.u;
        this.f21816w = c5387m.f58933v;
        this.f21817x = c5387m.f58934w;
        this.f21818y = c5387m.f58935x;
        int i13 = c5387m.f58936y;
        this.f21819z = i13 == -1 ? 0 : i13;
        float f6 = c5387m.f58937z;
        this.f21781A = f6 == -1.0f ? 1.0f : f6;
        this.f21782B = c5387m.f58901A;
        this.f21783C = c5387m.f58902B;
        this.f21784D = c5387m.f58903C;
        this.f21785E = c5387m.f58904D;
        this.f21786F = c5387m.f58905E;
        this.f21787G = c5387m.f58906F;
        this.f21788H = c5387m.f58907G;
        int i14 = c5387m.f58908H;
        this.f21789I = i14 == -1 ? 0 : i14;
        int i15 = c5387m.f58909I;
        this.f21790J = i15 != -1 ? i15 : 0;
        this.f21791K = c5387m.f58910J;
        this.f21792L = c5387m.f58911K;
        this.f21793M = c5387m.f58912L;
        this.f21794N = c5387m.f58913M;
        int i16 = c5387m.f58914N;
        if (i16 != 0 || drmInitData == null) {
            this.f21795O = i16;
        } else {
            this.f21795O = 1;
        }
    }

    public static String c(b bVar) {
        int i10;
        String str;
        String str2;
        String str3;
        int i11;
        if (bVar == null) {
            return "null";
        }
        int i12 = bVar.f21801e;
        J j10 = bVar.f21799c;
        String str4 = bVar.f21800d;
        int i13 = bVar.f21787G;
        int i14 = bVar.f21786F;
        int i15 = bVar.f21785E;
        float f6 = bVar.f21818y;
        C5382h c5382h = bVar.f21784D;
        float f10 = bVar.f21781A;
        int i16 = bVar.f21817x;
        int i17 = bVar.f21816w;
        int i18 = bVar.f21815v;
        int i19 = bVar.u;
        DrmInitData drmInitData = bVar.f21812r;
        String str5 = bVar.f21807k;
        int i20 = bVar.f21806j;
        String str6 = bVar.m;
        int i21 = bVar.f21802f;
        D2.a q5 = D2.a.q();
        StringBuilder m = f.m("id=");
        m.append(bVar.f21797a);
        m.append(", mimeType=");
        m.append(bVar.n);
        if (str6 != null) {
            m.append(", container=");
            m.append(str6);
        }
        if (i20 != -1) {
            m.append(", bitrate=");
            m.append(i20);
        }
        if (str5 != null) {
            m.append(", codecs=");
            m.append(str5);
        }
        if (drmInitData != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i22 = 0;
            while (i22 < drmInitData.f21772d) {
                UUID uuid = drmInitData.c(i22).f21774b;
                if (uuid.equals(AbstractC5381g.f58884b)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(AbstractC5381g.f58885c)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(AbstractC5381g.f58887e)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(AbstractC5381g.f58886d)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(AbstractC5381g.f58883a)) {
                    linkedHashSet.add("universal");
                } else {
                    i11 = i22;
                    linkedHashSet.add("unknown (" + uuid + ")");
                    i22 = i11 + 1;
                }
                i11 = i22;
                i22 = i11 + 1;
            }
            m.append(", drm=[");
            q5.f(m, linkedHashSet);
            m.append(']');
        }
        if (i19 != -1 && i18 != -1) {
            B.x(m, ", res=", i19, Param.f34045X, i18);
        }
        if (i17 != -1 && i16 != -1) {
            B.x(m, ", decRes=", i17, Param.f34045X, i16);
        }
        if (!AbstractC4035c.a(f10)) {
            m.append(", par=");
            Object[] objArr = {Float.valueOf(f10)};
            String str7 = P.f2293a;
            m.append(String.format(Locale.US, "%.3f", objArr));
        }
        if (c5382h != null) {
            int i23 = c5382h.f58894f;
            int i24 = c5382h.f58893e;
            if ((i24 != -1 && i23 != -1) || c5382h.d()) {
                m.append(", color=");
                if (c5382h.d()) {
                    String b7 = C5382h.b(c5382h.f58889a);
                    String a2 = C5382h.a(c5382h.f58890b);
                    String c2 = C5382h.c(c5382h.f58891c);
                    Locale locale = Locale.US;
                    str2 = b7 + "/" + a2 + "/" + c2;
                } else {
                    str2 = "NA/NA/NA";
                }
                if (i24 == -1 || i23 == -1) {
                    str3 = "NA/NA";
                } else {
                    str3 = i24 + "/" + i23;
                }
                m.append(str2 + "/" + str3);
            }
        }
        if (f6 != -1.0f) {
            m.append(", fps=");
            m.append(f6);
        }
        if (i15 != -1) {
            m.append(", maxSubLayers=");
            m.append(i15);
        }
        if (i14 != -1) {
            m.append(", channels=");
            m.append(i14);
        }
        if (i13 != -1) {
            m.append(", sample_rate=");
            m.append(i13);
        }
        if (str4 != null) {
            m.append(", language=");
            m.append(str4);
        }
        if (!j10.isEmpty()) {
            m.append(", labels=[");
            q5.f(m, k.b0(j10, new H3.a(10)));
            m.append("]");
        }
        if (i12 != 0) {
            m.append(", selectionFlags=[");
            String str8 = P.f2293a;
            ArrayList arrayList = new ArrayList();
            if ((i12 & 4) != 0) {
                arrayList.add("auto");
            }
            if ((i12 & 1) != 0) {
                arrayList.add("default");
            }
            if ((i12 & 2) != 0) {
                arrayList.add("forced");
            }
            q5.f(m, arrayList);
            m.append("]");
        }
        if (i21 != 0) {
            m.append(", roleFlags=[");
            String str9 = P.f2293a;
            ArrayList arrayList2 = new ArrayList();
            if ((i21 & 1) != 0) {
                arrayList2.add("main");
            }
            if ((i21 & 2) != 0) {
                arrayList2.add("alt");
            }
            if ((i21 & 4) != 0) {
                arrayList2.add("supplementary");
            }
            if ((i21 & 8) != 0) {
                arrayList2.add("commentary");
            }
            if ((i21 & 16) != 0) {
                arrayList2.add("dub");
            }
            if ((i21 & 32) != 0) {
                arrayList2.add("emergency");
            }
            if ((i21 & 64) != 0) {
                arrayList2.add("caption");
            }
            i10 = i21;
            if ((i10 & 128) != 0) {
                arrayList2.add("subtitle");
            }
            if ((i10 & 256) != 0) {
                arrayList2.add("sign");
            }
            if ((i10 & 512) != 0) {
                arrayList2.add("describes-video");
            }
            if ((i10 & 1024) != 0) {
                arrayList2.add("describes-music");
            }
            if ((i10 & 2048) != 0) {
                arrayList2.add("enhanced-intelligibility");
            }
            if ((i10 & 4096) != 0) {
                arrayList2.add("transcribes-dialog");
            }
            if ((i10 & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) != 0) {
                arrayList2.add("easy-read");
            }
            if ((i10 & 16384) != 0) {
                arrayList2.add("trick-play");
            }
            if ((i10 & 32768) != 0) {
                arrayList2.add("auxiliary");
            }
            q5.f(m, arrayList2);
            m.append("]");
        } else {
            i10 = i21;
        }
        if ((i10 & 32768) != 0) {
            m.append(", auxiliaryTrackType=");
            int i25 = bVar.f21803g;
            String str10 = P.f2293a;
            if (i25 == 0) {
                str = "undefined";
            } else if (i25 == 1) {
                str = "original";
            } else if (i25 == 2) {
                str = "depth-linear";
            } else if (i25 == 3) {
                str = "depth-inverse";
            } else {
                if (i25 != 4) {
                    throw new IllegalStateException("Unsupported auxiliary track type");
                }
                str = "depth metadata";
            }
            m.append(str);
        }
        return m.toString();
    }

    public final C5387m a() {
        C5387m c5387m = new C5387m();
        c5387m.f58915a = this.f21797a;
        c5387m.f58916b = this.f21798b;
        c5387m.f58917c = this.f21799c;
        c5387m.f58918d = this.f21800d;
        c5387m.f58919e = this.f21801e;
        c5387m.f58920f = this.f21802f;
        c5387m.f58922h = this.f21804h;
        c5387m.f58923i = this.f21805i;
        c5387m.f58924j = this.f21807k;
        c5387m.f58925k = this.f21808l;
        c5387m.f58926l = this.m;
        c5387m.m = this.n;
        c5387m.n = this.f21809o;
        c5387m.f58927o = this.f21810p;
        c5387m.f58928p = this.f21811q;
        c5387m.f58929q = this.f21812r;
        c5387m.f58930r = this.f21813s;
        c5387m.f58931s = this.f21814t;
        c5387m.f58932t = this.u;
        c5387m.u = this.f21815v;
        c5387m.f58933v = this.f21816w;
        c5387m.f58934w = this.f21817x;
        c5387m.f58935x = this.f21818y;
        c5387m.f58936y = this.f21819z;
        c5387m.f58937z = this.f21781A;
        c5387m.f58901A = this.f21782B;
        c5387m.f58902B = this.f21783C;
        c5387m.f58903C = this.f21784D;
        c5387m.f58904D = this.f21785E;
        c5387m.f58905E = this.f21786F;
        c5387m.f58906F = this.f21787G;
        c5387m.f58907G = this.f21788H;
        c5387m.f58908H = this.f21789I;
        c5387m.f58909I = this.f21790J;
        c5387m.f58910J = this.f21791K;
        c5387m.f58911K = this.f21792L;
        c5387m.f58912L = this.f21793M;
        c5387m.f58913M = this.f21794N;
        c5387m.f58914N = this.f21795O;
        return c5387m;
    }

    public final boolean b(b bVar) {
        List list = this.f21811q;
        if (list.size() != bVar.f21811q.size()) {
            return false;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (!Arrays.equals((byte[]) list.get(i10), (byte[]) bVar.f21811q.get(i10))) {
                return false;
            }
        }
        return true;
    }

    public final b d(b bVar) {
        String str;
        if (this == bVar) {
            return this;
        }
        int i10 = E.i(this.n);
        String str2 = bVar.f21797a;
        D d7 = bVar.f21808l;
        J j10 = bVar.f21799c;
        int i11 = bVar.f21793M;
        int i12 = bVar.f21794N;
        String str3 = bVar.f21798b;
        if (str3 == null) {
            str3 = this.f21798b;
        }
        if (j10.isEmpty()) {
            j10 = this.f21799c;
        }
        if ((i10 != 3 && i10 != 1) || (str = bVar.f21800d) == null) {
            str = this.f21800d;
        }
        int i13 = this.f21804h;
        if (i13 == -1) {
            i13 = bVar.f21804h;
        }
        int i14 = this.f21805i;
        if (i14 == -1) {
            i14 = bVar.f21805i;
        }
        String str4 = this.f21807k;
        if (str4 == null) {
            String x10 = P.x(i10, bVar.f21807k);
            if (P.b0(x10).length == 1) {
                str4 = x10;
            }
        }
        D d8 = this.f21808l;
        if (d8 != null) {
            d7 = d8.b(d7);
        }
        float f6 = this.f21818y;
        if (f6 == -1.0f && i10 == 2) {
            f6 = bVar.f21818y;
        }
        int i15 = this.f21801e | bVar.f21801e;
        int i16 = this.f21802f | bVar.f21802f;
        DrmInitData b7 = DrmInitData.b(bVar.f21812r, this.f21812r);
        C5387m a2 = a();
        a2.f58915a = str2;
        a2.f58916b = str3;
        a2.f58917c = J.D(j10);
        a2.f58918d = str;
        a2.f58919e = i15;
        a2.f58920f = i16;
        a2.f58922h = i13;
        a2.f58923i = i14;
        a2.f58924j = str4;
        a2.f58925k = d7;
        a2.f58929q = b7;
        a2.f58935x = f6;
        a2.f58912L = i11;
        a2.f58913M = i12;
        return new b(a2);
    }

    public final boolean equals(Object obj) {
        int i10;
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        int i11 = this.f21796P;
        return (i11 == 0 || (i10 = bVar.f21796P) == 0 || i11 == i10) && this.f21801e == bVar.f21801e && this.f21802f == bVar.f21802f && this.f21803g == bVar.f21803g && this.f21804h == bVar.f21804h && this.f21805i == bVar.f21805i && this.f21809o == bVar.f21809o && this.f21813s == bVar.f21813s && this.u == bVar.u && this.f21815v == bVar.f21815v && this.f21816w == bVar.f21816w && this.f21817x == bVar.f21817x && this.f21819z == bVar.f21819z && this.f21783C == bVar.f21783C && this.f21785E == bVar.f21785E && this.f21786F == bVar.f21786F && this.f21787G == bVar.f21787G && this.f21788H == bVar.f21788H && this.f21789I == bVar.f21789I && this.f21790J == bVar.f21790J && this.f21791K == bVar.f21791K && this.f21793M == bVar.f21793M && this.f21794N == bVar.f21794N && this.f21795O == bVar.f21795O && Float.compare(this.f21818y, bVar.f21818y) == 0 && Float.compare(this.f21781A, bVar.f21781A) == 0 && Objects.equals(this.f21797a, bVar.f21797a) && Objects.equals(this.f21798b, bVar.f21798b) && this.f21799c.equals(bVar.f21799c) && Objects.equals(this.f21807k, bVar.f21807k) && Objects.equals(this.m, bVar.m) && Objects.equals(this.n, bVar.n) && Objects.equals(this.f21800d, bVar.f21800d) && Arrays.equals(this.f21782B, bVar.f21782B) && Objects.equals(this.f21808l, bVar.f21808l) && Objects.equals(this.f21784D, bVar.f21784D) && Objects.equals(this.f21812r, bVar.f21812r) && b(bVar);
    }

    public final int hashCode() {
        if (this.f21796P == 0) {
            String str = this.f21797a;
            int hashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f21798b;
            int hashCode2 = (this.f21799c.hashCode() + ((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
            String str3 = this.f21800d;
            int hashCode3 = (((((((((((hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f21801e) * 31) + this.f21802f) * 31) + this.f21803g) * 31) + this.f21804h) * 31) + this.f21805i) * 31;
            String str4 = this.f21807k;
            int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            D d7 = this.f21808l;
            int hashCode5 = (hashCode4 + (d7 == null ? 0 : d7.hashCode())) * 961;
            String str5 = this.m;
            int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.n;
            this.f21796P = ((((((((((((((((((((((Float.floatToIntBits(this.f21781A) + ((((Float.floatToIntBits(this.f21818y) + ((((((((((((((hashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.f21809o) * 31) + ((int) this.f21813s)) * 31) + this.u) * 31) + this.f21815v) * 31) + this.f21816w) * 31) + this.f21817x) * 31)) * 31) + this.f21819z) * 31)) * 31) + this.f21783C) * 31) + this.f21785E) * 31) + this.f21786F) * 31) + this.f21787G) * 31) + this.f21788H) * 31) + this.f21789I) * 31) + this.f21790J) * 31) + this.f21791K) * 31) + this.f21793M) * 31) + this.f21794N) * 31) + this.f21795O;
        }
        return this.f21796P;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Format(");
        sb2.append(this.f21797a);
        sb2.append(", ");
        sb2.append(this.f21798b);
        sb2.append(", ");
        sb2.append(this.m);
        sb2.append(", ");
        sb2.append(this.n);
        sb2.append(", ");
        sb2.append(this.f21807k);
        sb2.append(", ");
        sb2.append(this.f21806j);
        sb2.append(", ");
        sb2.append(this.f21800d);
        sb2.append(", [");
        sb2.append(this.u);
        sb2.append(", ");
        sb2.append(this.f21815v);
        sb2.append(", ");
        sb2.append(this.f21818y);
        sb2.append(", ");
        sb2.append(this.f21784D);
        sb2.append("], [");
        sb2.append(this.f21786F);
        sb2.append(", ");
        return C.k(this.f21787G, "])", sb2);
    }
}
