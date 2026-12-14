package io.sentry;

import io.sentry.SentryBaseEvent;
import io.sentry.SentryLevel;
import io.sentry.protocol.Message;
import io.sentry.protocol.SentryException;
import io.sentry.protocol.SentryId;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class SentryEvent extends SentryBaseEvent implements P {
    private SentryValues exception;
    private List<String> fingerprint;
    private SentryLevel level;
    private String logger;
    private Message message;
    private Map<String, String> modules;
    private SentryValues threads;
    private Date timestamp;
    private String transaction;
    private Map<String, Object> unknown;

    public static final class Deserializer implements E {
        @Override // io.sentry.E
        public SentryEvent deserialize(ObjectReader objectReader, ILogger iLogger) throws Exception {
            String l02;
            objectReader.D();
            SentryEvent sentryEvent = new SentryEvent();
            SentryBaseEvent.Deserializer deserializer = new SentryBaseEvent.Deserializer();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                l02 = objectReader.l0();
                l02.getClass();
                switch (l02) {
                    case "fingerprint":
                        List list = (List) objectReader.W1();
                        if (list == null) {
                            break;
                        } else {
                            sentryEvent.fingerprint = list;
                            break;
                        }
                    case "threads":
                        objectReader.D();
                        objectReader.l0();
                        sentryEvent.threads = new SentryValues(objectReader.f2(iLogger, new io.sentry.clientreport.a(23)));
                        objectReader.F();
                        break;
                    case "logger":
                        sentryEvent.logger = objectReader.q1();
                        break;
                    case "timestamp":
                        Date q02 = objectReader.q0(iLogger);
                        if (q02 == null) {
                            break;
                        } else {
                            sentryEvent.timestamp = q02;
                            break;
                        }
                    case "level":
                        sentryEvent.level = (SentryLevel) objectReader.C0(iLogger, new SentryLevel.Deserializer());
                        break;
                    case "message":
                        sentryEvent.message = (Message) objectReader.C0(iLogger, new io.sentry.clientreport.a(14));
                        break;
                    case "modules":
                        sentryEvent.modules = io.sentry.util.a.m((Map) objectReader.W1());
                        break;
                    case "exception":
                        objectReader.D();
                        objectReader.l0();
                        sentryEvent.exception = new SentryValues(objectReader.f2(iLogger, new io.sentry.clientreport.a(18)));
                        objectReader.F();
                        break;
                    case "transaction":
                        sentryEvent.transaction = objectReader.q1();
                        break;
                    default:
                        if (!deserializer.deserializeValue(sentryEvent, l02, objectReader, iLogger)) {
                            if (concurrentHashMap == null) {
                                concurrentHashMap = new ConcurrentHashMap();
                            }
                            objectReader.P(iLogger, concurrentHashMap, l02);
                            break;
                        } else {
                            break;
                        }
                }
            }
            sentryEvent.setUnknown(concurrentHashMap);
            objectReader.F();
            return sentryEvent;
        }
    }

    /* loaded from: classes4.dex */
    public static final class JsonKeys {
        public static final String EXCEPTION = "exception";
        public static final String FINGERPRINT = "fingerprint";
        public static final String LEVEL = "level";
        public static final String LOGGER = "logger";
        public static final String MESSAGE = "message";
        public static final String MODULES = "modules";
        public static final String THREADS = "threads";
        public static final String TIMESTAMP = "timestamp";
        public static final String TRANSACTION = "transaction";
    }

    public SentryEvent(SentryId sentryId, Date date) {
        super(sentryId);
        this.timestamp = date;
    }

    public List<SentryException> getExceptions() {
        SentryValues sentryValues = this.exception;
        if (sentryValues == null) {
            return null;
        }
        return sentryValues.a();
    }

    public List<String> getFingerprints() {
        return this.fingerprint;
    }

    public SentryLevel getLevel() {
        return this.level;
    }

    public String getLogger() {
        return this.logger;
    }

    public Message getMessage() {
        return this.message;
    }

    public String getModule(String str) {
        Map<String, String> map = this.modules;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    public Map<String, String> getModules() {
        return this.modules;
    }

    public List<io.sentry.protocol.u> getThreads() {
        SentryValues sentryValues = this.threads;
        if (sentryValues != null) {
            return sentryValues.a();
        }
        return null;
    }

    public Date getTimestamp() {
        return this.timestamp;
    }

    public String getTransaction() {
        return this.transaction;
    }

    public SentryException getUnhandledException() {
        Boolean bool;
        SentryValues sentryValues = this.exception;
        if (sentryValues == null) {
            return null;
        }
        Iterator it = sentryValues.a().iterator();
        while (it.hasNext()) {
            SentryException sentryException = (SentryException) it.next();
            io.sentry.protocol.k kVar = sentryException.f49276f;
            if (kVar != null && (bool = kVar.f49364d) != null && !bool.booleanValue()) {
                return sentryException;
            }
        }
        return null;
    }

    public Map<String, Object> getUnknown() {
        return this.unknown;
    }

    public boolean isCrashed() {
        return getUnhandledException() != null;
    }

    public boolean isErrored() {
        SentryValues sentryValues = this.exception;
        return (sentryValues == null || sentryValues.a().isEmpty()) ? false : true;
    }

    public void removeModule(String str) {
        Map<String, String> map = this.modules;
        if (map != null) {
            map.remove(str);
        }
    }

    @Override // io.sentry.P
    public void serialize(ObjectWriter objectWriter, ILogger iLogger) throws IOException {
        objectWriter.D();
        objectWriter.q("timestamp").I(iLogger, this.timestamp);
        if (this.message != null) {
            objectWriter.q("message").I(iLogger, this.message);
        }
        if (this.logger != null) {
            objectWriter.q(JsonKeys.LOGGER).u(this.logger);
        }
        SentryValues sentryValues = this.threads;
        if (sentryValues != null && !sentryValues.a().isEmpty()) {
            objectWriter.q(JsonKeys.THREADS);
            objectWriter.D();
            objectWriter.q("values").I(iLogger, this.threads.a());
            objectWriter.F();
        }
        SentryValues sentryValues2 = this.exception;
        if (sentryValues2 != null && !sentryValues2.a().isEmpty()) {
            objectWriter.q(JsonKeys.EXCEPTION);
            objectWriter.D();
            objectWriter.q("values").I(iLogger, this.exception.a());
            objectWriter.F();
        }
        if (this.level != null) {
            objectWriter.q("level").I(iLogger, this.level);
        }
        if (this.transaction != null) {
            objectWriter.q(JsonKeys.TRANSACTION).u(this.transaction);
        }
        if (this.fingerprint != null) {
            objectWriter.q("fingerprint").I(iLogger, this.fingerprint);
        }
        if (this.modules != null) {
            objectWriter.q(JsonKeys.MODULES).I(iLogger, this.modules);
        }
        new SentryBaseEvent.Serializer().serialize(this, objectWriter, iLogger);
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

    public void setExceptions(List<SentryException> list) {
        this.exception = new SentryValues(list);
    }

    public void setFingerprints(List<String> list) {
        this.fingerprint = list != null ? new ArrayList(list) : null;
    }

    public void setLevel(SentryLevel sentryLevel) {
        this.level = sentryLevel;
    }

    public void setLogger(String str) {
        this.logger = str;
    }

    public void setMessage(Message message) {
        this.message = message;
    }

    public void setModule(String str, String str2) {
        if (this.modules == null) {
            this.modules = new HashMap();
        }
        this.modules.put(str, str2);
    }

    public void setModules(Map<String, String> map) {
        this.modules = map != null ? new HashMap(map) : null;
    }

    public void setThreads(List<io.sentry.protocol.u> list) {
        this.threads = new SentryValues(list);
    }

    public void setTimestamp(Date date) {
        this.timestamp = date;
    }

    public void setTransaction(String str) {
        this.transaction = str;
    }

    public void setUnknown(Map<String, Object> map) {
        this.unknown = map;
    }

    public SentryEvent(Throwable th2) {
        this();
        this.throwable = th2;
    }

    public SentryEvent() {
        this(new SentryId(), new Date());
    }

    public SentryEvent(Date date) {
        this(new SentryId(), date);
    }
}
