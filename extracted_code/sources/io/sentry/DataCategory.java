package io.sentry;

import com.huawei.hms.android.SystemUtils;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import io.sentry.SentryEvent;

/* loaded from: classes.dex */
public enum DataCategory {
    All("__all__"),
    Default("default"),
    Error(UiComponentContainer.RESULT_ERROR),
    Feedback("feedback"),
    Session("session"),
    Attachment("attachment"),
    LogItem("log_item"),
    LogByte("log_byte"),
    TraceMetric("trace_metric"),
    TraceMetricByte("trace_metric_byte"),
    Monitor("monitor"),
    Profile("profile"),
    ProfileChunkUi("profile_chunk_ui"),
    ProfileChunk("profile_chunk"),
    Transaction(SentryEvent.JsonKeys.TRANSACTION),
    Replay("replay"),
    Span("span"),
    Security("security"),
    UserReport("user_report"),
    Unknown(SystemUtils.UNKNOWN);

    private final String category;

    DataCategory(String str) {
        this.category = str;
    }

    public String getCategory() {
        return this.category;
    }
}
