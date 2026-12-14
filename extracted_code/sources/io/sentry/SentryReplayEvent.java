package io.sentry;

import io.sentry.SentryBaseEvent;
import io.sentry.protocol.SentryId;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public final class SentryReplayEvent extends SentryBaseEvent implements P {
    public static final String REPLAY_EVENT_TYPE = "replay_event";
    public static final long REPLAY_VIDEO_MAX_SIZE = 10485760;
    private Date replayStartTimestamp;
    private int segmentId;
    private Map<String, Object> unknown;
    private File videoFile;
    private SentryId replayId = new SentryId();
    private String type = REPLAY_EVENT_TYPE;
    private ReplayType replayType = ReplayType.SESSION;
    private List<String> errorIds = new ArrayList();
    private List<String> traceIds = new ArrayList();
    private List<String> segmentNames = new ArrayList();
    private List<String> urls = new ArrayList();
    private Date timestamp = new Date();

    public static final class Deserializer implements E {
        @Override // io.sentry.E
        public SentryReplayEvent deserialize(ObjectReader objectReader, ILogger iLogger) throws Exception {
            String l02;
            SentryBaseEvent.Deserializer deserializer = new SentryBaseEvent.Deserializer();
            SentryReplayEvent sentryReplayEvent = new SentryReplayEvent();
            objectReader.D();
            String str = null;
            ReplayType replayType = null;
            Integer num = null;
            Date date = null;
            HashMap hashMap = null;
            SentryId sentryId = null;
            Date date2 = null;
            List<String> list = null;
            List<String> list2 = null;
            List<String> list3 = null;
            List<String> list4 = null;
            while (true) {
                Integer num2 = num;
                if (objectReader.peek() != io.sentry.vendor.gson.stream.b.NAME) {
                    objectReader.F();
                    if (str != null) {
                        sentryReplayEvent.setType(str);
                    }
                    if (replayType != null) {
                        sentryReplayEvent.setReplayType(replayType);
                    }
                    if (num2 != null) {
                        sentryReplayEvent.setSegmentId(num2.intValue());
                    }
                    if (date != null) {
                        sentryReplayEvent.setTimestamp(date);
                    }
                    sentryReplayEvent.setReplayId(sentryId);
                    sentryReplayEvent.setReplayStartTimestamp(date2);
                    sentryReplayEvent.setUrls(list);
                    sentryReplayEvent.setErrorIds(list2);
                    sentryReplayEvent.setTraceIds(list3);
                    sentryReplayEvent.setSegmentNames(list4);
                    sentryReplayEvent.setUnknown(hashMap);
                    return sentryReplayEvent;
                }
                l02 = objectReader.l0();
                l02.getClass();
                switch (l02) {
                    case "segment_names":
                        list4 = (List) objectReader.W1();
                        break;
                    case "replay_id":
                        sentryId = (SentryId) objectReader.C0(iLogger, new SentryId.Deserializer());
                        break;
                    case "replay_start_timestamp":
                        date2 = objectReader.q0(iLogger);
                        break;
                    case "type":
                        str = objectReader.q1();
                        break;
                    case "urls":
                        list = (List) objectReader.W1();
                        break;
                    case "timestamp":
                        date = objectReader.q0(iLogger);
                        break;
                    case "error_ids":
                        list2 = (List) objectReader.W1();
                        break;
                    case "trace_ids":
                        list3 = (List) objectReader.W1();
                        break;
                    case "replay_type":
                        replayType = (ReplayType) objectReader.C0(iLogger, new ReplayType.Deserializer());
                        break;
                    case "segment_id":
                        num = objectReader.c1();
                        continue;
                    default:
                        if (!deserializer.deserializeValue(sentryReplayEvent, l02, objectReader, iLogger)) {
                            if (hashMap == null) {
                                hashMap = new HashMap();
                            }
                            objectReader.P(iLogger, hashMap, l02);
                            break;
                        }
                        break;
                }
                num = num2;
            }
        }
    }

    /* loaded from: classes4.dex */
    public static final class JsonKeys {
        public static final String ERROR_IDS = "error_ids";
        public static final String REPLAY_ID = "replay_id";
        public static final String REPLAY_START_TIMESTAMP = "replay_start_timestamp";
        public static final String REPLAY_TYPE = "replay_type";
        public static final String SEGMENT_ID = "segment_id";
        public static final String SEGMENT_NAMES = "segment_names";
        public static final String TIMESTAMP = "timestamp";
        public static final String TRACE_IDS = "trace_ids";
        public static final String TYPE = "type";
        public static final String URLS = "urls";
    }

    /* loaded from: classes4.dex */
    public enum ReplayType implements P {
        SESSION,
        BUFFER;

        public static final class Deserializer implements E {
            @Override // io.sentry.E
            public ReplayType deserialize(ObjectReader objectReader, ILogger iLogger) throws Exception {
                return ReplayType.valueOf(objectReader.W0().toUpperCase(Locale.ROOT));
            }
        }

        @Override // io.sentry.P
        public void serialize(ObjectWriter objectWriter, ILogger iLogger) throws IOException {
            objectWriter.u(name().toLowerCase(Locale.ROOT));
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && SentryReplayEvent.class == obj.getClass()) {
            SentryReplayEvent sentryReplayEvent = (SentryReplayEvent) obj;
            if (this.segmentId == sentryReplayEvent.segmentId && io.sentry.util.a.g(this.type, sentryReplayEvent.type) && this.replayType == sentryReplayEvent.replayType && io.sentry.util.a.g(this.replayId, sentryReplayEvent.replayId) && io.sentry.util.a.g(this.urls, sentryReplayEvent.urls) && io.sentry.util.a.g(this.errorIds, sentryReplayEvent.errorIds) && io.sentry.util.a.g(this.traceIds, sentryReplayEvent.traceIds) && io.sentry.util.a.g(this.segmentNames, sentryReplayEvent.segmentNames)) {
                return true;
            }
        }
        return false;
    }

    public List<String> getErrorIds() {
        return this.errorIds;
    }

    public SentryId getReplayId() {
        return this.replayId;
    }

    public Date getReplayStartTimestamp() {
        return this.replayStartTimestamp;
    }

    public ReplayType getReplayType() {
        return this.replayType;
    }

    public int getSegmentId() {
        return this.segmentId;
    }

    public List<String> getSegmentNames() {
        return this.segmentNames;
    }

    public Date getTimestamp() {
        return this.timestamp;
    }

    public List<String> getTraceIds() {
        return this.traceIds;
    }

    public String getType() {
        return this.type;
    }

    public Map<String, Object> getUnknown() {
        return this.unknown;
    }

    public List<String> getUrls() {
        return this.urls;
    }

    public File getVideoFile() {
        return this.videoFile;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.type, this.replayType, this.replayId, Integer.valueOf(this.segmentId), this.urls, this.errorIds, this.traceIds, this.segmentNames});
    }

    @Override // io.sentry.P
    public void serialize(ObjectWriter objectWriter, ILogger iLogger) throws IOException {
        objectWriter.D();
        objectWriter.q("type").u(this.type);
        objectWriter.q(JsonKeys.REPLAY_TYPE).I(iLogger, this.replayType);
        objectWriter.q("segment_id").e(this.segmentId);
        objectWriter.q("timestamp").I(iLogger, this.timestamp);
        if (this.replayId != null) {
            objectWriter.q(JsonKeys.REPLAY_ID).I(iLogger, this.replayId);
        }
        if (this.replayStartTimestamp != null) {
            objectWriter.q(JsonKeys.REPLAY_START_TIMESTAMP).I(iLogger, this.replayStartTimestamp);
        }
        if (this.urls != null) {
            objectWriter.q(JsonKeys.URLS).I(iLogger, this.urls);
        }
        if (this.errorIds != null) {
            objectWriter.q(JsonKeys.ERROR_IDS).I(iLogger, this.errorIds);
        }
        if (this.traceIds != null) {
            objectWriter.q(JsonKeys.TRACE_IDS).I(iLogger, this.traceIds);
        }
        if (this.segmentNames != null) {
            objectWriter.q(JsonKeys.SEGMENT_NAMES).I(iLogger, this.segmentNames);
        }
        new SentryBaseEvent.Serializer().serialize(this, objectWriter, iLogger);
        Map<String, Object> map = this.unknown;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter.q(str).I(iLogger, this.unknown.get(str));
            }
        }
        objectWriter.F();
    }

    public void setErrorIds(List<String> list) {
        this.errorIds = list;
    }

    public void setReplayId(SentryId sentryId) {
        this.replayId = sentryId;
    }

    public void setReplayStartTimestamp(Date date) {
        this.replayStartTimestamp = date;
    }

    public void setReplayType(ReplayType replayType) {
        this.replayType = replayType;
    }

    public void setSegmentId(int i10) {
        this.segmentId = i10;
    }

    public void setSegmentNames(List<String> list) {
        this.segmentNames = list;
    }

    public void setTimestamp(Date date) {
        this.timestamp = date;
    }

    public void setTraceIds(List<String> list) {
        this.traceIds = list;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setUnknown(Map<String, Object> map) {
        this.unknown = map;
    }

    public void setUrls(List<String> list) {
        this.urls = list;
    }

    public void setVideoFile(File file) {
        this.videoFile = file;
    }
}
