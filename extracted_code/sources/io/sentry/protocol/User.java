package io.sentry.protocol;

import io.sentry.E;
import io.sentry.ILogger;
import io.sentry.ObjectReader;
import io.sentry.ObjectWriter;
import io.sentry.P;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class User implements P {
    private Map<String, String> data;
    private String email;
    private Geo geo;

    /* renamed from: id, reason: collision with root package name */
    private String f49285id;
    private String ipAddress;

    @Deprecated
    private String name;
    private Map<String, Object> unknown;
    private String username;

    public static final class Deserializer implements E {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // io.sentry.E
        public User deserialize(ObjectReader objectReader, ILogger iLogger) throws Exception {
            char c2;
            boolean z5;
            objectReader.D();
            User user = new User();
            AbstractMap abstractMap = null;
            while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                String l02 = objectReader.l0();
                l02.getClass();
                switch (l02.hashCode()) {
                    case -265713450:
                        if (l02.equals("username")) {
                            c2 = 0;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 3355:
                        if (l02.equals(JsonKeys.ID)) {
                            c2 = 1;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 102225:
                        if (l02.equals(JsonKeys.GEO)) {
                            c2 = 2;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 3076010:
                        if (l02.equals("data")) {
                            c2 = 3;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 3373707:
                        if (l02.equals("name")) {
                            c2 = 4;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 96619420:
                        if (l02.equals("email")) {
                            c2 = 5;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 1480014044:
                        if (l02.equals(JsonKeys.IP_ADDRESS)) {
                            c2 = 6;
                            break;
                        }
                        c2 = 65535;
                        break;
                    default:
                        c2 = 65535;
                        break;
                }
                switch (c2) {
                    case 0:
                        user.username = objectReader.q1();
                        break;
                    case 1:
                        user.f49285id = objectReader.q1();
                        break;
                    case 2:
                        objectReader.D();
                        Geo geo = new Geo();
                        ConcurrentHashMap concurrentHashMap = null;
                        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                            String l03 = objectReader.l0();
                            l03.getClass();
                            switch (l03.hashCode()) {
                                case -934795532:
                                    if (l03.equals("region")) {
                                        z5 = false;
                                        break;
                                    }
                                    z5 = -1;
                                    break;
                                case 3053931:
                                    if (l03.equals("city")) {
                                        z5 = true;
                                        break;
                                    }
                                    z5 = -1;
                                    break;
                                case 1481071862:
                                    if (l03.equals("country_code")) {
                                        z5 = 2;
                                        break;
                                    }
                                    z5 = -1;
                                    break;
                                default:
                                    z5 = -1;
                                    break;
                            }
                            switch (z5) {
                                case false:
                                    geo.f49253c = objectReader.q1();
                                    break;
                                case true:
                                    geo.f49251a = objectReader.q1();
                                    break;
                                case true:
                                    geo.f49252b = objectReader.q1();
                                    break;
                                default:
                                    if (concurrentHashMap == null) {
                                        concurrentHashMap = new ConcurrentHashMap();
                                    }
                                    objectReader.P(iLogger, concurrentHashMap, l03);
                                    break;
                            }
                        }
                        geo.f49254d = concurrentHashMap;
                        objectReader.F();
                        user.geo = geo;
                        break;
                    case 3:
                        user.data = io.sentry.util.a.m((Map) objectReader.W1());
                        break;
                    case 4:
                        user.name = objectReader.q1();
                        break;
                    case 5:
                        user.email = objectReader.q1();
                        break;
                    case 6:
                        user.ipAddress = objectReader.q1();
                        break;
                    default:
                        if (abstractMap == null) {
                            abstractMap = new ConcurrentHashMap();
                        }
                        objectReader.P(iLogger, abstractMap, l02);
                        break;
                }
            }
            user.setUnknown(abstractMap);
            objectReader.F();
            return user;
        }
    }

    /* loaded from: classes4.dex */
    public static final class JsonKeys {
        public static final String DATA = "data";
        public static final String EMAIL = "email";
        public static final String GEO = "geo";
        public static final String ID = "id";
        public static final String IP_ADDRESS = "ip_address";
        public static final String NAME = "name";
        public static final String USERNAME = "username";
    }

    public User() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static User fromMap(Map<String, Object> map, SentryOptions sentryOptions) {
        char c2;
        boolean z5;
        User user = new User();
        ConcurrentHashMap concurrentHashMap = null;
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            Object value = entry.getValue();
            String key = entry.getKey();
            key.getClass();
            switch (key.hashCode()) {
                case -265713450:
                    if (key.equals("username")) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 3355:
                    if (key.equals(JsonKeys.ID)) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 102225:
                    if (key.equals(JsonKeys.GEO)) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 3076010:
                    if (key.equals("data")) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 3373707:
                    if (key.equals("name")) {
                        c2 = 4;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 96619420:
                    if (key.equals("email")) {
                        c2 = 5;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1480014044:
                    if (key.equals(JsonKeys.IP_ADDRESS)) {
                        c2 = 6;
                        break;
                    }
                    c2 = 65535;
                    break;
                default:
                    c2 = 65535;
                    break;
            }
            switch (c2) {
                case 0:
                    user.username = value instanceof String ? (String) value : null;
                    break;
                case 1:
                    user.f49285id = value instanceof String ? (String) value : null;
                    break;
                case 2:
                    Map map2 = value instanceof Map ? (Map) value : null;
                    if (map2 != null) {
                        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
                        for (Map.Entry entry2 : map2.entrySet()) {
                            if (!(entry2.getKey() instanceof String) || entry2.getValue() == null) {
                                sentryOptions.getLogger().n(SentryLevel.WARNING, "Invalid key type in gep map.", new Object[0]);
                            } else {
                                concurrentHashMap2.put((String) entry2.getKey(), entry2.getValue());
                            }
                        }
                        Geo geo = new Geo();
                        for (Map.Entry entry3 : concurrentHashMap2.entrySet()) {
                            Object value2 = entry3.getValue();
                            String str = (String) entry3.getKey();
                            str.getClass();
                            switch (str.hashCode()) {
                                case -934795532:
                                    if (str.equals("region")) {
                                        z5 = false;
                                        break;
                                    }
                                    z5 = -1;
                                    break;
                                case 3053931:
                                    if (str.equals("city")) {
                                        z5 = true;
                                        break;
                                    }
                                    z5 = -1;
                                    break;
                                case 1481071862:
                                    if (str.equals("country_code")) {
                                        z5 = 2;
                                        break;
                                    }
                                    z5 = -1;
                                    break;
                                default:
                                    z5 = -1;
                                    break;
                            }
                            switch (z5) {
                                case false:
                                    geo.f49253c = value2 instanceof String ? (String) value2 : null;
                                    break;
                                case true:
                                    geo.f49251a = value2 instanceof String ? (String) value2 : null;
                                    break;
                                case true:
                                    geo.f49252b = value2 instanceof String ? (String) value2 : null;
                                    break;
                            }
                        }
                        user.geo = geo;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    Map map3 = value instanceof Map ? (Map) value : null;
                    if (map3 != null) {
                        ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap();
                        for (Map.Entry entry4 : map3.entrySet()) {
                            if (!(entry4.getKey() instanceof String) || entry4.getValue() == null) {
                                sentryOptions.getLogger().n(SentryLevel.WARNING, "Invalid key or null value in data map.", new Object[0]);
                            } else {
                                concurrentHashMap3.put((String) entry4.getKey(), entry4.getValue().toString());
                            }
                        }
                        user.data = concurrentHashMap3;
                        break;
                    } else {
                        break;
                    }
                    break;
                case 4:
                    user.name = value instanceof String ? (String) value : null;
                    break;
                case 5:
                    user.email = value instanceof String ? (String) value : null;
                    break;
                case 6:
                    user.ipAddress = value instanceof String ? (String) value : null;
                    break;
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    concurrentHashMap.put(entry.getKey(), entry.getValue());
                    break;
            }
        }
        user.unknown = concurrentHashMap;
        return user;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && User.class == obj.getClass()) {
            User user = (User) obj;
            if (io.sentry.util.a.g(this.email, user.email) && io.sentry.util.a.g(this.f49285id, user.f49285id) && io.sentry.util.a.g(this.username, user.username) && io.sentry.util.a.g(this.ipAddress, user.ipAddress)) {
                return true;
            }
        }
        return false;
    }

    public Map<String, String> getData() {
        return this.data;
    }

    public String getEmail() {
        return this.email;
    }

    public Geo getGeo() {
        return this.geo;
    }

    public String getId() {
        return this.f49285id;
    }

    public String getIpAddress() {
        return this.ipAddress;
    }

    @Deprecated
    public String getName() {
        return this.name;
    }

    public Map<String, Object> getUnknown() {
        return this.unknown;
    }

    public String getUsername() {
        return this.username;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.email, this.f49285id, this.username, this.ipAddress});
    }

    @Override // io.sentry.P
    public void serialize(ObjectWriter objectWriter, ILogger iLogger) throws IOException {
        objectWriter.D();
        if (this.email != null) {
            objectWriter.q("email").u(this.email);
        }
        if (this.f49285id != null) {
            objectWriter.q(JsonKeys.ID).u(this.f49285id);
        }
        if (this.username != null) {
            objectWriter.q("username").u(this.username);
        }
        if (this.ipAddress != null) {
            objectWriter.q(JsonKeys.IP_ADDRESS).u(this.ipAddress);
        }
        if (this.name != null) {
            objectWriter.q("name").u(this.name);
        }
        if (this.geo != null) {
            objectWriter.q(JsonKeys.GEO);
            this.geo.serialize(objectWriter, iLogger);
        }
        if (this.data != null) {
            objectWriter.q("data").I(iLogger, this.data);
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

    public void setData(Map<String, String> map) {
        this.data = io.sentry.util.a.m(map);
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setGeo(Geo geo) {
        this.geo = geo;
    }

    public void setId(String str) {
        this.f49285id = str;
    }

    public void setIpAddress(String str) {
        this.ipAddress = str;
    }

    @Deprecated
    public void setName(String str) {
        this.name = str;
    }

    public void setUnknown(Map<String, Object> map) {
        this.unknown = map;
    }

    public void setUsername(String str) {
        this.username = str;
    }

    public User(User user) {
        this.email = user.email;
        this.username = user.username;
        this.f49285id = user.f49285id;
        this.ipAddress = user.ipAddress;
        this.name = user.name;
        this.geo = user.geo;
        this.data = io.sentry.util.a.m(user.data);
        this.unknown = io.sentry.util.a.m(user.unknown);
    }
}
