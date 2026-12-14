package com.deliveryhero.dh_adtech_sdk_flutter.generated;

import Sh.t;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0012\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdtechSDKApiPigeonCodec;", "LSh/t;", "<init>", "()V", "", "type", "Ljava/nio/ByteBuffer;", "buffer", "", "readValueOfType", "(BLjava/nio/ByteBuffer;)Ljava/lang/Object;", "Ljava/io/ByteArrayOutputStream;", "stream", AppMeasurementSdk.ConditionalUserProperty.VALUE, "", "writeValue", "(Ljava/io/ByteArrayOutputStream;Ljava/lang/Object;)V", "dh_adtech_sdk_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public class AdtechSDKApiPigeonCodec extends t {
    @Override // Sh.t
    public Object readValueOfType(byte type, ByteBuffer buffer) {
        Intrinsics.d(buffer, "buffer");
        if (type == -127) {
            Long l10 = (Long) readValue(buffer);
            if (l10 != null) {
                return AdTrackerType.INSTANCE.ofRaw((int) l10.longValue());
            }
            return null;
        }
        if (type == -126) {
            Long l11 = (Long) readValue(buffer);
            if (l11 != null) {
                return VideoResolution.INSTANCE.ofRaw((int) l11.longValue());
            }
            return null;
        }
        if (type == -125) {
            Long l12 = (Long) readValue(buffer);
            if (l12 != null) {
                return AdOptionsType.INSTANCE.ofRaw((int) l12.longValue());
            }
            return null;
        }
        if (type == -124) {
            Object readValue = readValue(buffer);
            List<? extends Object> list = readValue instanceof List ? (List) readValue : null;
            if (list != null) {
                return PlatformSDKSettings.INSTANCE.fromList(list);
            }
            return null;
        }
        if (type == -123) {
            Object readValue2 = readValue(buffer);
            List<? extends Object> list2 = readValue2 instanceof List ? (List) readValue2 : null;
            if (list2 != null) {
                return AdRequestParameters.INSTANCE.fromList(list2);
            }
            return null;
        }
        if (type == -122) {
            Object readValue3 = readValue(buffer);
            List<? extends Object> list3 = readValue3 instanceof List ? (List) readValue3 : null;
            if (list3 != null) {
                return Creative.INSTANCE.fromList(list3);
            }
            return null;
        }
        if (type == -121) {
            Object readValue4 = readValue(buffer);
            List<? extends Object> list4 = readValue4 instanceof List ? (List) readValue4 : null;
            if (list4 != null) {
                return BackoffOptions.INSTANCE.fromList(list4);
            }
            return null;
        }
        if (type != -120) {
            return super.readValueOfType(type, buffer);
        }
        Object readValue5 = readValue(buffer);
        List<? extends Object> list5 = readValue5 instanceof List ? (List) readValue5 : null;
        if (list5 != null) {
            return AdOptions.INSTANCE.fromList(list5);
        }
        return null;
    }

    @Override // Sh.t
    public void writeValue(ByteArrayOutputStream stream, Object value) {
        Intrinsics.d(stream, "stream");
        if (value instanceof AdTrackerType) {
            stream.write(129);
            writeValue(stream, Integer.valueOf(((AdTrackerType) value).getRaw()));
            return;
        }
        if (value instanceof VideoResolution) {
            stream.write(130);
            writeValue(stream, Integer.valueOf(((VideoResolution) value).getRaw()));
            return;
        }
        if (value instanceof AdOptionsType) {
            stream.write(131);
            writeValue(stream, Integer.valueOf(((AdOptionsType) value).getRaw()));
            return;
        }
        if (value instanceof PlatformSDKSettings) {
            stream.write(132);
            writeValue(stream, ((PlatformSDKSettings) value).toList());
            return;
        }
        if (value instanceof AdRequestParameters) {
            stream.write(133);
            writeValue(stream, ((AdRequestParameters) value).toList());
            return;
        }
        if (value instanceof Creative) {
            stream.write(134);
            writeValue(stream, ((Creative) value).toList());
        } else if (value instanceof BackoffOptions) {
            stream.write(135);
            writeValue(stream, ((BackoffOptions) value).toList());
        } else if (!(value instanceof AdOptions)) {
            super.writeValue(stream, value);
        } else {
            stream.write(136);
            writeValue(stream, ((AdOptions) value).toList());
        }
    }
}
