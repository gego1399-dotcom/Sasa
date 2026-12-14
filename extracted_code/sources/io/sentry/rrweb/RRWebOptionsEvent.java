package io.sentry.rrweb;

import io.sentry.E;
import io.sentry.ILogger;
import io.sentry.ObjectReader;
import io.sentry.ObjectWriter;
import io.sentry.P;
import io.sentry.ScreenshotStrategyType;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayOptions;
import io.sentry.m1;
import io.sentry.protocol.SdkVersion;
import io.sentry.rrweb.RRWebEvent;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public final class RRWebOptionsEvent extends RRWebEvent implements P {
    public static final String EVENT_TAG = "options";
    private Map<String, Object> dataUnknown;
    private Map<String, Object> optionsPayload;
    private String tag;
    private Map<String, Object> unknown;

    public static final class Deserializer implements E {
        private void deserializeData(RRWebOptionsEvent rRWebOptionsEvent, ObjectReader objectReader, ILogger iLogger) throws Exception {
            objectReader.D();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                String l02 = objectReader.l0();
                l02.getClass();
                if (l02.equals(JsonKeys.PAYLOAD)) {
                    deserializePayload(rRWebOptionsEvent, objectReader, iLogger);
                } else if (l02.equals("tag")) {
                    String q12 = objectReader.q1();
                    if (q12 == null) {
                        q12 = "";
                    }
                    rRWebOptionsEvent.tag = q12;
                } else {
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    objectReader.P(iLogger, concurrentHashMap, l02);
                }
            }
            rRWebOptionsEvent.setDataUnknown(concurrentHashMap);
            objectReader.F();
        }

        private void deserializePayload(RRWebOptionsEvent rRWebOptionsEvent, ObjectReader objectReader, ILogger iLogger) throws Exception {
            objectReader.D();
            HashMap hashMap = null;
            while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                String l02 = objectReader.l0();
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                objectReader.P(iLogger, hashMap, l02);
            }
            if (hashMap != null) {
                rRWebOptionsEvent.setOptionsPayload(hashMap);
            }
            objectReader.F();
        }

        @Override // io.sentry.E
        public RRWebOptionsEvent deserialize(ObjectReader objectReader, ILogger iLogger) throws Exception {
            objectReader.D();
            RRWebOptionsEvent rRWebOptionsEvent = new RRWebOptionsEvent();
            RRWebEvent.Deserializer deserializer = new RRWebEvent.Deserializer();
            HashMap hashMap = null;
            while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                String l02 = objectReader.l0();
                l02.getClass();
                if (l02.equals("data")) {
                    deserializeData(rRWebOptionsEvent, objectReader, iLogger);
                } else if (!deserializer.deserializeValue(rRWebOptionsEvent, l02, objectReader, iLogger)) {
                    if (hashMap == null) {
                        hashMap = new HashMap();
                    }
                    objectReader.P(iLogger, hashMap, l02);
                }
            }
            rRWebOptionsEvent.setUnknown(hashMap);
            objectReader.F();
            return rRWebOptionsEvent;
        }
    }

    public static final class JsonKeys {
        public static final String DATA = "data";
        public static final String PAYLOAD = "payload";
    }

    public RRWebOptionsEvent() {
        super(RRWebEventType.Custom);
        this.optionsPayload = new HashMap();
        this.tag = "options";
    }

    private void serializeData(ObjectWriter objectWriter, ILogger iLogger) throws IOException {
        objectWriter.D();
        objectWriter.q("tag").u(this.tag);
        objectWriter.q(JsonKeys.PAYLOAD);
        serializePayload(objectWriter, iLogger);
        Map<String, Object> map = this.dataUnknown;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.dataUnknown.get(str);
                objectWriter.q(str);
                objectWriter.I(iLogger, obj);
            }
        }
        objectWriter.F();
    }

    private void serializePayload(ObjectWriter objectWriter, ILogger iLogger) throws IOException {
        objectWriter.D();
        Map<String, Object> map = this.optionsPayload;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.optionsPayload.get(str);
                objectWriter.q(str);
                objectWriter.I(iLogger, obj);
            }
        }
        objectWriter.F();
    }

    public Map<String, Object> getDataUnknown() {
        return this.dataUnknown;
    }

    public Map<String, Object> getOptionsPayload() {
        return this.optionsPayload;
    }

    public String getTag() {
        return this.tag;
    }

    public Map<String, Object> getUnknown() {
        return this.unknown;
    }

    @Override // io.sentry.P
    public void serialize(ObjectWriter objectWriter, ILogger iLogger) throws IOException {
        objectWriter.D();
        new RRWebEvent.Serializer().serialize(this, objectWriter, iLogger);
        objectWriter.q("data");
        serializeData(objectWriter, iLogger);
        Map<String, Object> map = this.unknown;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.unknown.get(str);
                objectWriter.q(str);
                objectWriter.I(iLogger, obj);
            }
        }
        objectWriter.F();
    }

    public void setDataUnknown(Map<String, Object> map) {
        this.dataUnknown = map;
    }

    public void setOptionsPayload(Map<String, Object> map) {
        this.optionsPayload = map;
    }

    public void setTag(String str) {
        this.tag = str;
    }

    public void setUnknown(Map<String, Object> map) {
        this.unknown = map;
    }

    public RRWebOptionsEvent(SentryOptions sentryOptions) {
        this();
        String str;
        SdkVersion sdkVersion = sentryOptions.getSdkVersion();
        if (sdkVersion != null) {
            this.optionsPayload.put("nativeSdkName", sdkVersion.getName());
            this.optionsPayload.put("nativeSdkVersion", sdkVersion.getVersion());
        }
        SentryReplayOptions sessionReplay = sentryOptions.getSessionReplay();
        this.optionsPayload.put("errorSampleRate", sessionReplay.getOnErrorSampleRate());
        this.optionsPayload.put("sessionSampleRate", sessionReplay.getSessionSampleRate());
        this.optionsPayload.put("maskAllImages", Boolean.valueOf(sessionReplay.getMaskViewClasses().contains(m1.IMAGE_VIEW_CLASS_NAME)));
        this.optionsPayload.put("maskAllText", Boolean.valueOf(sessionReplay.getMaskViewClasses().contains(m1.TEXT_VIEW_CLASS_NAME)));
        this.optionsPayload.put("quality", sessionReplay.getQuality().serializedName());
        this.optionsPayload.put("maskedViewClasses", sessionReplay.getMaskViewClasses());
        this.optionsPayload.put("unmaskedViewClasses", sessionReplay.getUnmaskViewClasses());
        if (sessionReplay.getScreenshotStrategy() == ScreenshotStrategyType.PIXEL_COPY) {
            str = "pixelCopy";
        } else {
            str = "canvas";
        }
        this.optionsPayload.put("screenshotStrategy", str);
        this.optionsPayload.put("networkDetailHasUrls", Boolean.valueOf(!sessionReplay.getNetworkDetailAllowUrls().isEmpty()));
        if (sessionReplay.getNetworkDetailAllowUrls().isEmpty()) {
            return;
        }
        this.optionsPayload.put("networkDetailAllowUrls", sessionReplay.getNetworkDetailAllowUrls());
        this.optionsPayload.put("networkRequestHeaders", sessionReplay.getNetworkRequestHeaders());
        this.optionsPayload.put("networkResponseHeaders", sessionReplay.getNetworkResponseHeaders());
        this.optionsPayload.put("networkCaptureBodies", Boolean.valueOf(sessionReplay.isNetworkCaptureBodies()));
        if (sessionReplay.getNetworkDetailDenyUrls().isEmpty()) {
            return;
        }
        this.optionsPayload.put("networkDetailDenyUrls", sessionReplay.getNetworkDetailDenyUrls());
    }
}
