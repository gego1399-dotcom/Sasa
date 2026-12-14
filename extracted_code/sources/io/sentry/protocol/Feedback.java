package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import io.sentry.SentryReplayEvent;
import java.util.AbstractMap;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class Feedback implements P {

    /* renamed from: a, reason: collision with root package name */
    public String f49244a;

    /* renamed from: b, reason: collision with root package name */
    public String f49245b;

    /* renamed from: c, reason: collision with root package name */
    public String f49246c;

    /* renamed from: d, reason: collision with root package name */
    public SentryId f49247d;

    /* renamed from: e, reason: collision with root package name */
    public SentryId f49248e;

    /* renamed from: f, reason: collision with root package name */
    public String f49249f;

    /* renamed from: g, reason: collision with root package name */
    public AbstractMap f49250g;

    public Feedback(String str) {
        if (str.length() > 4096) {
            this.f49244a = str.substring(0, 4096);
        } else {
            this.f49244a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Feedback)) {
            return false;
        }
        Feedback feedback = (Feedback) obj;
        return io.sentry.util.a.g(this.f49244a, feedback.f49244a) && io.sentry.util.a.g(this.f49245b, feedback.f49245b) && io.sentry.util.a.g(this.f49246c, feedback.f49246c) && io.sentry.util.a.g(this.f49247d, feedback.f49247d) && io.sentry.util.a.g(this.f49248e, feedback.f49248e) && io.sentry.util.a.g(this.f49249f, feedback.f49249f) && io.sentry.util.a.g(this.f49250g, feedback.f49250g);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f49244a, this.f49245b, this.f49246c, this.f49247d, this.f49248e, this.f49249f, this.f49250g});
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        objectWriter.q("message").u(this.f49244a);
        if (this.f49245b != null) {
            objectWriter.q("contact_email").u(this.f49245b);
        }
        if (this.f49246c != null) {
            objectWriter.q("name").u(this.f49246c);
        }
        if (this.f49247d != null) {
            objectWriter.q("associated_event_id");
            this.f49247d.serialize(objectWriter, iLogger);
        }
        if (this.f49248e != null) {
            objectWriter.q(SentryReplayEvent.JsonKeys.REPLAY_ID);
            this.f49248e.serialize(objectWriter, iLogger);
        }
        if (this.f49249f != null) {
            objectWriter.q("url").u(this.f49249f);
        }
        AbstractMap abstractMap = this.f49250g;
        if (abstractMap != null) {
            for (String str : abstractMap.keySet()) {
                objectWriter.q(str).I(iLogger, this.f49250g.get(str));
            }
        }
        objectWriter.F();
    }

    public final String toString() {
        return "Feedback{message='" + this.f49244a + "', contactEmail='" + this.f49245b + "', name='" + this.f49246c + "', associatedEventId=" + this.f49247d + ", replayId=" + this.f49248e + ", url='" + this.f49249f + "', unknown=" + this.f49250g + '}';
    }
}
