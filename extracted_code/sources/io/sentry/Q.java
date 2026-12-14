package io.sentry;

import com.adjust.sdk.Constants;
import io.sentry.Breadcrumb;
import io.sentry.ReplayRecording;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.SentryReplayEvent;
import io.sentry.protocol.C3879a;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.DebugImage;
import io.sentry.protocol.DebugMeta;
import io.sentry.protocol.Feedback;
import io.sentry.protocol.Geo;
import io.sentry.protocol.Message;
import io.sentry.protocol.Request;
import io.sentry.protocol.SdkVersion;
import io.sentry.protocol.SentryException;
import io.sentry.protocol.SentryPackage;
import io.sentry.protocol.SentryTransaction;
import io.sentry.protocol.User;
import io.sentry.rrweb.RRWebEventType;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class Q implements ISerializer {

    /* renamed from: c, reason: collision with root package name */
    public static final Charset f47914c = Charset.forName(Constants.ENCODING);

    /* renamed from: a, reason: collision with root package name */
    public final SentryOptions f47915a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f47916b;

    public Q(SentryOptions sentryOptions) {
        this.f47915a = sentryOptions;
        HashMap hashMap = new HashMap();
        this.f47916b = hashMap;
        hashMap.put(C3879a.class, new io.sentry.clientreport.a(3));
        hashMap.put(Breadcrumb.class, new Breadcrumb.Deserializer());
        hashMap.put(io.sentry.protocol.d.class, new io.sentry.clientreport.a(4));
        hashMap.put(Contexts.class, new io.sentry.clientreport.a(5));
        hashMap.put(DebugImage.class, new io.sentry.clientreport.a(6));
        hashMap.put(DebugMeta.class, new io.sentry.clientreport.a(7));
        hashMap.put(io.sentry.protocol.f.class, new io.sentry.clientreport.a(8));
        hashMap.put(io.sentry.protocol.e.class, new io.sentry.clientreport.a(9));
        hashMap.put(Feedback.class, new io.sentry.protocol.h());
        hashMap.put(io.sentry.protocol.i.class, new io.sentry.clientreport.a(11));
        hashMap.put(io.sentry.protocol.s.class, new io.sentry.clientreport.a(22));
        hashMap.put(io.sentry.protocol.j.class, new io.sentry.clientreport.a(12));
        hashMap.put(io.sentry.protocol.k.class, new io.sentry.clientreport.a(13));
        hashMap.put(Message.class, new io.sentry.clientreport.a(14));
        hashMap.put(io.sentry.protocol.l.class, new io.sentry.clientreport.a(15));
        hashMap.put(ProfileChunk.class, new C3892w0());
        hashMap.put(C3896y0.class, new C3894x0());
        hashMap.put(ProfilingTraceData.class, new C3898z0(0));
        hashMap.put(A0.class, new C3898z0(1));
        hashMap.put(io.sentry.profilemeasurements.a.class, new io.sentry.clientreport.a(1));
        hashMap.put(io.sentry.profilemeasurements.b.class, new io.sentry.clientreport.a(2));
        hashMap.put(Request.class, new io.sentry.clientreport.a(16));
        hashMap.put(ReplayRecording.class, new ReplayRecording.Deserializer());
        hashMap.put(io.sentry.rrweb.b.class, new io.sentry.rrweb.a());
        hashMap.put(RRWebEventType.class, new io.sentry.clientreport.a(26));
        hashMap.put(io.sentry.rrweb.g.class, new io.sentry.rrweb.e());
        hashMap.put(io.sentry.rrweb.j.class, new io.sentry.rrweb.h());
        hashMap.put(io.sentry.rrweb.l.class, new io.sentry.rrweb.k());
        hashMap.put(io.sentry.rrweb.n.class, new io.sentry.rrweb.m());
        hashMap.put(io.sentry.rrweb.p.class, new io.sentry.rrweb.o());
        hashMap.put(io.sentry.protocol.n.class, new io.sentry.clientreport.a(17));
        hashMap.put(SdkVersion.class, new SdkVersion.Deserializer());
        hashMap.put(P0.class, new O0());
        hashMap.put(W0.class, new C3898z0(3));
        hashMap.put(SentryEvent.class, new SentryEvent.Deserializer());
        hashMap.put(SentryException.class, new io.sentry.clientreport.a(18));
        hashMap.put(EnumC3853e1.class, new C3898z0(4));
        hashMap.put(SentryLevel.class, new SentryLevel.Deserializer());
        hashMap.put(C3856f1.class, new C3898z0(5));
        hashMap.put(j1.class, new C3898z0(6));
        hashMap.put(o1.class, new C3898z0(7));
        hashMap.put(SentryPackage.class, new SentryPackage.Deserializer());
        hashMap.put(io.sentry.protocol.o.class, new io.sentry.clientreport.a(19));
        hashMap.put(SentryReplayEvent.class, new SentryReplayEvent.Deserializer());
        hashMap.put(io.sentry.protocol.q.class, new io.sentry.protocol.p());
        hashMap.put(io.sentry.protocol.r.class, new io.sentry.clientreport.a(20));
        hashMap.put(io.sentry.protocol.t.class, new io.sentry.clientreport.a(21));
        hashMap.put(G0.class, new C3898z0(2));
        hashMap.put(io.sentry.protocol.u.class, new io.sentry.clientreport.a(23));
        hashMap.put(SentryTransaction.class, new io.sentry.protocol.v());
        hashMap.put(Session.class, new w1());
        hashMap.put(z1.class, new y1());
        hashMap.put(SpanId.class, new C3898z0(8));
        hashMap.put(B1.class, new C3898z0(9));
        hashMap.put(User.class, new User.Deserializer());
        hashMap.put(Geo.class, new io.sentry.clientreport.a(10));
        hashMap.put(UserFeedback.class, new H1());
        hashMap.put(io.sentry.clientreport.b.class, new io.sentry.clientreport.a(0));
        hashMap.put(io.sentry.protocol.A.class, new io.sentry.clientreport.a(25));
        hashMap.put(io.sentry.protocol.z.class, new io.sentry.clientreport.a(24));
    }

    @Override // io.sentry.ISerializer
    public final SentryEnvelope a(BufferedInputStream bufferedInputStream) {
        SentryOptions sentryOptions = this.f47915a;
        try {
            return sentryOptions.getEnvelopeReader().a(bufferedInputStream);
        } catch (IOException e10) {
            sentryOptions.getLogger().j(SentryLevel.ERROR, "Error deserializing envelope.", e10);
            return null;
        }
    }

    @Override // io.sentry.ISerializer
    public final void b(Object obj, Writer writer) {
        io.sentry.util.a.p(obj, "The entity is required.");
        SentryOptions sentryOptions = this.f47915a;
        ILogger logger = sentryOptions.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        if (logger.o(sentryLevel)) {
            sentryOptions.getLogger().n(sentryLevel, "Serializing object: %s", f(obj, sentryOptions.isEnablePrettySerializationOutput()));
        }
        Rh.J j10 = new Rh.J(writer, sentryOptions.getMaxDepth());
        ((Hh.H) j10.f14493c).e(j10, sentryOptions.getLogger(), obj);
        writer.flush();
    }

    @Override // io.sentry.ISerializer
    public final void c(SentryEnvelope sentryEnvelope, OutputStream outputStream) {
        SentryOptions sentryOptions = this.f47915a;
        io.sentry.util.a.p(sentryEnvelope, "The SentryEnvelope object is required.");
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new BufferedOutputStream(outputStream), f47914c), 512);
        try {
            sentryEnvelope.f47937a.serialize(new Rh.J(bufferedWriter, sentryOptions.getMaxDepth()), sentryOptions.getLogger());
            bufferedWriter.write("\n");
            for (V0 v02 : sentryEnvelope.f47938b) {
                try {
                    byte[] g8 = v02.g();
                    v02.f48047a.serialize(new Rh.J(bufferedWriter, sentryOptions.getMaxDepth()), sentryOptions.getLogger());
                    bufferedWriter.write("\n");
                    bufferedWriter.flush();
                    outputStream.write(g8);
                    bufferedWriter.write("\n");
                } catch (Exception e10) {
                    sentryOptions.getLogger().j(SentryLevel.ERROR, "Failed to create envelope item. Dropping it.", e10);
                }
            }
        } finally {
            bufferedWriter.flush();
        }
    }

    @Override // io.sentry.ISerializer
    public final Object d(Reader reader, Class cls) {
        Object W12;
        SentryOptions sentryOptions = this.f47915a;
        try {
            JsonObjectReader jsonObjectReader = new JsonObjectReader(reader);
            try {
                E e10 = (E) this.f47916b.get(cls);
                if (e10 != null) {
                    W12 = cls.cast(e10.deserialize(jsonObjectReader, sentryOptions.getLogger()));
                } else {
                    if (!cls.isArray() && !Collection.class.isAssignableFrom(cls) && !String.class.isAssignableFrom(cls) && !Map.class.isAssignableFrom(cls)) {
                        jsonObjectReader.close();
                        return null;
                    }
                    W12 = jsonObjectReader.W1();
                }
                jsonObjectReader.close();
                return W12;
            } finally {
            }
        } catch (Exception e11) {
            sentryOptions.getLogger().j(SentryLevel.ERROR, "Error when deserializing", e11);
            return null;
        }
    }

    @Override // io.sentry.ISerializer
    public final String e(Map map) {
        return f(map, false);
    }

    public final String f(Object obj, boolean z5) {
        StringWriter stringWriter = new StringWriter();
        SentryOptions sentryOptions = this.f47915a;
        Rh.J j10 = new Rh.J(stringWriter, sentryOptions.getMaxDepth());
        if (z5) {
            j10.A("\t");
        }
        ((Hh.H) j10.f14493c).e(j10, sentryOptions.getLogger(), obj);
        return stringWriter.toString();
    }
}
