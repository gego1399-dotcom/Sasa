package com.checkout.components.insight.data.dto;

import Ig.E;
import Ig.M;
import Ig.r;
import Ig.w;
import Ig.y;
import Kg.f;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/insight/data/dto/EventData_MetricEventJsonAdapter;", "LIg/r;", "Lcom/checkout/components/insight/data/dto/EventData$MetricEvent;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "insight_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class EventData_MetricEventJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f25934o;

    /* renamed from: p, reason: collision with root package name */
    public final r f25935p;

    /* renamed from: q, reason: collision with root package name */
    public final r f25936q;

    public EventData_MetricEventJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("timestamp", "payment_session_id", "entity_id", "processing_channel_id", "mobile_session_id", "device_data", "version", "metric_type", "properties");
        u uVar = u.f50854a;
        this.f25934o = moshi.b(String.class, uVar, "timestamp");
        this.f25935p = moshi.b(DeviceData.class, uVar, "deviceData");
        this.f25936q = moshi.b(Properties.class, uVar, "properties");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        DeviceData deviceData = null;
        String str6 = null;
        String str7 = null;
        Properties properties = null;
        while (true) {
            String str8 = str;
            String str9 = str2;
            String str10 = str3;
            String str11 = str4;
            String str12 = str5;
            DeviceData deviceData2 = deviceData;
            String str13 = str6;
            String str14 = str7;
            Properties properties2 = properties;
            if (!reader.hasNext()) {
                reader.F();
                if (str8 == null) {
                    throw f.g("timestamp", "timestamp", reader);
                }
                if (str9 == null) {
                    throw f.g("paymentSessionId", "payment_session_id", reader);
                }
                if (str10 == null) {
                    throw f.g("entityId", "entity_id", reader);
                }
                if (str11 == null) {
                    throw f.g("processingChannelId", "processing_channel_id", reader);
                }
                if (str12 == null) {
                    throw f.g("mobileSessionId", "mobile_session_id", reader);
                }
                if (deviceData2 == null) {
                    throw f.g("deviceData", "device_data", reader);
                }
                if (str13 == null) {
                    throw f.g("version", "version", reader);
                }
                if (str14 != null) {
                    return new EventData$MetricEvent(str8, str9, str10, str11, str12, deviceData2, str13, str14, properties2);
                }
                throw f.g("metricType", "metric_type", reader);
            }
            int h6 = reader.h(this.n);
            r rVar = this.f25934o;
            switch (h6) {
                case -1:
                    reader.j();
                    reader.N();
                    str = str8;
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    deviceData = deviceData2;
                    str6 = str13;
                    str7 = str14;
                    properties = properties2;
                case 0:
                    str = (String) rVar.fromJson(reader);
                    if (str == null) {
                        throw f.m("timestamp", "timestamp", reader);
                    }
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    deviceData = deviceData2;
                    str6 = str13;
                    str7 = str14;
                    properties = properties2;
                case 1:
                    str2 = (String) rVar.fromJson(reader);
                    if (str2 == null) {
                        throw f.m("paymentSessionId", "payment_session_id", reader);
                    }
                    str = str8;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    deviceData = deviceData2;
                    str6 = str13;
                    str7 = str14;
                    properties = properties2;
                case 2:
                    str3 = (String) rVar.fromJson(reader);
                    if (str3 == null) {
                        throw f.m("entityId", "entity_id", reader);
                    }
                    str = str8;
                    str2 = str9;
                    str4 = str11;
                    str5 = str12;
                    deviceData = deviceData2;
                    str6 = str13;
                    str7 = str14;
                    properties = properties2;
                case 3:
                    str4 = (String) rVar.fromJson(reader);
                    if (str4 == null) {
                        throw f.m("processingChannelId", "processing_channel_id", reader);
                    }
                    str = str8;
                    str2 = str9;
                    str3 = str10;
                    str5 = str12;
                    deviceData = deviceData2;
                    str6 = str13;
                    str7 = str14;
                    properties = properties2;
                case 4:
                    str5 = (String) rVar.fromJson(reader);
                    if (str5 == null) {
                        throw f.m("mobileSessionId", "mobile_session_id", reader);
                    }
                    str = str8;
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    deviceData = deviceData2;
                    str6 = str13;
                    str7 = str14;
                    properties = properties2;
                case 5:
                    deviceData = (DeviceData) this.f25935p.fromJson(reader);
                    if (deviceData == null) {
                        throw f.m("deviceData", "device_data", reader);
                    }
                    str = str8;
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    str6 = str13;
                    str7 = str14;
                    properties = properties2;
                case 6:
                    str6 = (String) rVar.fromJson(reader);
                    if (str6 == null) {
                        throw f.m("version", "version", reader);
                    }
                    str = str8;
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    deviceData = deviceData2;
                    str7 = str14;
                    properties = properties2;
                case 7:
                    str7 = (String) rVar.fromJson(reader);
                    if (str7 == null) {
                        throw f.m("metricType", "metric_type", reader);
                    }
                    str = str8;
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    deviceData = deviceData2;
                    str6 = str13;
                    properties = properties2;
                case 8:
                    properties = (Properties) this.f25936q.fromJson(reader);
                    str = str8;
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    deviceData = deviceData2;
                    str6 = str13;
                    str7 = str14;
                default:
                    str = str8;
                    str2 = str9;
                    str3 = str10;
                    str4 = str11;
                    str5 = str12;
                    deviceData = deviceData2;
                    str6 = str13;
                    str7 = str14;
                    properties = properties2;
            }
        }
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        EventData$MetricEvent eventData$MetricEvent = (EventData$MetricEvent) obj;
        Intrinsics.d(writer, "writer");
        if (eventData$MetricEvent == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("timestamp");
        String str = eventData$MetricEvent.f25912a;
        r rVar = this.f25934o;
        rVar.toJson(writer, str);
        writer.g("payment_session_id");
        rVar.toJson(writer, eventData$MetricEvent.paymentSessionId);
        writer.g("entity_id");
        rVar.toJson(writer, eventData$MetricEvent.entityId);
        writer.g("processing_channel_id");
        rVar.toJson(writer, eventData$MetricEvent.processingChannelId);
        writer.g("mobile_session_id");
        rVar.toJson(writer, eventData$MetricEvent.mobileSessionId);
        writer.g("device_data");
        this.f25935p.toJson(writer, eventData$MetricEvent.deviceData);
        writer.g("version");
        rVar.toJson(writer, eventData$MetricEvent.f25918g);
        writer.g("metric_type");
        rVar.toJson(writer, eventData$MetricEvent.metricType);
        writer.g("properties");
        this.f25936q.toJson(writer, eventData$MetricEvent.f25920i);
        writer.e();
    }

    public final String toString() {
        return AbstractC4307q.f(43, "GeneratedJsonAdapter(EventData.MetricEvent)");
    }
}
