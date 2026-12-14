package io.sentry;

import com.huawei.hms.actions.SearchIntents;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryLevel;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class Breadcrumb implements P, Comparable<Breadcrumb> {
    private static final Map<String, Object> EMPTY_DATA = Collections.EMPTY_MAP;
    private String category;
    private volatile Map<String, Object> data;
    private SentryLevel level;
    private String message;
    private final Long nanos;
    private String origin;
    private Date timestamp;
    private final Long timestampMs;
    private String type;
    private Map<String, Object> unknown;

    public static final class Deserializer implements E {
        @Override // io.sentry.E
        public Breadcrumb deserialize(ObjectReader objectReader, ILogger iLogger) throws Exception {
            String l02;
            objectReader.D();
            Date date = new Date();
            String str = null;
            String str2 = null;
            ConcurrentHashMap concurrentHashMap = null;
            String str3 = null;
            String str4 = null;
            SentryLevel sentryLevel = null;
            ConcurrentHashMap concurrentHashMap2 = null;
            while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                l02 = objectReader.l0();
                l02.getClass();
                switch (l02) {
                    case "origin":
                        str4 = objectReader.q1();
                        break;
                    case "data":
                        ConcurrentHashMap m = io.sentry.util.a.m((Map) objectReader.W1());
                        if (m != null && !m.isEmpty()) {
                            concurrentHashMap = m;
                            break;
                        }
                        break;
                    case "type":
                        str2 = objectReader.q1();
                        break;
                    case "category":
                        str3 = objectReader.q1();
                        break;
                    case "timestamp":
                        Date q02 = objectReader.q0(iLogger);
                        if (q02 == null) {
                            break;
                        } else {
                            date = q02;
                            break;
                        }
                    case "level":
                        try {
                            sentryLevel = new SentryLevel.Deserializer().deserialize(objectReader, iLogger);
                            break;
                        } catch (Exception e10) {
                            iLogger.h(SentryLevel.ERROR, e10, "Error when deserializing SentryLevel", new Object[0]);
                            break;
                        }
                    case "message":
                        str = objectReader.q1();
                        break;
                    default:
                        if (concurrentHashMap2 == null) {
                            concurrentHashMap2 = new ConcurrentHashMap();
                        }
                        objectReader.P(iLogger, concurrentHashMap2, l02);
                        break;
                }
            }
            Breadcrumb breadcrumb = new Breadcrumb(date);
            breadcrumb.message = str;
            breadcrumb.type = str2;
            if (concurrentHashMap != null) {
                breadcrumb.data = concurrentHashMap;
            }
            breadcrumb.category = str3;
            breadcrumb.origin = str4;
            breadcrumb.level = sentryLevel;
            breadcrumb.setUnknown(concurrentHashMap2);
            objectReader.F();
            return breadcrumb;
        }
    }

    /* loaded from: classes4.dex */
    public static final class JsonKeys {
        public static final String CATEGORY = "category";
        public static final String DATA = "data";
        public static final String LEVEL = "level";
        public static final String MESSAGE = "message";
        public static final String ORIGIN = "origin";
        public static final String TIMESTAMP = "timestamp";
        public static final String TYPE = "type";
    }

    public Breadcrumb(Date date) {
        this.data = EMPTY_DATA;
        this.nanos = Long.valueOf(System.nanoTime());
        this.timestamp = date;
        this.timestampMs = null;
    }

    private static boolean breadcrumbEquals(Breadcrumb breadcrumb, Breadcrumb breadcrumb2) {
        return breadcrumb.getTimestamp().getTime() == breadcrumb2.getTimestamp().getTime() && io.sentry.util.a.g(breadcrumb.message, breadcrumb2.message) && io.sentry.util.a.g(breadcrumb.type, breadcrumb2.type) && io.sentry.util.a.g(breadcrumb.category, breadcrumb2.category) && io.sentry.util.a.g(breadcrumb.origin, breadcrumb2.origin) && breadcrumb.level == breadcrumb2.level;
    }

    private static int breadcrumbHashCode(Breadcrumb breadcrumb) {
        return Arrays.hashCode(new Object[]{Long.valueOf(breadcrumb.getTimestamp().getTime()), breadcrumb.message, breadcrumb.type, breadcrumb.category, breadcrumb.origin, breadcrumb.level});
    }

    public static Breadcrumb debug(String str) {
        Breadcrumb breadcrumb = new Breadcrumb();
        breadcrumb.setType("debug");
        breadcrumb.setMessage(str);
        breadcrumb.setLevel(SentryLevel.DEBUG);
        return breadcrumb;
    }

    public static Breadcrumb error(String str) {
        Breadcrumb breadcrumb = new Breadcrumb();
        breadcrumb.setType(UiComponentContainer.RESULT_ERROR);
        breadcrumb.setMessage(str);
        breadcrumb.setLevel(SentryLevel.ERROR);
        return breadcrumb;
    }

    public static Breadcrumb fromMap(Map<String, Object> map, SentryOptions sentryOptions) {
        Object value;
        Date J02;
        Date date = new Date();
        String str = null;
        String str2 = null;
        ConcurrentHashMap concurrentHashMap = null;
        String str3 = null;
        String str4 = null;
        SentryLevel sentryLevel = null;
        ConcurrentHashMap concurrentHashMap2 = null;
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            value = entry.getValue();
            String key = entry.getKey();
            key.getClass();
            switch (key) {
                case "origin":
                    if (value instanceof String) {
                        str4 = (String) value;
                        break;
                    } else {
                        str4 = null;
                        break;
                    }
                case "data":
                    Map map2 = value instanceof Map ? (Map) value : null;
                    if (map2 != null) {
                        for (Map.Entry entry2 : map2.entrySet()) {
                            if (!(entry2.getKey() instanceof String) || entry2.getValue() == null) {
                                sentryOptions.getLogger().n(SentryLevel.WARNING, "Invalid key or null value in data map.", new Object[0]);
                            } else {
                                if (concurrentHashMap == null) {
                                    concurrentHashMap = new ConcurrentHashMap();
                                }
                                concurrentHashMap.put((String) entry2.getKey(), entry2.getValue());
                            }
                        }
                        break;
                    } else {
                        break;
                    }
                    break;
                case "type":
                    if (value instanceof String) {
                        str2 = (String) value;
                        break;
                    } else {
                        str2 = null;
                        break;
                    }
                case "category":
                    if (value instanceof String) {
                        str3 = (String) value;
                        break;
                    } else {
                        str3 = null;
                        break;
                    }
                case "timestamp":
                    if ((value instanceof String) && (J02 = ObjectReader.J0((String) value, sentryOptions.getLogger())) != null) {
                        date = J02;
                        break;
                    }
                    break;
                case "level":
                    String str5 = value instanceof String ? (String) value : null;
                    if (str5 != null) {
                        try {
                            sentryLevel = SentryLevel.valueOf(str5.toUpperCase(Locale.ROOT));
                            break;
                        } catch (Exception unused) {
                            break;
                        }
                    } else {
                        break;
                    }
                case "message":
                    if (value instanceof String) {
                        str = (String) value;
                        break;
                    } else {
                        str = null;
                        break;
                    }
                default:
                    if (concurrentHashMap2 == null) {
                        concurrentHashMap2 = new ConcurrentHashMap();
                    }
                    concurrentHashMap2.put(entry.getKey(), entry.getValue());
                    break;
            }
        }
        Breadcrumb breadcrumb = new Breadcrumb(date);
        breadcrumb.message = str;
        breadcrumb.type = str2;
        if (concurrentHashMap != null) {
            breadcrumb.data = concurrentHashMap;
        }
        breadcrumb.category = str3;
        breadcrumb.origin = str4;
        breadcrumb.level = sentryLevel;
        breadcrumb.setUnknown(concurrentHashMap2);
        return breadcrumb;
    }

    private Map<String, Object> getOrCreateData() {
        Map<String, Object> map;
        Map<String, Object> map2 = this.data;
        Map<String, Object> map3 = EMPTY_DATA;
        if (map2 != map3) {
            return map2;
        }
        synchronized (this) {
            try {
                map = this.data;
                if (map == map3) {
                    map = new ConcurrentHashMap<>();
                    this.data = map;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return map;
    }

    public static Breadcrumb graphqlDataFetcher(String str, String str2, String str3, String str4) {
        Breadcrumb breadcrumb = new Breadcrumb();
        breadcrumb.setType("graphql");
        breadcrumb.setCategory("graphql.fetcher");
        if (str != null) {
            breadcrumb.setData("path", str);
        }
        if (str2 != null) {
            breadcrumb.setData("field", str2);
        }
        if (str3 != null) {
            breadcrumb.setData("type", str3);
        }
        if (str4 != null) {
            breadcrumb.setData("object_type", str4);
        }
        return breadcrumb;
    }

    public static Breadcrumb graphqlDataLoader(Iterable<?> iterable, Class<?> cls, Class<?> cls2, String str) {
        Breadcrumb breadcrumb = new Breadcrumb();
        breadcrumb.setType("graphql");
        breadcrumb.setCategory("graphql.data_loader");
        ArrayList arrayList = new ArrayList();
        Iterator<?> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toString());
        }
        breadcrumb.setData("keys", arrayList);
        if (cls != null) {
            breadcrumb.setData("key_type", cls.getName());
        }
        if (cls2 != null) {
            breadcrumb.setData("value_type", cls2.getName());
        }
        if (str != null) {
            breadcrumb.setData("name", str);
        }
        return breadcrumb;
    }

    public static Breadcrumb graphqlOperation(String str, String str2, String str3) {
        Breadcrumb breadcrumb = new Breadcrumb();
        breadcrumb.setType("graphql");
        if (str != null) {
            breadcrumb.setData("operation_name", str);
        }
        if (str2 != null) {
            breadcrumb.setData("operation_type", str2);
            breadcrumb.setCategory(str2);
        } else {
            breadcrumb.setCategory("graphql.operation");
        }
        if (str3 != null) {
            breadcrumb.setData("operation_id", str3);
        }
        return breadcrumb;
    }

    public static Breadcrumb http(String str, String str2) {
        Breadcrumb breadcrumb = new Breadcrumb();
        Rd.E H4 = Ol.d.H(str);
        breadcrumb.setType("http");
        breadcrumb.setCategory("http");
        if (H4.d() != null) {
            breadcrumb.setData("url", H4.d());
        }
        breadcrumb.setData("method", str2.toUpperCase(Locale.ROOT));
        if (H4.c() != null) {
            breadcrumb.setData("http.query", H4.c());
        }
        if (H4.b() != null) {
            breadcrumb.setData("http.fragment", H4.b());
        }
        return breadcrumb;
    }

    private static boolean httpBreadcrumbEquals(Breadcrumb breadcrumb, Breadcrumb breadcrumb2) {
        return breadcrumbEquals(breadcrumb, breadcrumb2) && io.sentry.util.a.g(breadcrumb.getData("status_code"), breadcrumb2.getData("status_code")) && io.sentry.util.a.g(breadcrumb.getData("url"), breadcrumb2.getData("url")) && io.sentry.util.a.g(breadcrumb.getData("method"), breadcrumb2.getData("method")) && io.sentry.util.a.g(breadcrumb.getData("http.fragment"), breadcrumb2.getData("http.fragment")) && io.sentry.util.a.g(breadcrumb.getData("http.query"), breadcrumb2.getData("http.query"));
    }

    private static int httpBreadcrumbHashCode(Breadcrumb breadcrumb) {
        return Arrays.hashCode(new Object[]{Long.valueOf(breadcrumb.getTimestamp().getTime()), breadcrumb.message, breadcrumb.type, breadcrumb.category, breadcrumb.origin, breadcrumb.level, breadcrumb.getData("status_code"), breadcrumb.getData("url"), breadcrumb.getData("method"), breadcrumb.getData("http.fragment"), breadcrumb.getData("http.query")});
    }

    public static Breadcrumb info(String str) {
        Breadcrumb breadcrumb = new Breadcrumb();
        breadcrumb.setType("info");
        breadcrumb.setMessage(str);
        breadcrumb.setLevel(SentryLevel.INFO);
        return breadcrumb;
    }

    private static SentryLevel levelFromHttpStatusCode(Integer num) {
        if (io.sentry.util.c.a(num.intValue())) {
            return SentryLevel.WARNING;
        }
        if (io.sentry.util.c.b(num.intValue())) {
            return SentryLevel.ERROR;
        }
        return null;
    }

    public static Breadcrumb navigation(String str, String str2) {
        Breadcrumb breadcrumb = new Breadcrumb();
        breadcrumb.setCategory("navigation");
        breadcrumb.setType("navigation");
        breadcrumb.setData(RemoteMessageConst.FROM, str);
        breadcrumb.setData(RemoteMessageConst.TO, str2);
        return breadcrumb;
    }

    public static Breadcrumb query(String str) {
        Breadcrumb breadcrumb = new Breadcrumb();
        breadcrumb.setType(SearchIntents.EXTRA_QUERY);
        breadcrumb.setMessage(str);
        return breadcrumb;
    }

    public static Breadcrumb transaction(String str) {
        Breadcrumb breadcrumb = new Breadcrumb();
        breadcrumb.setType("default");
        breadcrumb.setCategory("sentry.transaction");
        breadcrumb.setMessage(str);
        return breadcrumb;
    }

    public static Breadcrumb ui(String str, String str2) {
        Breadcrumb breadcrumb = new Breadcrumb();
        breadcrumb.setType("default");
        breadcrumb.setCategory("ui." + str);
        breadcrumb.setMessage(str2);
        return breadcrumb;
    }

    public static Breadcrumb user(String str, String str2) {
        Breadcrumb breadcrumb = new Breadcrumb();
        breadcrumb.setType(SentryBaseEvent.JsonKeys.USER);
        breadcrumb.setCategory(str);
        breadcrumb.setMessage(str2);
        return breadcrumb;
    }

    public static Breadcrumb userInteraction(String str, String str2, String str3) {
        return userInteraction(str, str2, str3, Collections.EMPTY_MAP);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Breadcrumb.class != obj.getClass()) {
            return false;
        }
        Breadcrumb breadcrumb = (Breadcrumb) obj;
        return "http".equals(this.type) ? httpBreadcrumbEquals(this, breadcrumb) : breadcrumbEquals(this, breadcrumb);
    }

    public String getCategory() {
        return this.category;
    }

    public Map<String, Object> getData() {
        return getOrCreateData();
    }

    public SentryLevel getLevel() {
        return this.level;
    }

    public String getMessage() {
        return this.message;
    }

    public String getOrigin() {
        return this.origin;
    }

    public Date getTimestamp() {
        Date date = this.timestamp;
        if (date != null) {
            return date;
        }
        Long l10 = this.timestampMs;
        if (l10 == null) {
            throw new IllegalStateException("No timestamp set for breadcrumb");
        }
        Date date2 = new Date(l10.longValue());
        this.timestamp = date2;
        return date2;
    }

    public String getType() {
        return this.type;
    }

    public Map<String, Object> getUnknown() {
        return this.unknown;
    }

    public int hashCode() {
        return "http".equals(this.type) ? httpBreadcrumbHashCode(this) : breadcrumbHashCode(this);
    }

    public void removeData(String str) {
        Map<String, Object> map;
        if (str == null || (map = this.data) == EMPTY_DATA) {
            return;
        }
        map.remove(str);
    }

    @Override // io.sentry.P
    public void serialize(ObjectWriter objectWriter, ILogger iLogger) throws IOException {
        objectWriter.D();
        ObjectWriter q5 = objectWriter.q("timestamp");
        Long l10 = this.timestampMs;
        q5.u(l10 != null ? Vb.c.F(l10.longValue()) : Vb.c.E(getTimestamp()));
        if (this.message != null) {
            objectWriter.q("message").u(this.message);
        }
        if (this.type != null) {
            objectWriter.q("type").u(this.type);
        }
        objectWriter.q("data").I(iLogger, this.data);
        if (this.category != null) {
            objectWriter.q(JsonKeys.CATEGORY).u(this.category);
        }
        if (this.origin != null) {
            objectWriter.q("origin").u(this.origin);
        }
        if (this.level != null) {
            objectWriter.q("level").I(iLogger, this.level);
        }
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

    public void setCategory(String str) {
        this.category = str;
    }

    public void setData(String str, Object obj) {
        if (str == null) {
            return;
        }
        if (obj == null) {
            removeData(str);
        } else {
            getOrCreateData().put(str, obj);
        }
    }

    public void setLevel(SentryLevel sentryLevel) {
        this.level = sentryLevel;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setOrigin(String str) {
        this.origin = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setUnknown(Map<String, Object> map) {
        this.unknown = map;
    }

    public static Breadcrumb userInteraction(String str, String str2, String str3, String str4, Map<String, Object> map) {
        Breadcrumb breadcrumb = new Breadcrumb();
        breadcrumb.setType(SentryBaseEvent.JsonKeys.USER);
        breadcrumb.setCategory("ui." + str);
        if (str2 != null) {
            breadcrumb.setData("view.id", str2);
        }
        if (str3 != null) {
            breadcrumb.setData("view.class", str3);
        }
        if (str4 != null) {
            breadcrumb.setData("view.tag", str4);
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            breadcrumb.setData(entry.getKey(), entry.getValue());
        }
        breadcrumb.setLevel(SentryLevel.INFO);
        return breadcrumb;
    }

    @Override // java.lang.Comparable
    public int compareTo(Breadcrumb breadcrumb) {
        return this.nanos.compareTo(breadcrumb.nanos);
    }

    public Object getData(String str) {
        if (str == null) {
            return null;
        }
        return this.data.get(str);
    }

    public Breadcrumb(long j10) {
        this.data = EMPTY_DATA;
        this.nanos = Long.valueOf(System.nanoTime());
        this.timestampMs = Long.valueOf(j10);
        this.timestamp = null;
    }

    public Breadcrumb(Breadcrumb breadcrumb) {
        ConcurrentHashMap m;
        this.data = EMPTY_DATA;
        this.nanos = Long.valueOf(System.nanoTime());
        this.timestamp = breadcrumb.timestamp;
        this.timestampMs = breadcrumb.timestampMs;
        this.message = breadcrumb.message;
        this.type = breadcrumb.type;
        this.category = breadcrumb.category;
        this.origin = breadcrumb.origin;
        if (!breadcrumb.data.isEmpty() && (m = io.sentry.util.a.m(breadcrumb.data)) != null) {
            this.data = m;
        }
        this.unknown = io.sentry.util.a.m(breadcrumb.unknown);
        this.level = breadcrumb.level;
    }

    public static Breadcrumb userInteraction(String str, String str2, String str3, Map<String, Object> map) {
        return userInteraction(str, str2, str3, null, map);
    }

    public static Breadcrumb http(String str, String str2, Integer num) {
        Breadcrumb http = http(str, str2);
        if (num != null) {
            http.setData("status_code", num);
            http.setLevel(levelFromHttpStatusCode(num));
        }
        return http;
    }

    public Breadcrumb() {
        this(System.currentTimeMillis());
    }

    public Breadcrumb(String str) {
        this();
        this.message = str;
    }
}
