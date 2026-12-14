package Sd;

import I3.k;
import Km.f;
import Na.C0625v;
import Rd.A0;
import Rd.B;
import Rd.B0;
import Rd.C;
import Rd.C0;
import Rd.C0789a;
import Rd.C0790a0;
import Rd.C0791b;
import Rd.C0793c;
import Rd.C0794c0;
import Rd.C0795d;
import Rd.C0796d0;
import Rd.C0797e;
import Rd.C0798e0;
import Rd.C0799f;
import Rd.C0800f0;
import Rd.C0801g;
import Rd.C0802g0;
import Rd.C0803h;
import Rd.C0804h0;
import Rd.C0805i;
import Rd.C0806i0;
import Rd.C0807j;
import Rd.C0808j0;
import Rd.C0809k;
import Rd.C0811l;
import Rd.C0812l0;
import Rd.C0813m;
import Rd.C0814m0;
import Rd.C0815n;
import Rd.C0816n0;
import Rd.C0817o;
import Rd.C0819p;
import Rd.C0820p0;
import Rd.C0821q;
import Rd.C0822q0;
import Rd.C0824s;
import Rd.C0826t;
import Rd.C0828u;
import Rd.C0830v;
import Rd.C0831w;
import Rd.C0832x;
import Rd.C0833y;
import Rd.C0834z;
import Rd.D;
import Rd.D0;
import Rd.E0;
import Rd.F;
import Rd.F0;
import Rd.G;
import Rd.G0;
import Rd.H;
import Rd.H0;
import Rd.I;
import Rd.I0;
import Rd.K;
import Rd.K0;
import Rd.L;
import Rd.L0;
import Rd.M;
import Rd.M0;
import Rd.N0;
import Rd.O;
import Rd.O0;
import Rd.P;
import Rd.P0;
import Rd.Q;
import Rd.Q0;
import Rd.R0;
import Rd.S;
import Rd.S0;
import Rd.T;
import Rd.T0;
import Rd.U;
import Rd.U0;
import Rd.W;
import Rd.X;
import Rd.Y;
import Rd.Z;
import Rd.r;
import Rd.v0;
import Rd.w0;
import Rd.x0;
import Rd.y0;
import Rd.z0;
import android.util.JsonReader;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.huawei.hms.push.constant.RemoteMessageConst;
import io.sentry.SentryEvent;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import nc.J0;
import ue.d;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final J0 f15087a;

    static {
        d dVar = new d();
        C0795d c0795d = C0795d.f14118a;
        dVar.a(U0.class, c0795d);
        dVar.a(B.class, c0795d);
        C0807j c0807j = C0807j.f14188a;
        dVar.a(T0.class, c0807j);
        dVar.a(K.class, c0807j);
        C0801g c0801g = C0801g.f14152a;
        dVar.a(B0.class, c0801g);
        dVar.a(L.class, c0801g);
        C0803h c0803h = C0803h.f14164a;
        dVar.a(A0.class, c0803h);
        dVar.a(M.class, c0803h);
        C0834z c0834z = C0834z.f14314a;
        dVar.a(S0.class, c0834z);
        dVar.a(C0822q0.class, c0834z);
        C0833y c0833y = C0833y.f14309a;
        dVar.a(R0.class, c0833y);
        dVar.a(C0820p0.class, c0833y);
        C0805i c0805i = C0805i.f14172a;
        dVar.a(C0.class, c0805i);
        dVar.a(O.class, c0805i);
        C0826t c0826t = C0826t.f14283a;
        dVar.a(Q0.class, c0826t);
        dVar.a(Q.class, c0826t);
        C0809k c0809k = C0809k.f14201a;
        dVar.a(K0.class, c0809k);
        dVar.a(T.class, c0809k);
        C0813m c0813m = C0813m.f14223a;
        dVar.a(I0.class, c0813m);
        dVar.a(U.class, c0813m);
        C0819p c0819p = C0819p.f14247a;
        dVar.a(H0.class, c0819p);
        dVar.a(C0794c0.class, c0819p);
        C0821q c0821q = C0821q.f14255a;
        dVar.a(G0.class, c0821q);
        dVar.a(C0798e0.class, c0821q);
        C0815n c0815n = C0815n.f14231a;
        dVar.a(E0.class, c0815n);
        dVar.a(Y.class, c0815n);
        C0791b c0791b = C0791b.f14098a;
        dVar.a(w0.class, c0791b);
        dVar.a(D.class, c0791b);
        C0789a c0789a = C0789a.f14091a;
        dVar.a(v0.class, c0789a);
        dVar.a(F.class, c0789a);
        C0817o c0817o = C0817o.f14238a;
        dVar.a(F0.class, c0817o);
        dVar.a(C0790a0.class, c0817o);
        C0811l c0811l = C0811l.f14214a;
        dVar.a(D0.class, c0811l);
        dVar.a(W.class, c0811l);
        C0793c c0793c = C0793c.f14112a;
        dVar.a(x0.class, c0793c);
        dVar.a(G.class, c0793c);
        r rVar = r.f14262a;
        dVar.a(Rd.J0.class, rVar);
        dVar.a(C0802g0.class, rVar);
        C0824s c0824s = C0824s.f14270a;
        dVar.a(L0.class, c0824s);
        dVar.a(C0806i0.class, c0824s);
        C0828u c0828u = C0828u.f14296a;
        dVar.a(M0.class, c0828u);
        dVar.a(C0808j0.class, c0828u);
        C0832x c0832x = C0832x.f14307a;
        dVar.a(P0.class, c0832x);
        dVar.a(C0816n0.class, c0832x);
        C0830v c0830v = C0830v.f14299a;
        dVar.a(O0.class, c0830v);
        dVar.a(C0812l0.class, c0830v);
        C0831w c0831w = C0831w.f14304a;
        dVar.a(N0.class, c0831w);
        dVar.a(C0814m0.class, c0831w);
        C0797e c0797e = C0797e.f14136a;
        dVar.a(z0.class, c0797e);
        dVar.a(H.class, c0797e);
        C0799f c0799f = C0799f.f14144a;
        dVar.a(y0.class, c0799f);
        dVar.a(I.class, c0799f);
        dVar.f55487d = true;
        f15087a = new J0(13, dVar);
    }

    public static C0798e0 a(JsonReader jsonReader) {
        C0796d0 c0796d0 = new C0796d0();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            switch (nextName) {
                case "offset":
                    c0796d0.d(jsonReader.nextLong());
                    break;
                case "symbol":
                    c0796d0.f(jsonReader.nextString());
                    break;
                case "pc":
                    c0796d0.e(jsonReader.nextLong());
                    break;
                case "file":
                    c0796d0.b(jsonReader.nextString());
                    break;
                case "importance":
                    c0796d0.c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return c0796d0.a();
    }

    public static G b(JsonReader jsonReader) {
        C0625v c0625v = new C0625v();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            if (nextName.equals("key")) {
                c0625v.f(jsonReader.nextString());
            } else if (nextName.equals(AppMeasurementSdk.ConditionalUserProperty.VALUE)) {
                c0625v.g(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return c0625v.a();
    }

    public static D c(JsonReader jsonReader) {
        C c2 = new C();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            switch (nextName) {
                case "buildIdMappingForArch":
                    c2.b(d(jsonReader, new K2.D(28)));
                    break;
                case "pid":
                    c2.d(jsonReader.nextInt());
                    break;
                case "pss":
                    c2.f(jsonReader.nextLong());
                    break;
                case "rss":
                    c2.h(jsonReader.nextLong());
                    break;
                case "timestamp":
                    c2.i(jsonReader.nextLong());
                    break;
                case "processName":
                    c2.e(jsonReader.nextString());
                    break;
                case "reasonCode":
                    c2.g(jsonReader.nextInt());
                    break;
                case "traceFile":
                    c2.j(jsonReader.nextString());
                    break;
                case "importance":
                    c2.c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return c2.a();
    }

    public static List d(JsonReader jsonReader, b bVar) {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(bVar.b(jsonReader));
        }
        jsonReader.endArray();
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Q e(JsonReader jsonReader) {
        boolean z5;
        boolean z6;
        char c2;
        boolean z10;
        boolean z11;
        P p10 = new P();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            int i10 = 2;
            switch (nextName.hashCode()) {
                case -1335157162:
                    if (nextName.equals("device")) {
                        z5 = false;
                        break;
                    }
                    z5 = -1;
                    break;
                case -259312414:
                    if (nextName.equals("rollouts")) {
                        z5 = true;
                        break;
                    }
                    z5 = -1;
                    break;
                case 96801:
                    if (nextName.equals("app")) {
                        z5 = 2;
                        break;
                    }
                    z5 = -1;
                    break;
                case 107332:
                    if (nextName.equals("log")) {
                        z5 = 3;
                        break;
                    }
                    z5 = -1;
                    break;
                case 3575610:
                    if (nextName.equals("type")) {
                        z5 = 4;
                        break;
                    }
                    z5 = -1;
                    break;
                case 55126294:
                    if (nextName.equals("timestamp")) {
                        z5 = 5;
                        break;
                    }
                    z5 = -1;
                    break;
                default:
                    z5 = -1;
                    break;
            }
            switch (z5) {
                case false:
                    C0804h0 c0804h0 = new C0804h0();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String nextName2 = jsonReader.nextName();
                        nextName2.getClass();
                        switch (nextName2.hashCode()) {
                            case -1708606089:
                                if (nextName2.equals("batteryLevel")) {
                                    z6 = false;
                                    break;
                                }
                                z6 = -1;
                                break;
                            case -1455558134:
                                if (nextName2.equals("batteryVelocity")) {
                                    z6 = true;
                                    break;
                                }
                                z6 = -1;
                                break;
                            case -1439500848:
                                if (nextName2.equals("orientation")) {
                                    z6 = 2;
                                    break;
                                }
                                z6 = -1;
                                break;
                            case 279795450:
                                if (nextName2.equals("diskUsed")) {
                                    z6 = 3;
                                    break;
                                }
                                z6 = -1;
                                break;
                            case 976541947:
                                if (nextName2.equals("ramUsed")) {
                                    z6 = 4;
                                    break;
                                }
                                z6 = -1;
                                break;
                            case 1516795582:
                                if (nextName2.equals("proximityOn")) {
                                    z6 = 5;
                                    break;
                                }
                                z6 = -1;
                                break;
                            default:
                                z6 = -1;
                                break;
                        }
                        switch (z6) {
                            case false:
                                c0804h0.b(Double.valueOf(jsonReader.nextDouble()));
                                break;
                            case true:
                                c0804h0.c(jsonReader.nextInt());
                                break;
                            case true:
                                c0804h0.e(jsonReader.nextInt());
                                break;
                            case true:
                                c0804h0.d(jsonReader.nextLong());
                                break;
                            case true:
                                c0804h0.g(jsonReader.nextLong());
                                break;
                            case true:
                                c0804h0.f(jsonReader.nextBoolean());
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    p10.c(c0804h0.a());
                    break;
                case true:
                    k kVar = new k();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String nextName3 = jsonReader.nextName();
                        nextName3.getClass();
                        if (nextName3.equals("assignments")) {
                            kVar.d(d(jsonReader, new a(0)));
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    p10.e(kVar.a());
                    break;
                case true:
                    S s6 = new S();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String nextName4 = jsonReader.nextName();
                        nextName4.getClass();
                        switch (nextName4.hashCode()) {
                            case -1405314732:
                                if (nextName4.equals("appProcessDetails")) {
                                    c2 = 0;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -1332194002:
                                if (nextName4.equals("background")) {
                                    c2 = 1;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -1090974952:
                                if (nextName4.equals("execution")) {
                                    c2 = 2;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -80231855:
                                if (nextName4.equals("internalKeys")) {
                                    c2 = 3;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 555169704:
                                if (nextName4.equals("customAttributes")) {
                                    c2 = 4;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 928737948:
                                if (nextName4.equals("uiOrientation")) {
                                    c2 = 5;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 1847730860:
                                if (nextName4.equals("currentProcessDetails")) {
                                    c2 = 6;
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
                                ArrayList arrayList = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList.add(g(jsonReader));
                                }
                                jsonReader.endArray();
                                s6.b(Collections.unmodifiableList(arrayList));
                                break;
                            case 1:
                                s6.c(Boolean.valueOf(jsonReader.nextBoolean()));
                                break;
                            case 2:
                                f fVar = new f(i10);
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String nextName5 = jsonReader.nextName();
                                    nextName5.getClass();
                                    switch (nextName5.hashCode()) {
                                        case -1375141843:
                                            if (nextName5.equals("appExitInfo")) {
                                                z10 = false;
                                                break;
                                            }
                                            z10 = -1;
                                            break;
                                        case -1337936983:
                                            if (nextName5.equals(SentryEvent.JsonKeys.THREADS)) {
                                                z10 = true;
                                                break;
                                            }
                                            z10 = -1;
                                            break;
                                        case -902467928:
                                            if (nextName5.equals("signal")) {
                                                z10 = 2;
                                                break;
                                            }
                                            z10 = -1;
                                            break;
                                        case 937615455:
                                            if (nextName5.equals("binaries")) {
                                                z10 = 3;
                                                break;
                                            }
                                            z10 = -1;
                                            break;
                                        case 1481625679:
                                            if (nextName5.equals(SentryEvent.JsonKeys.EXCEPTION)) {
                                                z10 = 4;
                                                break;
                                            }
                                            z10 = -1;
                                            break;
                                        default:
                                            z10 = -1;
                                            break;
                                    }
                                    switch (z10) {
                                        case false:
                                            fVar.M(c(jsonReader));
                                            break;
                                        case true:
                                            fVar.Q(d(jsonReader, new a(1)));
                                            break;
                                        case true:
                                            Z z12 = new Z();
                                            jsonReader.beginObject();
                                            while (jsonReader.hasNext()) {
                                                String nextName6 = jsonReader.nextName();
                                                nextName6.getClass();
                                                switch (nextName6.hashCode()) {
                                                    case -1147692044:
                                                        if (nextName6.equals("address")) {
                                                            z11 = false;
                                                            break;
                                                        }
                                                        z11 = -1;
                                                        break;
                                                    case 3059181:
                                                        if (nextName6.equals("code")) {
                                                            z11 = true;
                                                            break;
                                                        }
                                                        z11 = -1;
                                                        break;
                                                    case 3373707:
                                                        if (nextName6.equals("name")) {
                                                            z11 = 2;
                                                            break;
                                                        }
                                                        z11 = -1;
                                                        break;
                                                    default:
                                                        z11 = -1;
                                                        break;
                                                }
                                                switch (z11) {
                                                    case false:
                                                        z12.b(jsonReader.nextLong());
                                                        break;
                                                    case true:
                                                        z12.c(jsonReader.nextString());
                                                        break;
                                                    case true:
                                                        z12.d(jsonReader.nextString());
                                                        break;
                                                    default:
                                                        jsonReader.skipValue();
                                                        break;
                                                }
                                            }
                                            jsonReader.endObject();
                                            fVar.P(z12.a());
                                            break;
                                        case true:
                                            fVar.N(d(jsonReader, new a(2)));
                                            break;
                                        case true:
                                            fVar.O(f(jsonReader));
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                s6.f(fVar.s());
                                break;
                            case 3:
                                ArrayList arrayList2 = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList2.add(b(jsonReader));
                                }
                                jsonReader.endArray();
                                s6.g(Collections.unmodifiableList(arrayList2));
                                break;
                            case 4:
                                ArrayList arrayList3 = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList3.add(b(jsonReader));
                                }
                                jsonReader.endArray();
                                s6.e(Collections.unmodifiableList(arrayList3));
                                break;
                            case 5:
                                s6.h(jsonReader.nextInt());
                                break;
                            case 6:
                                s6.d(g(jsonReader));
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    p10.b(s6.a());
                    break;
                case true:
                    D2.a aVar = new D2.a(2);
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        if (jsonReader.nextName().equals(RemoteMessageConst.Notification.CONTENT)) {
                            aVar.t(jsonReader.nextString());
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    p10.d(aVar.m());
                    break;
                case true:
                    p10.g(jsonReader.nextString());
                    break;
                case true:
                    p10.f(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return p10.a();
    }

    public static Y f(JsonReader jsonReader) {
        X x10 = new X();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            switch (nextName) {
                case "frames":
                    x10.c(d(jsonReader, new a(4)));
                    break;
                case "reason":
                    x10.e(jsonReader.nextString());
                    break;
                case "type":
                    x10.f(jsonReader.nextString());
                    break;
                case "causedBy":
                    x10.b(f(jsonReader));
                    break;
                case "overflowCount":
                    x10.d(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return x10.a();
    }

    public static C0802g0 g(JsonReader jsonReader) {
        C0800f0 c0800f0 = new C0800f0();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            switch (nextName) {
                case "pid":
                    c0800f0.f14148b = jsonReader.nextInt();
                    c0800f0.f14151e = (byte) (c0800f0.f14151e | 1);
                    break;
                case "processName":
                    String nextString = jsonReader.nextString();
                    if (nextString == null) {
                        throw new NullPointerException("Null processName");
                    }
                    c0800f0.f14147a = nextString;
                    break;
                case "defaultProcess":
                    c0800f0.f14150d = jsonReader.nextBoolean();
                    c0800f0.f14151e = (byte) (c0800f0.f14151e | 4);
                    break;
                case "importance":
                    c0800f0.f14149c = jsonReader.nextInt();
                    c0800f0.f14151e = (byte) (c0800f0.f14151e | 2);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return c0800f0.a();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0220, code lost:
    
        if (r4.equals("version") == false) goto L137;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static Rd.B h(android.util.JsonReader r27) {
        /*
            Method dump skipped, instructions count: 1746
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Sd.c.h(android.util.JsonReader):Rd.B");
    }

    public static B i(String str) {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                B h6 = h(jsonReader);
                jsonReader.close();
                return h6;
            } finally {
            }
        } catch (IllegalStateException e10) {
            throw new IOException(e10);
        }
    }
}
