package com.checkout.components.insight.data.dto;

import Ig.E;
import Ig.M;
import Ig.r;
import Ig.w;
import Ig.y;
import Kg.f;
import java.lang.reflect.Constructor;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/insight/data/dto/EventData_ProductEventJsonAdapter;", "LIg/r;", "Lcom/checkout/components/insight/data/dto/EventData$ProductEvent;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "insight_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class EventData_ProductEventJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f25937o;

    /* renamed from: p, reason: collision with root package name */
    public final r f25938p;

    /* renamed from: q, reason: collision with root package name */
    public final r f25939q;

    /* renamed from: r, reason: collision with root package name */
    public volatile Constructor f25940r;

    public EventData_ProductEventJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("timestamp", "payment_session_id", "entity_id", "processing_channel_id", "mobile_session_id", "device_data", "version", "event", "properties");
        u uVar = u.f50854a;
        this.f25937o = moshi.b(String.class, uVar, "timestamp");
        this.f25938p = moshi.b(DeviceData.class, uVar, "deviceData");
        this.f25939q = moshi.b(Properties.class, uVar, "properties");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        String str;
        Intrinsics.d(reader, "reader");
        reader.D();
        int i10 = -1;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        DeviceData deviceData = null;
        String str7 = null;
        String str8 = null;
        Properties properties = null;
        while (true) {
            String str9 = str2;
            String str10 = str3;
            String str11 = str4;
            String str12 = str5;
            String str13 = str6;
            DeviceData deviceData2 = deviceData;
            String str14 = str7;
            String str15 = str8;
            Properties properties2 = properties;
            if (!reader.hasNext()) {
                reader.F();
                if (i10 == -257) {
                    if (str9 == null) {
                        throw f.g("timestamp", "timestamp", reader);
                    }
                    if (str10 == null) {
                        throw f.g("paymentSessionId", "payment_session_id", reader);
                    }
                    if (str11 == null) {
                        throw f.g("entityId", "entity_id", reader);
                    }
                    if (str12 == null) {
                        throw f.g("processingChannelId", "processing_channel_id", reader);
                    }
                    if (str13 == null) {
                        throw f.g("mobileSessionId", "mobile_session_id", reader);
                    }
                    if (deviceData2 == null) {
                        throw f.g("deviceData", "device_data", reader);
                    }
                    if (str14 == null) {
                        throw f.g("version", "version", reader);
                    }
                    if (str15 != null) {
                        return new EventData$ProductEvent(str9, str10, str11, str12, str13, deviceData2, str14, str15, properties2);
                    }
                    throw f.g("event", "event", reader);
                }
                int i11 = i10;
                Constructor constructor = this.f25940r;
                if (constructor == null) {
                    str = "timestamp";
                    constructor = EventData$ProductEvent.class.getDeclaredConstructor(String.class, String.class, String.class, String.class, String.class, DeviceData.class, String.class, String.class, Properties.class, Integer.TYPE, f.f9238c);
                    this.f25940r = constructor;
                    Intrinsics.c(constructor, "also(...)");
                } else {
                    str = "timestamp";
                }
                if (str9 == null) {
                    String str16 = str;
                    throw f.g(str16, str16, reader);
                }
                if (str10 == null) {
                    throw f.g("paymentSessionId", "payment_session_id", reader);
                }
                if (str11 == null) {
                    throw f.g("entityId", "entity_id", reader);
                }
                if (str12 == null) {
                    throw f.g("processingChannelId", "processing_channel_id", reader);
                }
                if (str13 == null) {
                    throw f.g("mobileSessionId", "mobile_session_id", reader);
                }
                if (deviceData2 == null) {
                    throw f.g("deviceData", "device_data", reader);
                }
                if (str14 == null) {
                    throw f.g("version", "version", reader);
                }
                if (str15 == null) {
                    throw f.g("event", "event", reader);
                }
                Object newInstance = constructor.newInstance(str9, str10, str11, str12, str13, deviceData2, str14, str15, properties2, Integer.valueOf(i11), null);
                Intrinsics.c(newInstance, "newInstance(...)");
                return (EventData$ProductEvent) newInstance;
            }
            int i12 = i10;
            switch (reader.h(this.n)) {
                case -1:
                    reader.j();
                    reader.N();
                    i10 = i12;
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    str6 = str13;
                    deviceData = deviceData2;
                    str7 = str14;
                    str8 = str15;
                    properties = properties2;
                case 0:
                    str2 = (String) this.f25937o.fromJson(reader);
                    if (str2 == null) {
                        throw f.m("timestamp", "timestamp", reader);
                    }
                    i10 = i12;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    str6 = str13;
                    deviceData = deviceData2;
                    str7 = str14;
                    str8 = str15;
                    properties = properties2;
                case 1:
                    str3 = (String) this.f25937o.fromJson(reader);
                    if (str3 == null) {
                        throw f.m("paymentSessionId", "payment_session_id", reader);
                    }
                    i10 = i12;
                    str2 = str9;
                    str4 = str11;
                    str5 = str12;
                    str6 = str13;
                    deviceData = deviceData2;
                    str7 = str14;
                    str8 = str15;
                    properties = properties2;
                case 2:
                    str4 = (String) this.f25937o.fromJson(reader);
                    if (str4 == null) {
                        throw f.m("entityId", "entity_id", reader);
                    }
                    i10 = i12;
                    str2 = str9;
                    str3 = str10;
                    str5 = str12;
                    str6 = str13;
                    deviceData = deviceData2;
                    str7 = str14;
                    str8 = str15;
                    properties = properties2;
                case 3:
                    str5 = (String) this.f25937o.fromJson(reader);
                    if (str5 == null) {
                        throw f.m("processingChannelId", "processing_channel_id", reader);
                    }
                    i10 = i12;
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    str6 = str13;
                    deviceData = deviceData2;
                    str7 = str14;
                    str8 = str15;
                    properties = properties2;
                case 4:
                    str6 = (String) this.f25937o.fromJson(reader);
                    if (str6 == null) {
                        throw f.m("mobileSessionId", "mobile_session_id", reader);
                    }
                    i10 = i12;
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    deviceData = deviceData2;
                    str7 = str14;
                    str8 = str15;
                    properties = properties2;
                case 5:
                    DeviceData deviceData3 = (DeviceData) this.f25938p.fromJson(reader);
                    if (deviceData3 == null) {
                        throw f.m("deviceData", "device_data", reader);
                    }
                    deviceData = deviceData3;
                    i10 = i12;
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    str6 = str13;
                    str7 = str14;
                    str8 = str15;
                    properties = properties2;
                case 6:
                    str7 = (String) this.f25937o.fromJson(reader);
                    if (str7 == null) {
                        throw f.m("version", "version", reader);
                    }
                    i10 = i12;
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    str6 = str13;
                    deviceData = deviceData2;
                    str8 = str15;
                    properties = properties2;
                case 7:
                    str8 = (String) this.f25937o.fromJson(reader);
                    if (str8 == null) {
                        throw f.m("event", "event", reader);
                    }
                    i10 = i12;
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    str6 = str13;
                    deviceData = deviceData2;
                    str7 = str14;
                    properties = properties2;
                case 8:
                    properties = (Properties) this.f25939q.fromJson(reader);
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    str6 = str13;
                    deviceData = deviceData2;
                    str7 = str14;
                    str8 = str15;
                    i10 = -257;
                default:
                    i10 = i12;
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    str6 = str13;
                    deviceData = deviceData2;
                    str7 = str14;
                    str8 = str15;
                    properties = properties2;
            }
        }
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        EventData$ProductEvent eventData$ProductEvent = (EventData$ProductEvent) obj;
        Intrinsics.d(writer, "writer");
        if (eventData$ProductEvent == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("timestamp");
        String str = eventData$ProductEvent.f25921a;
        r rVar = this.f25937o;
        rVar.toJson(writer, str);
        writer.g("payment_session_id");
        rVar.toJson(writer, eventData$ProductEvent.paymentSessionId);
        writer.g("entity_id");
        rVar.toJson(writer, eventData$ProductEvent.entityId);
        writer.g("processing_channel_id");
        rVar.toJson(writer, eventData$ProductEvent.processingChannelId);
        writer.g("mobile_session_id");
        rVar.toJson(writer, eventData$ProductEvent.mobileSessionId);
        writer.g("device_data");
        this.f25938p.toJson(writer, eventData$ProductEvent.deviceData);
        writer.g("version");
        rVar.toJson(writer, eventData$ProductEvent.f25927g);
        writer.g("event");
        rVar.toJson(writer, eventData$ProductEvent.f25928h);
        writer.g("properties");
        this.f25939q.toJson(writer, eventData$ProductEvent.f25929i);
        writer.e();
    }

    public final String toString() {
        return AbstractC4307q.f(44, "GeneratedJsonAdapter(EventData.ProductEvent)");
    }
}
