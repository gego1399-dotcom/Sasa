package io.sentry;

import io.sentry.SentryEvent;
import io.sentry.protocol.Feedback;
import io.sentry.protocol.SentryTransaction;
import java.io.IOException;

/* renamed from: io.sentry.e1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC3853e1 implements P {
    Session("session"),
    Event("event"),
    UserFeedback("user_report"),
    Attachment("attachment"),
    Transaction(SentryEvent.JsonKeys.TRANSACTION),
    Profile("profile"),
    ProfileChunk("profile_chunk"),
    ClientReport("client_report"),
    ReplayEvent(SentryReplayEvent.REPLAY_EVENT_TYPE),
    ReplayRecording("replay_recording"),
    ReplayVideo("replay_video"),
    CheckIn("check_in"),
    Feedback("feedback"),
    Log("log"),
    TraceMetric("trace_metric"),
    Span("span"),
    Unknown("__unknown__");

    private final String itemType;

    EnumC3853e1(String str) {
        this.itemType = str;
    }

    public static EnumC3853e1 resolve(Object obj) {
        return obj instanceof SentryEvent ? ((Feedback) ((SentryEvent) obj).getContexts().y("feedback", Feedback.class)) == null ? Event : Feedback : obj instanceof SentryTransaction ? Transaction : obj instanceof Session ? Session : obj instanceof io.sentry.clientreport.b ? ClientReport : Attachment;
    }

    public static EnumC3853e1 valueOfLabel(String str) {
        for (EnumC3853e1 enumC3853e1 : values()) {
            if (enumC3853e1.itemType.equals(str)) {
                return enumC3853e1;
            }
        }
        return Unknown;
    }

    public String getItemType() {
        return this.itemType;
    }

    @Override // io.sentry.P
    public void serialize(ObjectWriter objectWriter, ILogger iLogger) throws IOException {
        objectWriter.u(this.itemType);
    }
}
