package com.deliveryhero.dh_adtech_sdk_flutter.generated;

import Sh.t;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0012\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdPlayerPlatformApiPigeonCodec;", "LSh/t;", "<init>", "()V", "", "type", "Ljava/nio/ByteBuffer;", "buffer", "", "readValueOfType", "(BLjava/nio/ByteBuffer;)Ljava/lang/Object;", "Ljava/io/ByteArrayOutputStream;", "stream", AppMeasurementSdk.ConditionalUserProperty.VALUE, "", "writeValue", "(Ljava/io/ByteArrayOutputStream;Ljava/lang/Object;)V", "dh_adtech_sdk_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public class AdPlayerPlatformApiPigeonCodec extends t {
    @Override // Sh.t
    public Object readValueOfType(byte type, ByteBuffer buffer) {
        Intrinsics.d(buffer, "buffer");
        if (type == -127) {
            Long l10 = (Long) readValue(buffer);
            if (l10 != null) {
                return AdPlayerStoryMediaSelector.INSTANCE.ofRaw((int) l10.longValue());
            }
            return null;
        }
        if (type == -126) {
            Long l11 = (Long) readValue(buffer);
            if (l11 != null) {
                return AdPlayerPlatformEventType.INSTANCE.ofRaw((int) l11.longValue());
            }
            return null;
        }
        if (type != -125) {
            return super.readValueOfType(type, buffer);
        }
        Object readValue = readValue(buffer);
        List<? extends Object> list = readValue instanceof List ? (List) readValue : null;
        if (list != null) {
            return AdPlayerPlatformEvent.INSTANCE.fromList(list);
        }
        return null;
    }

    @Override // Sh.t
    public void writeValue(ByteArrayOutputStream stream, Object value) {
        Intrinsics.d(stream, "stream");
        if (value instanceof AdPlayerStoryMediaSelector) {
            stream.write(129);
            writeValue(stream, Integer.valueOf(((AdPlayerStoryMediaSelector) value).getRaw()));
        } else if (value instanceof AdPlayerPlatformEventType) {
            stream.write(130);
            writeValue(stream, Integer.valueOf(((AdPlayerPlatformEventType) value).getRaw()));
        } else if (!(value instanceof AdPlayerPlatformEvent)) {
            super.writeValue(stream, value);
        } else {
            stream.write(131);
            writeValue(stream, ((AdPlayerPlatformEvent) value).toList());
        }
    }
}
