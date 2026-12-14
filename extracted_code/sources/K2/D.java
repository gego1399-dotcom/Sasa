package K2;

import C2.InterfaceC0220m;
import android.graphics.ImageDecoder;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Base64;
import android.util.JsonReader;
import android.view.WindowInsetsAnimation;
import com.huawei.hms.adapter.internal.AvailableCode;

/* loaded from: classes3.dex */
public final /* synthetic */ class D implements InterfaceC0220m, Sd.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8809a;

    public /* synthetic */ D(int i10) {
        this.f8809a = i10;
    }

    public static /* bridge */ /* synthetic */ ImageDecoder.Source a(Object obj) {
        return (ImageDecoder.Source) obj;
    }

    public static /* bridge */ /* synthetic */ WindowInsetsAnimation c(Object obj) {
        return (WindowInsetsAnimation) obj;
    }

    @Override // Sd.b
    public Object b(JsonReader jsonReader) {
        switch (this.f8809a) {
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                Rd.E e10 = new Rd.E();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String nextName = jsonReader.nextName();
                    nextName.getClass();
                    switch (nextName) {
                        case "libraryName":
                            e10.g(jsonReader.nextString());
                            break;
                        case "arch":
                            e10.e(jsonReader.nextString());
                            break;
                        case "buildId":
                            e10.f(jsonReader.nextString());
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                jsonReader.endObject();
                return e10.a();
            default:
                jsonReader.beginObject();
                String str = null;
                byte[] bArr = null;
                while (jsonReader.hasNext()) {
                    String nextName2 = jsonReader.nextName();
                    nextName2.getClass();
                    if (nextName2.equals("filename")) {
                        str = jsonReader.nextString();
                        if (str == null) {
                            throw new NullPointerException("Null filename");
                        }
                    } else if (nextName2.equals("contents")) {
                        bArr = Base64.decode(jsonReader.nextString(), 2);
                        if (bArr == null) {
                            throw new NullPointerException("Null contents");
                        }
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (str != null && bArr != null) {
                    return new Rd.I(str, bArr);
                }
                StringBuilder sb2 = new StringBuilder();
                if (str == null) {
                    sb2.append(" filename");
                }
                if (bArr == null) {
                    sb2.append(" contents");
                }
                throw new IllegalStateException(A.B.p(sb2, "Missing required properties:"));
        }
    }

    @Override // C2.InterfaceC0220m
    public void invoke(Object obj) {
        long j10;
        C3.c cVar;
        I2.L l10;
        f3.q qVar;
        switch (this.f8809a) {
            case 0:
                M m = (M) obj;
                Q q5 = m.f8870b;
                if (m.equals(q5.f8914j) && q5.n != null) {
                    F6.f fVar = q5.f8918p;
                    int i10 = fVar.f4975b;
                    if (i10 != -1) {
                        long j11 = ((C0549n) fVar.f4978e).f9025f / i10;
                        H h6 = q5.f8922t;
                        h6.getClass();
                        j10 = C2.P.X(h6.f8818a.getSampleRate(), j11);
                    } else {
                        j10 = -9223372036854775807L;
                    }
                    long elapsedRealtime = SystemClock.elapsedRealtime() - q5.f8900W;
                    C3.c cVar2 = q5.n;
                    int i11 = ((C0549n) q5.f8918p.f4978e).f9025f;
                    long e02 = C2.P.e0(j10);
                    C0557w c0557w = ((S) cVar2.f2418a).f8938w1;
                    Handler handler = c0557w.f9055a;
                    if (handler != null) {
                        handler.post(new r(c0557w, i11, e02, elapsedRealtime, 0));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                M m6 = (M) obj;
                m6.getClass();
                Q.c0.getAndDecrement();
                C3.c cVar3 = m6.f8870b.n;
                if (cVar3 != null) {
                    int i12 = m6.f8869a.f9020a;
                    E6.v vVar = new E6.v(24);
                    C0557w c0557w2 = ((S) cVar3.f2418a).f8938w1;
                    Handler handler2 = c0557w2.f9055a;
                    if (handler2 != null) {
                        handler2.post(new RunnableC0554t(c0557w2, vVar, 0));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                M m8 = (M) obj;
                Q q10 = m8.f8870b;
                if (m8.equals(q10.f8914j) && (cVar = q10.n) != null && q10.f8892O && (l10 = ((S) cVar.f2418a).f15582I) != null) {
                    l10.b();
                    return;
                }
                return;
            case 3:
                M m10 = (M) obj;
                Q q11 = m10.f8870b;
                if (m10.equals(q11.f8914j)) {
                    q11.f8891N = true;
                    return;
                }
                return;
            default:
                C3.c cVar4 = ((L) obj).f8868a.n;
                if (cVar4 != null) {
                    S s6 = (S) cVar4.f2418a;
                    synchronized (s6.f7135a) {
                        qVar = s6.f7150r;
                    }
                    if (qVar != null) {
                        synchronized (qVar.f44517c) {
                            qVar.f44520f.getClass();
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
