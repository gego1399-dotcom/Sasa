package com.checkout.components.insight.data.dto;

import Ig.E;
import Ig.M;
import Ig.r;
import Ig.w;
import Ig.y;
import Kg.f;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/insight/data/dto/EventData_LogEventJsonAdapter;", "LIg/r;", "Lcom/checkout/components/insight/data/dto/EventData$LogEvent;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "insight_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class EventData_LogEventJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f25930o;

    /* renamed from: p, reason: collision with root package name */
    public final r f25931p;

    /* renamed from: q, reason: collision with root package name */
    public final r f25932q;

    /* renamed from: r, reason: collision with root package name */
    public final r f25933r;

    public EventData_LogEventJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("timestamp", "payment_session_id", "entity_id", "processing_channel_id", "mobile_session_id", "device_data", "version", "message", "level", UiComponentContainer.RESULT_ERROR, "properties");
        u uVar = u.f50854a;
        this.f25930o = moshi.b(String.class, uVar, "timestamp");
        this.f25931p = moshi.b(DeviceData.class, uVar, "deviceData");
        this.f25932q = moshi.b(ErrorDetails.class, uVar, UiComponentContainer.RESULT_ERROR);
        this.f25933r = moshi.b(Properties.class, uVar, "properties");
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
        String str8 = null;
        ErrorDetails errorDetails = null;
        Properties properties = null;
        while (true) {
            String str9 = str;
            String str10 = str2;
            String str11 = str3;
            String str12 = str4;
            String str13 = str5;
            DeviceData deviceData2 = deviceData;
            String str14 = str6;
            String str15 = str7;
            String str16 = str8;
            ErrorDetails errorDetails2 = errorDetails;
            Properties properties2 = properties;
            if (!reader.hasNext()) {
                reader.F();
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
                if (str15 == null) {
                    throw f.g("message", "message", reader);
                }
                if (str16 != null) {
                    return new EventData$LogEvent(str9, str10, str11, str12, str13, deviceData2, str14, str15, str16, errorDetails2, properties2);
                }
                throw f.g("level", "level", reader);
            }
            int h6 = reader.h(this.n);
            r rVar = this.f25930o;
            switch (h6) {
                case -1:
                    reader.j();
                    reader.N();
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    deviceData = deviceData2;
                    str6 = str14;
                    str7 = str15;
                    str8 = str16;
                    errorDetails = errorDetails2;
                    properties = properties2;
                case 0:
                    str = (String) rVar.fromJson(reader);
                    if (str == null) {
                        throw f.m("timestamp", "timestamp", reader);
                    }
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    deviceData = deviceData2;
                    str6 = str14;
                    str7 = str15;
                    str8 = str16;
                    errorDetails = errorDetails2;
                    properties = properties2;
                case 1:
                    str2 = (String) rVar.fromJson(reader);
                    if (str2 == null) {
                        throw f.m("paymentSessionId", "payment_session_id", reader);
                    }
                    str = str9;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    deviceData = deviceData2;
                    str6 = str14;
                    str7 = str15;
                    str8 = str16;
                    errorDetails = errorDetails2;
                    properties = properties2;
                case 2:
                    str3 = (String) rVar.fromJson(reader);
                    if (str3 == null) {
                        throw f.m("entityId", "entity_id", reader);
                    }
                    str = str9;
                    str2 = str10;
                    str4 = str12;
                    str5 = str13;
                    deviceData = deviceData2;
                    str6 = str14;
                    str7 = str15;
                    str8 = str16;
                    errorDetails = errorDetails2;
                    properties = properties2;
                case 3:
                    str4 = (String) rVar.fromJson(reader);
                    if (str4 == null) {
                        throw f.m("processingChannelId", "processing_channel_id", reader);
                    }
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str5 = str13;
                    deviceData = deviceData2;
                    str6 = str14;
                    str7 = str15;
                    str8 = str16;
                    errorDetails = errorDetails2;
                    properties = properties2;
                case 4:
                    String str17 = (String) rVar.fromJson(reader);
                    if (str17 == null) {
                        throw f.m("mobileSessionId", "mobile_session_id", reader);
                    }
                    str5 = str17;
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    deviceData = deviceData2;
                    str6 = str14;
                    str7 = str15;
                    str8 = str16;
                    errorDetails = errorDetails2;
                    properties = properties2;
                case 5:
                    DeviceData deviceData3 = (DeviceData) this.f25931p.fromJson(reader);
                    if (deviceData3 == null) {
                        throw f.m("deviceData", "device_data", reader);
                    }
                    deviceData = deviceData3;
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    str6 = str14;
                    str7 = str15;
                    str8 = str16;
                    errorDetails = errorDetails2;
                    properties = properties2;
                case 6:
                    str6 = (String) rVar.fromJson(reader);
                    if (str6 == null) {
                        throw f.m("version", "version", reader);
                    }
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    deviceData = deviceData2;
                    str7 = str15;
                    str8 = str16;
                    errorDetails = errorDetails2;
                    properties = properties2;
                case 7:
                    str7 = (String) rVar.fromJson(reader);
                    if (str7 == null) {
                        throw f.m("message", "message", reader);
                    }
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    deviceData = deviceData2;
                    str6 = str14;
                    str8 = str16;
                    errorDetails = errorDetails2;
                    properties = properties2;
                case 8:
                    str8 = (String) rVar.fromJson(reader);
                    if (str8 == null) {
                        throw f.m("level", "level", reader);
                    }
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    deviceData = deviceData2;
                    str6 = str14;
                    str7 = str15;
                    errorDetails = errorDetails2;
                    properties = properties2;
                case 9:
                    errorDetails = (ErrorDetails) this.f25932q.fromJson(reader);
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    deviceData = deviceData2;
                    str6 = str14;
                    str7 = str15;
                    str8 = str16;
                    properties = properties2;
                case 10:
                    properties = (Properties) this.f25933r.fromJson(reader);
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    deviceData = deviceData2;
                    str6 = str14;
                    str7 = str15;
                    str8 = str16;
                    errorDetails = errorDetails2;
                default:
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    str4 = str12;
                    str5 = str13;
                    deviceData = deviceData2;
                    str6 = str14;
                    str7 = str15;
                    str8 = str16;
                    errorDetails = errorDetails2;
                    properties = properties2;
            }
        }
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        EventData$LogEvent eventData$LogEvent = (EventData$LogEvent) obj;
        Intrinsics.d(writer, "writer");
        if (eventData$LogEvent == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("timestamp");
        String str = eventData$LogEvent.f25901a;
        r rVar = this.f25930o;
        rVar.toJson(writer, str);
        writer.g("payment_session_id");
        rVar.toJson(writer, eventData$LogEvent.paymentSessionId);
        writer.g("entity_id");
        rVar.toJson(writer, eventData$LogEvent.entityId);
        writer.g("processing_channel_id");
        rVar.toJson(writer, eventData$LogEvent.processingChannelId);
        writer.g("mobile_session_id");
        rVar.toJson(writer, eventData$LogEvent.mobileSessionId);
        writer.g("device_data");
        this.f25931p.toJson(writer, eventData$LogEvent.deviceData);
        writer.g("version");
        rVar.toJson(writer, eventData$LogEvent.f25907g);
        writer.g("message");
        rVar.toJson(writer, eventData$LogEvent.f25908h);
        writer.g("level");
        rVar.toJson(writer, eventData$LogEvent.f25909i);
        writer.g(UiComponentContainer.RESULT_ERROR);
        this.f25932q.toJson(writer, eventData$LogEvent.f25910j);
        writer.g("properties");
        this.f25933r.toJson(writer, eventData$LogEvent.f25911k);
        writer.e();
    }

    public final String toString() {
        return AbstractC4307q.f(40, "GeneratedJsonAdapter(EventData.LogEvent)");
    }
}
