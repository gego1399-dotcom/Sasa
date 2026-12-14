package wl;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import q1.AbstractC4630b;
import ul.C5007a;
import vl.InterfaceC5072a;
import vl.InterfaceC5073b;

/* loaded from: classes4.dex */
public final class Y implements KSerializer {

    /* renamed from: a, reason: collision with root package name */
    public final KSerializer f57184a;

    /* renamed from: b, reason: collision with root package name */
    public final KSerializer f57185b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f57186c;

    /* renamed from: d, reason: collision with root package name */
    public final ul.h f57187d;

    public Y(KSerializer kSerializer, KSerializer kSerializer2, byte b7) {
        this.f57184a = kSerializer;
        this.f57185b = kSerializer2;
    }

    @Override // sl.InterfaceC4815a
    public final Object deserialize(Decoder decoder) {
        Object x10;
        SerialDescriptor descriptor = getDescriptor();
        InterfaceC5072a a2 = decoder.a(descriptor);
        Object obj = AbstractC5155i0.f57211c;
        Object obj2 = obj;
        Object obj3 = obj2;
        while (true) {
            int l10 = a2.l(getDescriptor());
            if (l10 == -1) {
                if (obj2 == obj) {
                    throw new sl.h("Element 'key' is missing");
                }
                if (obj3 == obj) {
                    throw new sl.h("Element 'value' is missing");
                }
                switch (this.f57186c) {
                    case 0:
                        x10 = new X(obj2, obj3);
                        break;
                    default:
                        x10 = new Pair(obj2, obj3);
                        break;
                }
                a2.c(descriptor);
                return x10;
            }
            if (l10 == 0) {
                obj2 = a2.G(getDescriptor(), 0, this.f57184a, null);
            } else {
                if (l10 != 1) {
                    throw new sl.h(j0.f.f(l10, "Invalid index: "));
                }
                obj3 = a2.G(getDescriptor(), 1, this.f57185b, null);
            }
        }
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        switch (this.f57186c) {
        }
        return this.f57187d;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Object obj) {
        Object key;
        Object value;
        InterfaceC5073b a2 = encoder.a(getDescriptor());
        SerialDescriptor descriptor = getDescriptor();
        KSerializer kSerializer = this.f57184a;
        switch (this.f57186c) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                Intrinsics.d(entry, "<this>");
                key = entry.getKey();
                break;
            default:
                Pair pair = (Pair) obj;
                Intrinsics.d(pair, "<this>");
                key = pair.getFirst();
                break;
        }
        za.f fVar = (za.f) a2;
        fVar.K(descriptor, 0, kSerializer, key);
        SerialDescriptor descriptor2 = getDescriptor();
        KSerializer kSerializer2 = this.f57185b;
        switch (this.f57186c) {
            case 0:
                Map.Entry entry2 = (Map.Entry) obj;
                Intrinsics.d(entry2, "<this>");
                value = entry2.getValue();
                break;
            default:
                Pair pair2 = (Pair) obj;
                Intrinsics.d(pair2, "<this>");
                value = pair2.getSecond();
                break;
        }
        fVar.K(descriptor2, 1, kSerializer2, value);
        fVar.c(getDescriptor());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Y(final KSerializer kSerializer, final KSerializer kSerializer2, int i10) {
        this(kSerializer, kSerializer2, (byte) 0);
        this.f57186c = i10;
        switch (i10) {
            case 1:
                this(kSerializer, kSerializer2, (byte) 0);
                final int i11 = 1;
                this.f57187d = AbstractC4630b.e("kotlin.Pair", new SerialDescriptor[0], new Function1() { // from class: wl.W
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        C5007a buildSerialDescriptor = (C5007a) obj;
                        switch (i11) {
                            case 0:
                                Intrinsics.d(buildSerialDescriptor, "$this$buildSerialDescriptor");
                                C5007a.a(buildSerialDescriptor, "key", kSerializer.getDescriptor());
                                C5007a.a(buildSerialDescriptor, AppMeasurementSdk.ConditionalUserProperty.VALUE, kSerializer2.getDescriptor());
                                break;
                            default:
                                Intrinsics.d(buildSerialDescriptor, "$this$buildClassSerialDescriptor");
                                C5007a.a(buildSerialDescriptor, "first", kSerializer.getDescriptor());
                                C5007a.a(buildSerialDescriptor, "second", kSerializer2.getDescriptor());
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                });
                break;
            default:
                final int i12 = 0;
                this.f57187d = AbstractC4630b.f("kotlin.collections.Map.Entry", ul.k.m, new SerialDescriptor[0], new Function1() { // from class: wl.W
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        C5007a buildSerialDescriptor = (C5007a) obj;
                        switch (i12) {
                            case 0:
                                Intrinsics.d(buildSerialDescriptor, "$this$buildSerialDescriptor");
                                C5007a.a(buildSerialDescriptor, "key", kSerializer.getDescriptor());
                                C5007a.a(buildSerialDescriptor, AppMeasurementSdk.ConditionalUserProperty.VALUE, kSerializer2.getDescriptor());
                                break;
                            default:
                                Intrinsics.d(buildSerialDescriptor, "$this$buildClassSerialDescriptor");
                                C5007a.a(buildSerialDescriptor, "first", kSerializer.getDescriptor());
                                C5007a.a(buildSerialDescriptor, "second", kSerializer2.getDescriptor());
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                });
                break;
        }
    }
}
