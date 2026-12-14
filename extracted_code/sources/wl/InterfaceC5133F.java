package wl;

import kotlinx.serialization.KSerializer;

/* renamed from: wl.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC5133F extends KSerializer {
    KSerializer[] childSerializers();

    default KSerializer[] typeParametersSerializers() {
        return AbstractC5155i0.f57210b;
    }
}
