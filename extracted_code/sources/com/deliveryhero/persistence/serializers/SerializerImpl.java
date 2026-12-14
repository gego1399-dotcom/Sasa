package com.deliveryhero.persistence.serializers;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.encoding.Decoder;
import q7.c;
import sl.InterfaceC4815a;
import sl.i;
import xl.AbstractC5231E;
import xl.AbstractC5236d;
import xl.C5227A;
import xl.C5238f;
import xl.C5241i;
import xl.n;
import xl.t;
import xl.x;
import yl.u;
import yl.v;
import yl.w;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\u000b\u001a\u00020\n\"\u0004\b\u0000\u0010\u00062\u0006\u0010\u0007\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\u0006\u0010\u0007\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\u0006\u0010\u0007\u001a\u00020\u00102\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016¢\u0006\u0004\b\u000e\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/deliveryhero/persistence/serializers/SerializerImpl;", "Lcom/deliveryhero/persistence/serializers/Serializer;", "Lxl/d;", "json", "<init>", "(Lxl/d;)V", "T", AppMeasurementSdk.ConditionalUserProperty.VALUE, "Lsl/i;", "strategy", "", "serialize", "(Ljava/lang/Object;Lsl/i;)Ljava/lang/String;", "Lsl/a;", "deserialize", "(Ljava/lang/String;Lsl/a;)Ljava/lang/Object;", "Lxl/n;", "(Lxl/n;Lsl/a;)Ljava/lang/Object;", "Lxl/d;", "pandora-persistence_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes3.dex */
public final class SerializerImpl implements Serializer {
    private final AbstractC5236d json;

    /* JADX WARN: Multi-variable type inference failed */
    public SerializerImpl() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.deliveryhero.persistence.serializers.Serializer
    public <T> T deserialize(String value, InterfaceC4815a strategy) {
        Intrinsics.d(value, "value");
        Intrinsics.d(strategy, "strategy");
        return (T) this.json.a(value, strategy);
    }

    @Override // com.deliveryhero.persistence.serializers.Serializer
    public <T> String serialize(T value, i strategy) {
        Intrinsics.d(strategy, "strategy");
        return this.json.b(value, strategy);
    }

    public SerializerImpl(AbstractC5236d json) {
        Intrinsics.d(json, "json");
        this.json = json;
    }

    @Override // com.deliveryhero.persistence.serializers.Serializer
    public <T> T deserialize(n value, InterfaceC4815a strategy) {
        Decoder uVar;
        Intrinsics.d(value, "value");
        Intrinsics.d(strategy, "strategy");
        AbstractC5236d abstractC5236d = this.json;
        abstractC5236d.getClass();
        if (value instanceof C5227A) {
            uVar = new v(abstractC5236d, (C5227A) value, (String) null, 12);
        } else if (value instanceof C5238f) {
            uVar = new w(abstractC5236d, (C5238f) value);
        } else {
            if (!(value instanceof t) && !Intrinsics.areEqual(value, x.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            uVar = new u(abstractC5236d, (AbstractC5231E) value, null);
        }
        return (T) uVar.A(strategy);
    }

    public /* synthetic */ SerializerImpl(AbstractC5236d abstractC5236d, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? c.a(new Function1<C5241i, Unit>() { // from class: com.deliveryhero.persistence.serializers.SerializerImpl.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C5241i c5241i) {
                invoke2(c5241i);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(C5241i Json) {
                Intrinsics.d(Json, "$this$Json");
                Json.f57799e = true;
                Json.f57795a = true;
                Json.f57797c = true;
                Json.f57796b = false;
                Json.f57798d = true;
            }
        }) : abstractC5236d);
    }
}
