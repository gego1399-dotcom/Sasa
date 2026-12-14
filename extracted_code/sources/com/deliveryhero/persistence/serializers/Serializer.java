package com.deliveryhero.persistence.serializers;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import sl.InterfaceC4815a;
import sl.i;
import xl.n;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J+\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00028\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\tH&¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\f2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\tH&¢\u0006\u0004\b\n\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/deliveryhero/persistence/serializers/Serializer;", "", "T", AppMeasurementSdk.ConditionalUserProperty.VALUE, "Lsl/i;", "strategy", "", "serialize", "(Ljava/lang/Object;Lsl/i;)Ljava/lang/String;", "Lsl/a;", "deserialize", "(Ljava/lang/String;Lsl/a;)Ljava/lang/Object;", "Lxl/n;", "(Lxl/n;Lsl/a;)Ljava/lang/Object;", "pandora-persistence_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes3.dex */
public interface Serializer {
    <T> T deserialize(String value, InterfaceC4815a strategy);

    <T> T deserialize(n value, InterfaceC4815a strategy);

    <T> String serialize(T value, i strategy);
}
