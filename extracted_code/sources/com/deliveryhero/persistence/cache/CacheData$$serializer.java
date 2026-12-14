package com.deliveryhero.persistence.cache;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.c;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import sl.k;
import vl.InterfaceC5072a;
import vl.InterfaceC5073b;
import wl.C5159k0;
import wl.InterfaceC5133F;
import wl.V;
import xl.v;

@c
@Metadata(d1 = {"\u0000@\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000*\u0004\b\u0001\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0017\b\u0017\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u001a\u0010\n\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ&\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\tHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000bR\u0014\u0010\u001a\u001a\u00020\u00178VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"com/deliveryhero/persistence/cache/CacheData.$serializer", "T", "Lwl/F;", "Lcom/deliveryhero/persistence/cache/CacheData;", "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "typeSerial0", "(Lkotlinx/serialization/KSerializer;)V", "", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/deliveryhero/persistence/cache/CacheData;", "Lkotlinx/serialization/encoding/Encoder;", "encoder", AppMeasurementSdk.ConditionalUserProperty.VALUE, "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lcom/deliveryhero/persistence/cache/CacheData;)V", "typeParametersSerializers", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "pandora-persistence_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes3.dex */
public final class CacheData$$serializer<T> implements InterfaceC5133F {
    public final /* synthetic */ SerialDescriptor descriptor;
    private final /* synthetic */ KSerializer typeSerial0;

    private CacheData$$serializer() {
        C5159k0 c5159k0 = new C5159k0("com.deliveryhero.persistence.cache.CacheData", this, 2);
        c5159k0.j("data", false);
        c5159k0.k(new v(new String[]{"data", "a"}));
        c5159k0.j("expiryDateInSeconds", false);
        c5159k0.k(new v(new String[]{"expiryDateInSeconds", "b"}));
        this.descriptor = c5159k0;
    }

    @Override // wl.InterfaceC5133F
    public KSerializer[] childSerializers() {
        return new KSerializer[]{this.typeSerial0, V.f57177a};
    }

    @Override // sl.InterfaceC4815a
    public CacheData<T> deserialize(Decoder decoder) {
        Intrinsics.d(decoder, "decoder");
        SerialDescriptor descriptor = getDescriptor();
        InterfaceC5072a a2 = decoder.a(descriptor);
        int i10 = 0;
        Object obj = null;
        long j10 = 0;
        boolean z5 = true;
        while (z5) {
            int l10 = a2.l(descriptor);
            if (l10 == -1) {
                z5 = false;
            } else if (l10 == 0) {
                obj = a2.G(descriptor, 0, this.typeSerial0, obj);
                i10 |= 1;
            } else {
                if (l10 != 1) {
                    throw new k(l10);
                }
                j10 = a2.e(descriptor, 1);
                i10 |= 2;
            }
        }
        a2.c(descriptor);
        return new CacheData<>(i10, obj, j10, null);
    }

    @Override // sl.i, sl.InterfaceC4815a
    public SerialDescriptor getDescriptor() {
        return this.descriptor;
    }

    @Override // sl.i
    public void serialize(Encoder encoder, CacheData<T> value) {
        Intrinsics.d(encoder, "encoder");
        Intrinsics.d(value, "value");
        SerialDescriptor descriptor = getDescriptor();
        InterfaceC5073b a2 = encoder.a(descriptor);
        CacheData.write$Self(value, a2, descriptor, this.typeSerial0);
        a2.c(descriptor);
    }

    @Override // wl.InterfaceC5133F
    public KSerializer[] typeParametersSerializers() {
        return new KSerializer[]{this.typeSerial0};
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @c
    public /* synthetic */ CacheData$$serializer(KSerializer typeSerial0) {
        this();
        Intrinsics.d(typeSerial0, "typeSerial0");
        this.typeSerial0 = typeSerial0;
    }
}
