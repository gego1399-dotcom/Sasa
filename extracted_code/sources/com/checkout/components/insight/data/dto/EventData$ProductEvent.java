package com.checkout.components.insight.data.dto;

import A.B;
import Ig.InterfaceC0529o;
import Ig.InterfaceC0532s;
import j0.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import q1.AbstractC4630b;
import x8.AbstractC5192a;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0081\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJl\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u00022\b\b\u0003\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R \u0010\u0004\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R \u0010\u0005\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u0012\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001a\u0010\u0016R \u0010\u0006\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u0014\u0012\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001d\u0010\u0016R \u0010\u0007\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010\u0014\u0012\u0004\b!\u0010\u0018\u001a\u0004\b \u0010\u0016R \u0010\t\u001a\u00020\b8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\"\u0010#\u0012\u0004\b&\u0010\u0018\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"com/checkout/components/insight/data/dto/EventData$ProductEvent", "Lx8/a;", "", "timestamp", "paymentSessionId", "entityId", "processingChannelId", "mobileSessionId", "Lcom/checkout/components/insight/data/dto/DeviceData;", "deviceData", "version", "event", "Lcom/checkout/components/insight/data/dto/Properties;", "properties", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/checkout/components/insight/data/dto/DeviceData;Ljava/lang/String;Ljava/lang/String;Lcom/checkout/components/insight/data/dto/Properties;)V", "Lcom/checkout/components/insight/data/dto/EventData$ProductEvent;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/checkout/components/insight/data/dto/DeviceData;Ljava/lang/String;Ljava/lang/String;Lcom/checkout/components/insight/data/dto/Properties;)Lcom/checkout/components/insight/data/dto/EventData$ProductEvent;", "b", "Ljava/lang/String;", "getPaymentSessionId", "()Ljava/lang/String;", "getPaymentSessionId$annotations", "()V", "c", "getEntityId", "getEntityId$annotations", "d", "getProcessingChannelId", "getProcessingChannelId$annotations", "e", "getMobileSessionId", "getMobileSessionId$annotations", "f", "Lcom/checkout/components/insight/data/dto/DeviceData;", "getDeviceData", "()Lcom/checkout/components/insight/data/dto/DeviceData;", "getDeviceData$annotations", "insight_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class EventData$ProductEvent extends AbstractC5192a {

    /* renamed from: a, reason: collision with root package name */
    public final String f25921a;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final String paymentSessionId;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final String entityId;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final String processingChannelId;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final String mobileSessionId;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final DeviceData deviceData;

    /* renamed from: g, reason: collision with root package name */
    public final String f25927g;

    /* renamed from: h, reason: collision with root package name */
    public final String f25928h;

    /* renamed from: i, reason: collision with root package name */
    public final Properties f25929i;

    public EventData$ProductEvent(String timestamp, @InterfaceC0529o(name = "payment_session_id") String paymentSessionId, @InterfaceC0529o(name = "entity_id") String entityId, @InterfaceC0529o(name = "processing_channel_id") String processingChannelId, @InterfaceC0529o(name = "mobile_session_id") String mobileSessionId, @InterfaceC0529o(name = "device_data") DeviceData deviceData, String version, String event, Properties properties) {
        Intrinsics.d(timestamp, "timestamp");
        Intrinsics.d(paymentSessionId, "paymentSessionId");
        Intrinsics.d(entityId, "entityId");
        Intrinsics.d(processingChannelId, "processingChannelId");
        Intrinsics.d(mobileSessionId, "mobileSessionId");
        Intrinsics.d(deviceData, "deviceData");
        Intrinsics.d(version, "version");
        Intrinsics.d(event, "event");
        this.f25921a = timestamp;
        this.paymentSessionId = paymentSessionId;
        this.entityId = entityId;
        this.processingChannelId = processingChannelId;
        this.mobileSessionId = mobileSessionId;
        this.deviceData = deviceData;
        this.f25927g = version;
        this.f25928h = event;
        this.f25929i = properties;
    }

    @InterfaceC0529o(name = "device_data")
    public static /* synthetic */ void getDeviceData$annotations() {
    }

    @InterfaceC0529o(name = "entity_id")
    public static /* synthetic */ void getEntityId$annotations() {
    }

    @InterfaceC0529o(name = "mobile_session_id")
    public static /* synthetic */ void getMobileSessionId$annotations() {
    }

    @InterfaceC0529o(name = "payment_session_id")
    public static /* synthetic */ void getPaymentSessionId$annotations() {
    }

    @InterfaceC0529o(name = "processing_channel_id")
    public static /* synthetic */ void getProcessingChannelId$annotations() {
    }

    public final EventData$ProductEvent copy(String timestamp, @InterfaceC0529o(name = "payment_session_id") String paymentSessionId, @InterfaceC0529o(name = "entity_id") String entityId, @InterfaceC0529o(name = "processing_channel_id") String processingChannelId, @InterfaceC0529o(name = "mobile_session_id") String mobileSessionId, @InterfaceC0529o(name = "device_data") DeviceData deviceData, String version, String event, Properties properties) {
        Intrinsics.d(timestamp, "timestamp");
        Intrinsics.d(paymentSessionId, "paymentSessionId");
        Intrinsics.d(entityId, "entityId");
        Intrinsics.d(processingChannelId, "processingChannelId");
        Intrinsics.d(mobileSessionId, "mobileSessionId");
        Intrinsics.d(deviceData, "deviceData");
        Intrinsics.d(version, "version");
        Intrinsics.d(event, "event");
        return new EventData$ProductEvent(timestamp, paymentSessionId, entityId, processingChannelId, mobileSessionId, deviceData, version, event, properties);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EventData$ProductEvent)) {
            return false;
        }
        EventData$ProductEvent eventData$ProductEvent = (EventData$ProductEvent) obj;
        return Intrinsics.areEqual(this.f25921a, eventData$ProductEvent.f25921a) && Intrinsics.areEqual(this.paymentSessionId, eventData$ProductEvent.paymentSessionId) && Intrinsics.areEqual(this.entityId, eventData$ProductEvent.entityId) && Intrinsics.areEqual(this.processingChannelId, eventData$ProductEvent.processingChannelId) && Intrinsics.areEqual(this.mobileSessionId, eventData$ProductEvent.mobileSessionId) && Intrinsics.areEqual(this.deviceData, eventData$ProductEvent.deviceData) && Intrinsics.areEqual(this.f25927g, eventData$ProductEvent.f25927g) && Intrinsics.areEqual(this.f25928h, eventData$ProductEvent.f25928h) && Intrinsics.areEqual(this.f25929i, eventData$ProductEvent.f25929i);
    }

    public final int hashCode() {
        int c2 = AbstractC4630b.c(this.f25928h, AbstractC4630b.c(this.f25927g, (this.deviceData.hashCode() + AbstractC4630b.c(this.mobileSessionId, AbstractC4630b.c(this.processingChannelId, AbstractC4630b.c(this.entityId, AbstractC4630b.c(this.paymentSessionId, this.f25921a.hashCode() * 31))))) * 31));
        Properties properties = this.f25929i;
        return c2 + (properties == null ? 0 : properties.hashCode());
    }

    public final String toString() {
        StringBuilder p10 = f.p("ProductEvent(timestamp=", this.f25921a, ", paymentSessionId=", this.paymentSessionId, ", entityId=");
        B.z(p10, this.entityId, ", processingChannelId=", this.processingChannelId, ", mobileSessionId=");
        p10.append(this.mobileSessionId);
        p10.append(", deviceData=");
        p10.append(this.deviceData);
        p10.append(", version=");
        B.z(p10, this.f25927g, ", event=", this.f25928h, ", properties=");
        p10.append(this.f25929i);
        p10.append(")");
        return p10.toString();
    }

    public /* synthetic */ EventData$ProductEvent(String str, String str2, String str3, String str4, String str5, DeviceData deviceData, String str6, String str7, Properties properties, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, deviceData, str6, str7, (i10 & 256) != 0 ? new Properties(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 65535, null) : properties);
    }
}
