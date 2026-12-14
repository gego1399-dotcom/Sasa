package com.checkout.address.ui.navigation;

import com.checkout.address.ui.navigation.Screen;
import com.checkout.components.ui.model.CountryPickerType;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.c;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import sl.InterfaceC4815a;
import sl.k;
import vl.InterfaceC5072a;
import vl.InterfaceC5073b;
import wl.AbstractC5155i0;
import wl.C5159k0;
import wl.InterfaceC5133F;
import wl.t0;
import wl.y0;

@c
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"com/checkout/address/ui/navigation/Screen.CountryPicker.$serializer", "Lwl/F;", "Lcom/checkout/address/ui/navigation/Screen$CountryPicker;", "Lkotlinx/serialization/encoding/Encoder;", "encoder", AppMeasurementSdk.ConditionalUserProperty.VALUE, "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lcom/checkout/address/ui/navigation/Screen$CountryPicker;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/checkout/address/ui/navigation/Screen$CountryPicker;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "address_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* synthetic */ class Screen$CountryPicker$$serializer implements InterfaceC5133F {
    public static final int $stable = 8;
    public static final Screen$CountryPicker$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        Screen$CountryPicker$$serializer screen$CountryPicker$$serializer = new Screen$CountryPicker$$serializer();
        INSTANCE = screen$CountryPicker$$serializer;
        C5159k0 c5159k0 = new C5159k0("com.checkout.address.ui.navigation.Screen.CountryPicker", screen$CountryPicker$$serializer, 2);
        c5159k0.j("route", false);
        c5159k0.j("type", false);
        descriptor = c5159k0;
    }

    private Screen$CountryPicker$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // wl.InterfaceC5133F
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr;
        lazyArr = Screen.CountryPicker.f25641d;
        return new KSerializer[]{y0.f57262a, lazyArr[1].getValue()};
    }

    @Override // sl.InterfaceC4815a
    public final Screen.CountryPicker deserialize(Decoder decoder) {
        Lazy[] lazyArr;
        Intrinsics.d(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC5072a a2 = decoder.a(serialDescriptor);
        lazyArr = Screen.CountryPicker.f25641d;
        t0 t0Var = null;
        boolean z5 = true;
        int i10 = 0;
        String str = null;
        CountryPickerType countryPickerType = null;
        while (z5) {
            int l10 = a2.l(serialDescriptor);
            if (l10 == -1) {
                z5 = false;
            } else if (l10 == 0) {
                str = a2.k(serialDescriptor, 0);
                i10 |= 1;
            } else {
                if (l10 != 1) {
                    throw new k(l10);
                }
                countryPickerType = (CountryPickerType) a2.G(serialDescriptor, 1, (InterfaceC4815a) lazyArr[1].getValue(), countryPickerType);
                i10 |= 2;
            }
        }
        a2.c(serialDescriptor);
        return new Screen.CountryPicker(i10, str, countryPickerType, t0Var);
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, Screen.CountryPicker value) {
        Intrinsics.d(encoder, "encoder");
        Intrinsics.d(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC5073b a2 = encoder.a(serialDescriptor);
        Screen.CountryPicker.write$Self$address_standardRelease(value, a2, serialDescriptor);
        a2.c(serialDescriptor);
    }

    @Override // wl.InterfaceC5133F
    public final KSerializer[] typeParametersSerializers() {
        return AbstractC5155i0.f57210b;
    }
}
