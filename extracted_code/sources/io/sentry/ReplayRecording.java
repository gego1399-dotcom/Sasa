package io.sentry;

import io.sentry.rrweb.RRWebEvent;
import io.sentry.rrweb.RRWebEventType;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class ReplayRecording implements P {
    private List<? extends RRWebEvent> payload;
    private Integer segmentId;
    private Map<String, Object> unknown;

    /* renamed from: io.sentry.ReplayRecording$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$sentry$rrweb$RRWebEventType;
        static final /* synthetic */ int[] $SwitchMap$io$sentry$rrweb$RRWebIncrementalSnapshotEvent$IncrementalSource;

        static {
            int[] iArr = new int[RRWebEventType.values().length];
            $SwitchMap$io$sentry$rrweb$RRWebEventType = iArr;
            try {
                iArr[RRWebEventType.IncrementalSnapshot.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$sentry$rrweb$RRWebEventType[RRWebEventType.Meta.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$sentry$rrweb$RRWebEventType[RRWebEventType.Custom.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[io.sentry.rrweb.c.values().length];
            $SwitchMap$io$sentry$rrweb$RRWebIncrementalSnapshotEvent$IncrementalSource = iArr2;
            try {
                iArr2[io.sentry.rrweb.c.MouseInteraction.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$io$sentry$rrweb$RRWebIncrementalSnapshotEvent$IncrementalSource[io.sentry.rrweb.c.TouchMove.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static final class Deserializer implements E {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x00e0, code lost:
        
            if (r12.equals("breadcrumb") == false) goto L36;
         */
        @Override // io.sentry.E
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public io.sentry.ReplayRecording deserialize(io.sentry.ObjectReader r17, io.sentry.ILogger r18) throws java.lang.Exception {
            /*
                Method dump skipped, instructions count: 402
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.sentry.ReplayRecording.Deserializer.deserialize(io.sentry.ObjectReader, io.sentry.ILogger):io.sentry.ReplayRecording");
        }
    }

    /* loaded from: classes4.dex */
    public static final class JsonKeys {
        public static final String SEGMENT_ID = "segment_id";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ReplayRecording.class == obj.getClass()) {
            ReplayRecording replayRecording = (ReplayRecording) obj;
            if (io.sentry.util.a.g(this.segmentId, replayRecording.segmentId) && io.sentry.util.a.g(this.payload, replayRecording.payload)) {
                return true;
            }
        }
        return false;
    }

    public List<? extends RRWebEvent> getPayload() {
        return this.payload;
    }

    public Integer getSegmentId() {
        return this.segmentId;
    }

    public Map<String, Object> getUnknown() {
        return this.unknown;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.segmentId, this.payload});
    }

    @Override // io.sentry.P
    public void serialize(ObjectWriter objectWriter, ILogger iLogger) throws IOException {
        objectWriter.D();
        if (this.segmentId != null) {
            objectWriter.q("segment_id").C(this.segmentId);
        }
        Map<String, Object> map = this.unknown;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter.q(str).I(iLogger, this.unknown.get(str));
            }
        }
        objectWriter.F();
        objectWriter.E(true);
        if (this.segmentId != null) {
            objectWriter.H();
        }
        List<? extends RRWebEvent> list = this.payload;
        if (list != null) {
            objectWriter.I(iLogger, list);
        }
        objectWriter.E(false);
    }

    public void setPayload(List<? extends RRWebEvent> list) {
        this.payload = list;
    }

    public void setSegmentId(Integer num) {
        this.segmentId = num;
    }

    public void setUnknown(Map<String, Object> map) {
        this.unknown = map;
    }
}
