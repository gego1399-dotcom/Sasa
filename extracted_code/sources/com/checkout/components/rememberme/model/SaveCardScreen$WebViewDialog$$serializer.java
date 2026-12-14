package com.checkout.components.rememberme.model;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import vl.InterfaceC5072a;
import vl.InterfaceC5073b;
import wl.AbstractC5155i0;
import wl.C5159k0;
import wl.InterfaceC5133F;
import wl.y0;

@kotlin.c
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/checkout/components/rememberme/model/SaveCardScreen.WebViewDialog.$serializer", "Lwl/F;", "Lcom/checkout/components/rememberme/model/SaveCardScreen$WebViewDialog;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", AppMeasurementSdk.ConditionalUserProperty.VALUE, "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lcom/checkout/components/rememberme/model/SaveCardScreen$WebViewDialog;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/checkout/components/rememberme/model/SaveCardScreen$WebViewDialog;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "rememberme_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* synthetic */ class SaveCardScreen$WebViewDialog$$serializer implements InterfaceC5133F {
    public static final int $stable;
    public static final SaveCardScreen$WebViewDialog$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        SaveCardScreen$WebViewDialog$$serializer saveCardScreen$WebViewDialog$$serializer = new SaveCardScreen$WebViewDialog$$serializer();
        INSTANCE = saveCardScreen$WebViewDialog$$serializer;
        $stable = 8;
        C5159k0 c5159k0 = new C5159k0("com.checkout.components.rememberme.model.SaveCardScreen.WebViewDialog", saveCardScreen$WebViewDialog$$serializer, 2);
        c5159k0.j("url", false);
        c5159k0.j("title", true);
        descriptor = c5159k0;
    }

    private SaveCardScreen$WebViewDialog$$serializer() {
    }

    @Override // wl.InterfaceC5133F
    public final KSerializer[] childSerializers() {
        y0 y0Var = y0.f57262a;
        return new KSerializer[]{y0Var, y0Var};
    }

    @Override // sl.InterfaceC4815a
    public final SaveCardScreen$WebViewDialog deserialize(Decoder decoder) {
        Intrinsics.d(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC5072a a2 = decoder.a(serialDescriptor);
        String str = null;
        boolean z5 = true;
        int i10 = 0;
        String str2 = null;
        while (z5) {
            int l10 = a2.l(serialDescriptor);
            if (l10 == -1) {
                z5 = false;
            } else if (l10 == 0) {
                str = a2.k(serialDescriptor, 0);
                i10 |= 1;
            } else {
                if (l10 != 1) {
                    throw new sl.k(l10);
                }
                str2 = a2.k(serialDescriptor, 1);
                i10 |= 2;
            }
        }
        a2.c(serialDescriptor);
        return new SaveCardScreen$WebViewDialog(i10, str, str2);
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // sl.i
    public final void serialize(Encoder encoder, SaveCardScreen$WebViewDialog value) {
        Intrinsics.d(encoder, "encoder");
        Intrinsics.d(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC5073b a2 = encoder.a(serialDescriptor);
        String str = value.f26383b;
        String str2 = value.f26384c;
        za.f fVar = (za.f) a2;
        fVar.L(serialDescriptor, 0, str);
        if (fVar.k(serialDescriptor) || !Intrinsics.areEqual(str2, "")) {
            fVar.L(serialDescriptor, 1, str2);
        }
        a2.c(serialDescriptor);
    }

    @Override // wl.InterfaceC5133F
    public /* bridge */ /* synthetic */ KSerializer[] typeParametersSerializers() {
        return AbstractC5155i0.f57210b;
    }
}
