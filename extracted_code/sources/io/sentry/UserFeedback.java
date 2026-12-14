package io.sentry;

import io.sentry.SentryBaseEvent;
import io.sentry.protocol.SentryId;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class UserFeedback implements P {

    /* renamed from: a, reason: collision with root package name */
    public final SentryId f48037a;

    /* renamed from: b, reason: collision with root package name */
    public final String f48038b;

    /* renamed from: c, reason: collision with root package name */
    public final String f48039c;

    /* renamed from: d, reason: collision with root package name */
    public final String f48040d;

    /* renamed from: e, reason: collision with root package name */
    public HashMap f48041e;

    public UserFeedback(SentryId sentryId, String str, String str2, String str3) {
        this.f48037a = sentryId;
        this.f48038b = str;
        this.f48039c = str2;
        this.f48040d = str3;
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        objectWriter.q(SentryBaseEvent.JsonKeys.EVENT_ID);
        this.f48037a.serialize(objectWriter, iLogger);
        String str = this.f48038b;
        if (str != null) {
            objectWriter.q("name").u(str);
        }
        String str2 = this.f48039c;
        if (str2 != null) {
            objectWriter.q("email").u(str2);
        }
        String str3 = this.f48040d;
        if (str3 != null) {
            objectWriter.q("comments").u(str3);
        }
        HashMap hashMap = this.f48041e;
        if (hashMap != null) {
            for (String str4 : hashMap.keySet()) {
                objectWriter.q(str4).I(iLogger, this.f48041e.get(str4));
            }
        }
        objectWriter.F();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("UserFeedback{eventId=");
        sb2.append(this.f48037a);
        sb2.append(", name='");
        sb2.append(this.f48038b);
        sb2.append("', email='");
        sb2.append(this.f48039c);
        sb2.append("', comments='");
        return A.B.q(sb2, this.f48040d, "'}");
    }
}
